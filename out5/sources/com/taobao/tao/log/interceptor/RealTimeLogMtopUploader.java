package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.fragment.app.g;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.ui.event.j;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RealTimeLogMtopUploader implements ITLogRealTimeUploader {
    private static final int MAX_UPLOAD_INTERVAL = 30;
    private static final int MIN_UPLOAD_INTERVAL = 3;
    private static final String REAL_LOG_MTOP_API_NAME = "mtop.alibaba.emas.publish.update.resource.upload";
    private static final String REAL_LOG_MTOP_API_VER = "1.0";
    private static final String TAG = "RealTimeMtopUploader";
    private static long dropLength;
    private static long fileCompressLength;
    private static long sendLength;
    private static long totalCompressLength;
    private static long writeLogLength;
    private RealTimeLogConfig config;
    private ThreadPoolExecutor consumer;
    private Context context;
    private final List<String> exitErrorCode;
    private final String identifier;
    private final AtomicBoolean isInit;
    private CompressBlockQueue logQueue;
    private final String mtopInstanceID;
    private ThreadPoolExecutor producer;
    private ITLogRealTimeUploader.UploadCallback stopCallback;

    public static class CompressBlockQueue {
        private static final String TAG = "CompressBlockQueue";
        private RealTimeLogConfig config;
        private int flushWaitTime;
        private int forceFlushTime;
        private boolean isDestroy;
        private final StringBuilder logCache;
        private final Condition notEmpty;
        private final ReentrantLock queueLock;
        private long queueSize;
        private int queueWaitTime;
        private final LinkedList<byte[]> sendQueue;

        public CompressBlockQueue(RealTimeLogConfig realTimeLogConfig) {
            updateConfig(realTimeLogConfig);
            this.logCache = new StringBuilder(realTimeLogConfig.compressSize);
            this.sendQueue = new LinkedList<>();
            ReentrantLock reentrantLock = new ReentrantLock();
            this.queueLock = reentrantLock;
            this.notEmpty = reentrantLock.newCondition();
            this.queueSize = 0L;
            this.isDestroy = false;
        }

        private boolean flushCacheToQueue(long j) {
            int length = this.logCache.length();
            long j2 = length;
            if (j2 > j) {
                byte[] bArrCompress = RealTimeLogMtopUploader.compress(this.logCache.toString());
                if (bArrCompress == null) {
                    RealTimeLogMtopUploader.access$214(j2);
                    return false;
                }
                RealTimeLogMtopUploader.access$314(bArrCompress.length);
                this.logCache.delete(0, length);
                if (this.sendQueue.add(bArrCompress)) {
                    this.queueSize += (long) bArrCompress.length;
                    String.format("Move Log Cache(compress %d --> %d) to Log Queue(len=%d, count=%d). FlushSize=%d", Integer.valueOf(length), Integer.valueOf(bArrCompress.length), Long.valueOf(this.queueSize), Integer.valueOf(this.sendQueue.size()), Long.valueOf(j));
                    while (this.queueSize > this.config.bufferSize) {
                        byte[] bArrPoll = this.sendQueue.poll();
                        if (bArrPoll != null) {
                            int length2 = bArrPoll.length;
                            long j3 = length2;
                            RealTimeLogMtopUploader.access$414(j3);
                            this.queueSize -= j3;
                            String.format("[Data Lost] Queue is full. Remove data(len=%d) from Queue(len=%d, count=%d)", Integer.valueOf(length2), Long.valueOf(this.queueSize), Integer.valueOf(this.sendQueue.size()));
                        }
                    }
                    return true;
                }
                RealTimeLogMtopUploader.access$414(bArrCompress.length);
            }
            return false;
        }

        public void add(String str) throws InterruptedException {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lockInterruptibly();
            try {
                this.logCache.append(str);
                RealTimeLogMtopUploader.access$114(str.length());
                if (flushCacheToQueue(this.config.compressSize)) {
                    this.notEmpty.signal();
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        public boolean addFirst(byte[] bArr) throws InterruptedException {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lockInterruptibly();
            try {
                if (this.queueSize + ((long) bArr.length) >= this.config.bufferSize) {
                    return false;
                }
                this.sendQueue.offerFirst(bArr);
                this.queueSize += (long) bArr.length;
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public void destroy() {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lock();
            try {
                this.isDestroy = true;
                StringBuilder sb = this.logCache;
                sb.delete(0, sb.length());
                this.sendQueue.clear();
                this.notEmpty.signal();
            } finally {
                reentrantLock.unlock();
            }
        }

        public long queueLength() {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lock();
            try {
                return this.queueSize;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Nullable
        public byte[] take() throws InterruptedException {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lockInterruptibly();
            do {
                try {
                    if (!this.sendQueue.isEmpty()) {
                        byte[] bArrPoll = this.sendQueue.poll();
                        if (bArrPoll != null) {
                            this.queueSize -= (long) bArrPoll.length;
                        }
                        reentrantLock.unlock();
                        return bArrPoll;
                    }
                    if (this.notEmpty.await(this.queueWaitTime, TimeUnit.SECONDS)) {
                        this.flushWaitTime = 0;
                    } else if (this.sendQueue.isEmpty()) {
                        int i = this.flushWaitTime + this.queueWaitTime;
                        this.flushWaitTime = i;
                        if (i < this.forceFlushTime) {
                            flushCacheToQueue(this.config.compressSize / 3);
                        } else {
                            this.flushWaitTime = 0;
                            flushCacheToQueue(0L);
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } while (!this.isDestroy);
            reentrantLock.unlock();
            return null;
        }

        public void updateConfig(RealTimeLogConfig realTimeLogConfig) {
            this.config = realTimeLogConfig;
            int i = realTimeLogConfig.updateInterval;
            this.queueWaitTime = i;
            if (i < 3) {
                this.queueWaitTime = 3;
            } else if (i > 30) {
                this.queueWaitTime = 30;
            }
            this.forceFlushTime = Math.min(this.queueWaitTime * 3, 30);
            this.flushWaitTime = 0;
        }
    }

    public interface IUploadResult {
        void onError(String str, String str2);

        void onSuccess();
    }

    public RealTimeLogMtopUploader(String str, String str2) {
        this.mtopInstanceID = str;
        this.identifier = str2;
        this.isInit = new AtomicBoolean(false);
        ArrayList arrayList = new ArrayList();
        this.exitErrorCode = arrayList;
        arrayList.add("-1");
        arrayList.add(MessageService.MSG_DB_NOTIFY_DISMISS);
        arrayList.add("FAIL_SYS_API_NOT_FOUNDED");
    }

    public static /* synthetic */ long access$014(long j) {
        long j2 = sendLength + j;
        sendLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$114(long j) {
        long j2 = writeLogLength + j;
        writeLogLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$214(long j) {
        long j2 = fileCompressLength + j;
        fileCompressLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$314(long j) {
        long j2 = totalCompressLength + j;
        totalCompressLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$414(long j) {
        long j2 = dropLength + j;
        dropLength = j2;
        return j2;
    }

    @Nullable
    public static byte[] compress(String str) {
        if (str == null) {
            return null;
        }
        Deflater deflater = new Deflater(1);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                try {
                    deflaterOutputStream.write(str.getBytes("UTF-8"));
                    deflaterOutputStream.flush();
                    deflaterOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    deflaterOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        deflaterOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private void destroyExecutor() {
        this.producer.shutdownNow();
        this.producer = null;
        CompressBlockQueue compressBlockQueue = this.logQueue;
        if (compressBlockQueue != null) {
            compressBlockQueue.destroy();
        }
        this.consumer.shutdownNow();
        this.consumer = null;
    }

    private void getAndUploadLog() {
        while (this.isInit.get()) {
            try {
                final byte[] bArrTake = this.logQueue.take();
                if (bArrTake != null) {
                    String strEncodeToString = Base64.encodeToString(bArrTake, 0);
                    if (this.config.needWifi && !TLogUtils.checkNetworkIsWifi(this.context)) {
                        this.stopCallback.onUploadStop(10, "");
                        return;
                    } else {
                        String.format("Send log data to sever. Length=%d(%d)", Integer.valueOf(bArrTake.length), Integer.valueOf(strEncodeToString.length()));
                        mtopUpload(strEncodeToString, new IUploadResult() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMtopUploader.1
                            @Override // com.taobao.tao.log.interceptor.RealTimeLogMtopUploader.IUploadResult
                            public void onError(String str, String str2) {
                                try {
                                    if (RealTimeLogMtopUploader.this.exitErrorCode.contains(str)) {
                                        if (RealTimeLogMtopUploader.this.stopCallback != null) {
                                            RealTimeLogMtopUploader.this.stopCallback.onUploadStop(9, str);
                                            return;
                                        }
                                        return;
                                    }
                                    if (RealTimeLogMtopUploader.this.logQueue.addFirst(bArrTake)) {
                                        int length = bArrTake.length;
                                    } else {
                                        RealTimeLogMtopUploader.access$414(bArrTake.length);
                                        String.format("[Data Lost] Queue will full. Do not add data（len=%d）to Queue", Integer.valueOf(bArrTake.length));
                                    }
                                    String.format("Upload Log Failed. Log Write Len: %d(%d), Compress Len: %d Send Len: %d, Drop Len: %d, Queue Len:%d", Long.valueOf(RealTimeLogMtopUploader.writeLogLength), Long.valueOf(RealTimeLogMtopUploader.fileCompressLength), Long.valueOf(RealTimeLogMtopUploader.totalCompressLength), Long.valueOf(RealTimeLogMtopUploader.sendLength), Long.valueOf(RealTimeLogMtopUploader.dropLength), Long.valueOf(RealTimeLogMtopUploader.this.logQueue.queueLength()));
                                    synchronized (this) {
                                        wait(2000L);
                                    }
                                } catch (InterruptedException unused) {
                                }
                            }

                            @Override // com.taobao.tao.log.interceptor.RealTimeLogMtopUploader.IUploadResult
                            public void onSuccess() {
                                RealTimeLogMtopUploader.access$014(bArrTake.length);
                                String.format("Upload Log Success. Log Write Len: %d(%d), Compress Len: %d Send Len: %d, Drop Len: %d, Queue Len:%d", Long.valueOf(RealTimeLogMtopUploader.writeLogLength), Long.valueOf(RealTimeLogMtopUploader.fileCompressLength), Long.valueOf(RealTimeLogMtopUploader.totalCompressLength), Long.valueOf(RealTimeLogMtopUploader.sendLength), Long.valueOf(RealTimeLogMtopUploader.dropLength), Long.valueOf(RealTimeLogMtopUploader.this.logQueue.queueLength()));
                            }
                        });
                    }
                }
            } catch (InterruptedException | Exception unused) {
            }
        }
    }

    private void initExecutor() {
        this.logQueue = new CompressBlockQueue(this.config);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 20L, timeUnit, new LinkedBlockingQueue(), new b());
        this.producer = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 20L, timeUnit, new LinkedBlockingQueue(), new c());
        this.consumer = threadPoolExecutor2;
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        this.consumer.execute(new j(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$initExecutor$1(Runnable runnable) {
        return new Thread(runnable, "tlog-realtime-producer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$initExecutor$2(Runnable runnable) {
        return new Thread(runnable, "tlog-realtime-consumer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initExecutor$3() {
        try {
            getAndUploadLog();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUpload$0(String str) {
        try {
            this.logQueue.add(str);
        } catch (InterruptedException unused) {
        }
    }

    private void mtopUpload(String str, IUploadResult iUploadResult) {
        try {
            MtopRequest mtopRequest = new MtopRequest();
            mtopRequest.setApiName(REAL_LOG_MTOP_API_NAME);
            mtopRequest.setVersion("1.0");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("identifier", this.identifier);
            jSONObject.put("appVersion", TLogInitializer.getInstance().getAppVersion());
            jSONObject.put("resourceType", "realtime");
            jSONObject.put("resourceContent", str);
            mtopRequest.setData(jSONObject.toJSONString());
            HashMap map = new HashMap();
            map.put(INoCaptchaComponent.token, this.config.token);
            map.put("compressType", "zip");
            map.put("encryptType", "0");
            map.put(MtopJSBridge.MtopJSParam.DATA_TYPE, "0");
            MtopResponse mtopResponseSyncRequest = MtopBusiness.build(Mtop.instance(this.mtopInstanceID, this.context), mtopRequest).reqMethod(MethodEnum.POST).headers((Map<String, String>) map).setConnectionTimeoutMilliSecond(10000).setSocketTimeoutMilliSecond(10000).retryTime(3).syncRequest();
            if (mtopResponseSyncRequest.isApiSuccess()) {
                iUploadResult.onSuccess();
            } else {
                iUploadResult.onError(mtopResponseSyncRequest.getRetCode(), mtopResponseSyncRequest.getRetMsg());
            }
        } catch (Exception e) {
            if (iUploadResult != null) {
                iUploadResult.onError("EXCEPTION", e.getMessage());
            }
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void destroy() {
        if (this.isInit.get()) {
            this.isInit.set(false);
            try {
                destroyExecutor();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void init(Context context, RealTimeLogConfig realTimeLogConfig, ITLogRealTimeUploader.UploadCallback uploadCallback) {
        if (this.isInit.get()) {
            return;
        }
        this.context = context;
        this.config = realTimeLogConfig;
        this.stopCallback = uploadCallback;
        try {
            this.isInit.set(true);
            initExecutor();
        } catch (Exception unused) {
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void onUpload(String str) {
        if (this.isInit.get()) {
            this.producer.execute(new g(this, str, 2));
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void updateConfig(RealTimeLogConfig realTimeLogConfig) {
        this.config = realTimeLogConfig;
        this.logQueue.updateConfig(realTimeLogConfig);
    }

    public RealTimeLogMtopUploader() {
        this("INNER", "taobao4android");
    }
}
