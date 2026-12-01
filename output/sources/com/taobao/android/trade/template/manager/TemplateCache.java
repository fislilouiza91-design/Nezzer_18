package com.taobao.android.trade.template.manager;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.LruCache;
import com.taobao.android.trade.template.db.FileCache;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TemplateCache {
    private static final int BUFFER_SIZE = 8192;
    public static HttpLoader DEFAULT_HTTP_LOADER = new HttpLoader() { // from class: com.taobao.android.trade.template.manager.TemplateCache.2
        /* JADX WARN: Code duplicated, block: B:36:0x0071 A[Catch: IOException -> 0x006d, TRY_LEAVE, TryCatch #5 {IOException -> 0x006d, blocks: (B:33:0x0069, B:36:0x0071), top: B:55:0x0069 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x0076  */
        /* JADX WARN: Code duplicated, block: B:43:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:44:0x0084 A[Catch: IOException -> 0x0080, TRY_LEAVE, TryCatch #4 {IOException -> 0x0080, blocks: (B:41:0x007c, B:44:0x0084), top: B:53:0x007c }] */
        /* JADX WARN: Code duplicated, block: B:48:0x008c  */
        /* JADX WARN: Code duplicated, block: B:53:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v11, types: [java.io.ByteArrayOutputStream] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ByteArrayOutputStream] */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.io.ByteArrayOutputStream] */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.io.ByteArrayOutputStream] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v9 */
        @Override // com.taobao.android.trade.template.manager.TemplateCache.HttpLoader
        public byte[] loadUrl(String str) throws Throwable {
            InputStream inputStream;
            ?? byteArrayOutputStream;
            Throwable th2;
            HttpURLConnection httpURLConnection;
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(12000);
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() != 200) {
                        httpURLConnection.disconnect();
                        return null;
                    }
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream(4096);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i12 = inputStream.read(bArr);
                                if (i12 != -1) {
                                    byteArrayOutputStream.write(bArr, 0, i12);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException unused) {
                                    }
                                }
                            }
                            byteArrayOutputStream.close();
                            inputStream.close();
                        } catch (Exception unused2) {
                            byteArrayOutputStream = byteArrayOutputStream;
                            if (byteArrayOutputStream != 0) {
                                try {
                                    byteArrayOutputStream.close();
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } catch (IOException unused3) {
                                }
                            } else if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                            }
                            if (byteArrayOutputStream != 0) {
                                return byteArrayOutputStream.toByteArray();
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (byteArrayOutputStream != 0) {
                                try {
                                    byteArrayOutputStream.close();
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } catch (IOException unused4) {
                                    if (httpURLConnection != null) {
                                        throw th2;
                                    }
                                    httpURLConnection.disconnect();
                                    throw th2;
                                }
                            } else if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                                throw th2;
                            }
                            httpURLConnection.disconnect();
                            throw th2;
                        }
                    } catch (Exception unused5) {
                        byteArrayOutputStream = 0;
                    } catch (Throwable th4) {
                        byteArrayOutputStream = 0;
                        th2 = th4;
                    }
                    httpURLConnection.disconnect();
                    if (byteArrayOutputStream != 0) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    return null;
                } catch (Exception unused6) {
                    inputStream = null;
                    byteArrayOutputStream = inputStream;
                } catch (Throwable th5) {
                    byteArrayOutputStream = 0;
                    th2 = th5;
                    inputStream = null;
                }
            } catch (Exception unused7) {
                httpURLConnection = null;
                inputStream = null;
            } catch (Throwable th6) {
                inputStream = null;
                byteArrayOutputStream = 0;
                th2 = th6;
                httpURLConnection = null;
            }
            if (byteArrayOutputStream != 0) {
                byteArrayOutputStream.close();
                if (inputStream != null) {
                    inputStream.close();
                }
            } else if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (byteArrayOutputStream != 0) {
                return byteArrayOutputStream.toByteArray();
            }
            return null;
        }
    };
    private static final int MAX_BUFFER_SIZE = 2147483639;
    private static final String TAG = "TemplateCache";
    protected final Context context;
    protected final String dbName;
    protected FileCache fileCache;
    protected final long fileCapacity;
    protected HttpLoader httpLoader;
    protected LruCache<String, byte[]> memCache;
    protected final int memCacheSize;
    protected final File rootDir;
    protected final String rootDirName;
    protected final boolean useTemplateIdAsFileName;

    public static class AppCacheCleaner {
        private AppCacheCleaner() {
        }

        public static void deleteCache(Context context) {
            try {
                File cacheDir = context.getCacheDir();
                if (cacheDir == null || !cacheDir.isDirectory()) {
                    return;
                }
                deleteDir(cacheDir);
            } catch (Exception unused) {
            }
        }

        private static boolean deleteDir(File file) {
            String[] list;
            if (file != null && file.isDirectory() && (list = file.list()) != null) {
                for (String str : list) {
                    if (!deleteDir(new File(file, str))) {
                        return false;
                    }
                }
            }
            return file != null && file.delete();
        }
    }

    public static final class Builder {
        private Context context;
        private String dbName;
        private String rootDirName;
        private int memCacheSize = 8;
        private long fileCapacity = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        private boolean useTemplateIdAsFileName = true;

        public TemplateCache build() {
            if (this.context == null || TextUtils.isEmpty(this.rootDirName) || TextUtils.isEmpty(this.dbName)) {
                throw new IllegalArgumentException();
            }
            return new TemplateCache(this);
        }

        public Builder withContext(Context context) {
            this.context = context;
            return this;
        }

        public Builder withDbName(String str) {
            this.dbName = str;
            return this;
        }

        public Builder withFileCapacity(long j12) {
            this.fileCapacity = j12;
            return this;
        }

        public Builder withMemCacheSize(int i12) {
            this.memCacheSize = i12;
            return this;
        }

        public Builder withRootDirName(String str) {
            this.rootDirName = str;
            return this;
        }

        public Builder withUseTemplateIdAsFileName(boolean z12) {
            this.useTemplateIdAsFileName = z12;
            return this;
        }
    }

    public interface HttpLoader {
        byte[] loadUrl(String str);
    }

    private File createRootDir() {
        File availableParentDir = getAvailableParentDir();
        if (availableParentDir == null) {
            return null;
        }
        File file = new File(availableParentDir, this.rootDirName);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private byte[] fetchTemplateFromRemote(final String str, final String str2, TemplatePerfInfo templatePerfInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final byte[] bArrLoadUrl = this.httpLoader.loadUrl(str2);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        templatePerfInfo.phase = 3;
        templatePerfInfo.networkCostTimeMillis = jCurrentTimeMillis2 - jCurrentTimeMillis;
        if (bArrLoadUrl == null) {
            return null;
        }
        this.memCache.put(str, bArrLoadUrl);
        new AsyncTask<Void, Void, Void>() { // from class: com.taobao.android.trade.template.manager.TemplateCache.1
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                String lastPathSegment = TemplateCache.this.useTemplateIdAsFileName ? str : Uri.parse(Uri.decode(str2)).getLastPathSegment();
                synchronized (TemplateCache.class) {
                    File file = new File(TemplateCache.this.rootDir, lastPathSegment);
                    if (file.exists()) {
                        return null;
                    }
                    TemplateCache.this.writeTemplateToFile(bArrLoadUrl, file);
                    if (file.isFile() && file.length() > 0) {
                        try {
                            TemplateCache.this.fileCache.store(str, file);
                        } catch (Throwable unused) {
                        }
                    }
                    return null;
                }
            }
        }.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        return bArrLoadUrl;
    }

    private File getAvailableParentDir() {
        File filesDir = this.context.getFilesDir();
        if (filesDir != null && filesDir.canWrite()) {
            return filesDir;
        }
        File cacheDir = this.context.getCacheDir();
        if (cacheDir != null && cacheDir.canWrite()) {
            return cacheDir;
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                File externalFilesDir = this.context.getExternalFilesDir(null);
                if (externalFilesDir != null && externalFilesDir.canWrite()) {
                    return externalFilesDir;
                }
                File externalCacheDir = this.context.getExternalCacheDir();
                if (externalCacheDir != null && externalCacheDir.canWrite()) {
                    return externalCacheDir;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private byte[] readAllBytes(File file) throws IOException {
        int i12;
        long length = file.length();
        if (length > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        int iMax = (int) length;
        byte[] bArrCopyOf = new byte[iMax];
        int i13 = 0;
        while (true) {
            int i14 = fileInputStream.read(bArrCopyOf, i13, iMax - i13);
            if (i14 > 0) {
                i13 += i14;
            } else {
                if (i14 < 0 || (i12 = fileInputStream.read()) < 0) {
                    break;
                }
                if (iMax <= MAX_BUFFER_SIZE - iMax) {
                    iMax = Math.max(iMax << 1, 8192);
                } else {
                    if (iMax == MAX_BUFFER_SIZE) {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                    iMax = MAX_BUFFER_SIZE;
                }
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, iMax);
                bArrCopyOf[i13] = (byte) i12;
                i13++;
            }
        }
        fileInputStream.close();
        return iMax == i13 ? bArrCopyOf : Arrays.copyOf(bArrCopyOf, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0013: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:20), block:B:8:0x0013 */
    public File writeTemplateToFile(byte[] bArr, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        OutputStream outputStream;
        OutputStream outputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bufferedOutputStream.write(bArr);
                } catch (Exception unused) {
                    if (file != null) {
                        file.delete();
                        file = null;
                    }
                    if (bufferedOutputStream != null) {
                    }
                    return file;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream2 = outputStream;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (outputStream2 != null) {
                outputStream2.close();
            }
            throw th;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException unused4) {
        }
        return file;
    }

    public synchronized void clearFileCache() {
        FileCache.deleteFiles(this.context, this.rootDir, this.dbName);
        this.fileCache = new FileCache(this.context, this.rootDir, this.dbName, this.fileCapacity);
        AppCacheCleaner.deleteCache(this.context);
    }

    public synchronized void clearMemCache() {
        this.memCache.evictAll();
    }

    public byte[] fetchTemplateFromDisk(String str, TemplatePerfInfo templatePerfInfo) {
        byte[] templateFromFile;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileCache.CacheEntry cacheEntryLookup = this.fileCache.lookup(str);
        if (cacheEntryLookup != null) {
            templateFromFile = readTemplateFromFile(cacheEntryLookup.cacheFile);
            if (templateFromFile != null && templateFromFile.length > 0) {
                this.memCache.put(str, templateFromFile);
            }
        } else {
            templateFromFile = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        templatePerfInfo.phase = 2;
        templatePerfInfo.fileCostTimeMillis = jCurrentTimeMillis2 - jCurrentTimeMillis;
        return templateFromFile;
    }

    public byte[] fetchTemplateFromMemory(String str, TemplatePerfInfo templatePerfInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = this.memCache.get(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        templatePerfInfo.phase = 1;
        templatePerfInfo.memCostTimeMillis = jCurrentTimeMillis2 - jCurrentTimeMillis;
        return bArr;
    }

    public File getRootDir() {
        return this.rootDir;
    }

    public byte[] getTemplateById(String str, String str2, TemplatePerfInfo templatePerfInfo) {
        byte[] bArrFetchTemplateFromMemory = fetchTemplateFromMemory(str, templatePerfInfo);
        if (bArrFetchTemplateFromMemory != null) {
            return bArrFetchTemplateFromMemory;
        }
        byte[] bArrFetchTemplateFromDisk = fetchTemplateFromDisk(str, templatePerfInfo);
        return bArrFetchTemplateFromDisk != null ? bArrFetchTemplateFromDisk : fetchTemplateFromRemote(str, str2, templatePerfInfo);
    }

    public byte[] readTemplateFromFile(File file) {
        try {
            return readAllBytes(file);
        } catch (IOException unused) {
            return null;
        }
    }

    private TemplateCache(Builder builder) {
        this.httpLoader = DEFAULT_HTTP_LOADER;
        this.rootDirName = builder.rootDirName;
        Context context = builder.context;
        this.context = context;
        String str = builder.dbName;
        this.dbName = str;
        int i12 = builder.memCacheSize;
        this.memCacheSize = i12;
        long j12 = builder.fileCapacity;
        this.fileCapacity = j12;
        this.useTemplateIdAsFileName = builder.useTemplateIdAsFileName;
        File fileCreateRootDir = createRootDir();
        this.rootDir = fileCreateRootDir;
        this.memCache = new LruCache<>(i12);
        this.fileCache = new FileCache(context, fileCreateRootDir, str, j12);
    }
}
