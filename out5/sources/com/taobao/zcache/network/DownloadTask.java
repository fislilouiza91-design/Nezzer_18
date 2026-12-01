package com.taobao.zcache.network;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.a;
import aq0.a0;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.zcache.Error;
import com.taobao.zcache.IZCacheNetworkService;
import com.taobao.zcache.NetworkAdaptor;
import com.taobao.zcache.NetworkRequest;
import com.taobao.zcache.PackUpdateProgressCallback;
import com.taobao.zcache.ZCache;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DownloadTask implements Runnable, Comparable<DownloadTask> {
    private final String bizId;
    private final DownloadFinishedCallback callback;
    private File fileCache;
    private RandomAccessFile fileCacheAccess;
    private final HashMap<String, String> header;
    private ByteArrayOutputStream memoryCache;
    private final PackUpdateProgressCallback progressCallback;
    private final String tempFilePath;
    private final int timeout;
    private final String traceId;
    private final String url;
    private static final PriorityBlockingQueue<DownloadTask> waitingTasks = new PriorityBlockingQueue<>();
    private static final ExecutorService taskQueue = new ThreadPoolExecutor(1, 5, 3, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.taobao.zcache.network.DownloadTask.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ZCache.Download_" + runnable.hashCode());
        }
    }, new RejectedExecutionHandler() { // from class: com.taobao.zcache.network.DownloadTask.2
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            DownloadTask.waitingTasks.put((DownloadTask) runnable);
        }
    });
    public static boolean useCustomBizId = true;
    private static IZCacheNetworkService networkService = new DefaultNetworkService();
    private int retryCount = 0;
    private long bytesExpected = 0;

    public DownloadTask(String str, int i, String str2, HashMap<String, String> map, String str3, String str4, PackUpdateProgressCallback packUpdateProgressCallback, DownloadFinishedCallback downloadFinishedCallback) {
        this.url = str;
        this.timeout = i;
        this.tempFilePath = str2;
        this.header = map == null ? new HashMap<>() : map;
        this.traceId = str3;
        this.bizId = str4;
        this.progressCallback = packUpdateProgressCallback;
        this.callback = downloadFinishedCallback;
    }

    private long adjustContentRange(String str) {
        if (str == null || !str.startsWith("bytes")) {
            return 0L;
        }
        String[] strArrSplit = str.split("[ -/]]");
        if (strArrSplit.length != 4) {
            return 0L;
        }
        try {
            long j = Long.parseLong(strArrSplit[1]);
            this.fileCacheAccess.seek(j);
            return j;
        } catch (IOException unused) {
            return 0L;
        }
    }

    private void closeFileCache() {
        RandomAccessFile randomAccessFile = this.fileCacheAccess;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
            this.fileCacheAccess = null;
        }
    }

    private void copyFile(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            fileInputStream.close();
            fileOutputStream.close();
            throw th;
        }
    }

    public static String getCacheFile(@NonNull String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(ZCache.getContext().getCacheDir().getAbsolutePath());
        String str2 = File.separator;
        File file = new File(a0.b(sb, str2, "ZCache"));
        if (!file.exists()) {
            file.mkdirs();
        }
        String strMd5 = md5(str.getBytes());
        if (strMd5 == null) {
            strMd5 = "TEMP_FILE_" + System.currentTimeMillis();
        }
        return file + str2 + strMd5;
    }

    private static String md5(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append('0');
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private void prepareFileCache(String str) throws IOException {
        File file = new File(str);
        this.fileCache = file;
        if (file.isDirectory()) {
            this.fileCache.delete();
        }
        if (!this.fileCache.exists()) {
            this.fileCache.createNewFile();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.fileCache, "rwd");
        this.fileCacheAccess = randomAccessFile;
        long length = randomAccessFile.length();
        if (length > 0) {
            this.fileCacheAccess.seek(length);
            this.header.put("Range", "bytes=" + length + "-");
        }
    }

    public static void registerNetworkService(@NonNull IZCacheNetworkService iZCacheNetworkService) {
        networkService = iZCacheNetworkService;
        RVLLog.build(RVLLevel.Info, "ZCache/Setup").event("registerNetworkService").append("type", iZCacheNetworkService.getClass().getName()).done();
    }

    private void requestFinished(int i, Map<String, String> map, Error error, byte[] bArr) {
        Error error2;
        closeFileCache();
        if (error != null) {
            error2 = new Error(1003, "request \"" + this.url + "\" failed: " + error.getCode() + ", " + error.getMessage());
        } else {
            error2 = error;
        }
        this.callback.onDownloadFinished(i, this.bytesExpected, map, error2, bArr);
    }

    public static void sendRequest(@NonNull DownloadTask downloadTask) {
        taskQueue.execute(downloadTask);
    }

    @Override // java.lang.Runnable
    public void run() {
        for (DownloadTask downloadTaskPoll = this; downloadTaskPoll != null; downloadTaskPoll = waitingTasks.poll()) {
            downloadTaskPoll.sendRequest();
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x019c A[Catch: Exception -> 0x019f, PHI: r0
      0x019c: PHI (r0v10 java.io.ByteArrayOutputStream) = (r0v9 java.io.ByteArrayOutputStream), (r0v12 java.io.ByteArrayOutputStream) binds: [B:92:0x01bb, B:86:0x019a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x019f, blocks: (B:85:0x0195, B:87:0x019c, B:91:0x01b6, B:48:0x00cd, B:49:0x00d4, B:51:0x00db, B:53:0x00df, B:61:0x00f1, B:65:0x00fb, B:60:0x00ee, B:68:0x010a, B:70:0x010f, B:72:0x012b, B:76:0x0168, B:75:0x0135, B:78:0x016f), top: B:115:0x00cd, inners: #4, #5 }] */
    private void sendRequest() {
        long jAdjustContentRange;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        int i = 8192;
        String str = "\" failed: ";
        if (this.tempFilePath != null) {
            String cacheFile = getCacheFile(this.url);
            try {
                prepareFileCache(cacheFile);
            } catch (IOException e) {
                closeFileCache();
                StringBuilder sbA = a.a("request prepare file cache \"", cacheFile, "\" failed: ");
                sbA.append(e.toString());
                this.callback.onDownloadFinished(0, 0L, null, new Error(1002, sbA.toString()), null);
                return;
            }
        } else {
            this.memoryCache = new ByteArrayOutputStream(8192);
        }
        int i2 = 0;
        try {
            NetworkAdaptor networkAdaptorSendRequest = networkService.sendRequest(new NetworkRequest(this.url, this.timeout, this.header, this.traceId, this.bizId));
            int statusCode = networkAdaptorSendRequest.getStatusCode();
            Error error = networkAdaptorSendRequest.error;
            if (error != null) {
                requestFinished(0, null, error, null);
                return;
            }
            String headerField = networkAdaptorSendRequest.getHeaderField("Content-Length");
            if (headerField != null) {
                try {
                    this.bytesExpected = Long.parseLong(headerField);
                } catch (NumberFormatException unused) {
                }
            }
            if (statusCode != 206 || this.fileCacheAccess == null) {
                if (statusCode == 416) {
                    closeFileCache();
                    File file = this.fileCache;
                    if (file != null) {
                        file.delete();
                    }
                    int i3 = this.retryCount + 1;
                    this.retryCount = i3;
                    if (i3 < 3) {
                        run();
                        return;
                    }
                } else if (statusCode != 200) {
                    requestFinished(statusCode, null, null, null);
                    return;
                }
                jAdjustContentRange = 0;
            } else {
                jAdjustContentRange = adjustContentRange(networkAdaptorSendRequest.getHeaderField("Content-Range"));
            }
            InputStream inputStream = networkAdaptorSendRequest.getInputStream();
            Error error2 = networkAdaptorSendRequest.error;
            if (error2 != null) {
                requestFinished(statusCode, null, error2, null);
                return;
            }
            if (inputStream == null) {
                requestFinished(statusCode, null, new Error(-5, "Input stream null"), null);
                return;
            }
            byte[] bArr = new byte[8192];
            try {
                try {
                    try {
                        try {
                            long j = this.bytesExpected / 100;
                            long j2 = jAdjustContentRange + j;
                            while (true) {
                                int i4 = inputStream.read(bArr, i2, i);
                                if (i4 == -1) {
                                    break;
                                }
                                ByteArrayOutputStream byteArrayOutputStream2 = this.memoryCache;
                                if (byteArrayOutputStream2 == null) {
                                    this.fileCacheAccess.write(bArr, i2, i4);
                                } else {
                                    byteArrayOutputStream2.write(bArr, i2, i4);
                                }
                                jAdjustContentRange += (long) i4;
                                PackUpdateProgressCallback packUpdateProgressCallback = this.progressCallback;
                                if (packUpdateProgressCallback != null && jAdjustContentRange >= j2) {
                                    j2 = jAdjustContentRange + j;
                                    packUpdateProgressCallback.progress(jAdjustContentRange, this.bytesExpected);
                                }
                                str = str;
                                i = 8192;
                                i2 = 0;
                            }
                            String str2 = str;
                            ByteArrayOutputStream byteArrayOutputStream3 = this.memoryCache;
                            if (byteArrayOutputStream3 == null) {
                                closeFileCache();
                                File file2 = new File(this.tempFilePath);
                                file2.delete();
                                file2.getParentFile().mkdirs();
                                if (!this.fileCache.renameTo(file2)) {
                                    try {
                                        file2.createNewFile();
                                        copyFile(this.fileCache, file2);
                                    } catch (IOException e2) {
                                        networkAdaptorSendRequest.error = new Error(-8, "Rename \"" + this.fileCache.getPath() + "\" to \"" + this.tempFilePath + str2 + e2.toString());
                                    }
                                    this.fileCache.delete();
                                }
                                byteArray = null;
                            } else {
                                byteArray = byteArrayOutputStream3.toByteArray();
                            }
                            try {
                                inputStream.close();
                                ByteArrayOutputStream byteArrayOutputStream4 = this.memoryCache;
                                if (byteArrayOutputStream4 != null) {
                                    byteArrayOutputStream4.close();
                                }
                            } catch (Exception unused2) {
                            }
                            networkAdaptorSendRequest.close();
                            RVLLog.build(RVLLevel.Info, "ZCache/Download").event("networkClose", this.traceId).done();
                        } catch (Exception unused3) {
                            networkAdaptorSendRequest.close();
                            RVLLog.build(RVLLevel.Info, "ZCache/Download").event("networkClose", this.traceId).done();
                            byteArray = null;
                        }
                    } catch (OutOfMemoryError e3) {
                        networkAdaptorSendRequest.setExceptionError(-9, e3);
                        inputStream.close();
                        byteArrayOutputStream = this.memoryCache;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        networkAdaptorSendRequest.close();
                        RVLLog.build(RVLLevel.Info, "ZCache/Download").event("networkClose", this.traceId).done();
                        byteArray = null;
                    }
                } catch (Exception e4) {
                    networkAdaptorSendRequest.setExceptionError(-7, e4);
                    inputStream.close();
                    byteArrayOutputStream = this.memoryCache;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    networkAdaptorSendRequest.close();
                    RVLLog.build(RVLLevel.Info, "ZCache/Download").event("networkClose", this.traceId).done();
                    byteArray = null;
                }
                Map<String, String> headerFields = networkAdaptorSendRequest.getHeaderFields();
                int statusCode2 = networkAdaptorSendRequest.getStatusCode();
                Error error3 = networkAdaptorSendRequest.error;
                if (error3 != null || statusCode2 < 200 || statusCode2 >= 300) {
                    requestFinished(statusCode2, null, error3, null);
                } else {
                    requestFinished(statusCode2, headerFields, null, byteArray);
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    ByteArrayOutputStream byteArrayOutputStream5 = this.memoryCache;
                    if (byteArrayOutputStream5 != null) {
                        byteArrayOutputStream5.close();
                    }
                } catch (Exception unused4) {
                }
                networkAdaptorSendRequest.close();
                RVLLog.build(RVLLevel.Info, "ZCache/Download").event("networkClose", this.traceId).done();
                throw th;
            }
        } catch (Exception e5) {
            requestFinished(0, null, new Error(-3, e5.toString()), null);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(DownloadTask downloadTask) {
        return (this.tempFilePath == null ? 0 : 1) - (downloadTask.tempFilePath == null ? 0 : 1);
    }
}
