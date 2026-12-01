package com.taobao.tao.log.interceptor;

import android.annotation.SuppressLint;
import android.content.Context;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class RealTimeLogWriteListener implements ITLogWriteCallback {
    private static final String TAG = "RealTimeLogListener";
    private RealTimeLogConfig config;
    private final Context context;
    private final AtomicInteger index = new AtomicInteger(0);
    private final ITLogRealTimeUploader uploader;

    public RealTimeLogWriteListener(Context context, RealTimeLogConfig realTimeLogConfig, ITLogRealTimeUploader iTLogRealTimeUploader) {
        this.context = context;
        this.uploader = iTLogRealTimeUploader;
        this.config = realTimeLogConfig;
    }

    private boolean canUpload(LogCategory logCategory, LogLevel logLevel, String str, String str2) {
        RealTimeLogConfig realTimeLogConfig = this.config;
        if (realTimeLogConfig != null) {
            long j = realTimeLogConfig.expireTime;
            if (j == -1 || j >= System.currentTimeMillis()) {
                if (this.uploader == null || !this.config.enable) {
                    return false;
                }
                if (logCategory == LogCategory.CodeLog && logLevel.ordinal() < this.config.level) {
                    return false;
                }
                List<String> list = this.config.moduleList;
                if (list != null && !list.contains(str)) {
                    return false;
                }
                List<String> list2 = this.config.tagList;
                return list2 == null || list2.contains(str2);
            }
        }
        RealTimeLogManager.stop(this.context, 6);
        return false;
    }

    @SuppressLint({"DefaultLocale"})
    private String formatLog(long j, long j2, long j3, LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3) {
        return String.format("%s%s%d%s%s%s%d%s%d%s%d%s%s%s%s%s%s%s", logLevel.getName(), TLogConstant.COL_SEPARATOR, Long.valueOf(j), TLogConstant.COL_SEPARATOR, logCategory.getName(), TLogConstant.COL_SEPARATOR, Integer.valueOf(this.index.incrementAndGet()), TLogConstant.COL_SEPARATOR, Long.valueOf(j2), TLogConstant.COL_SEPARATOR, Long.valueOf(j3), TLogConstant.COL_SEPARATOR, str, TLogConstant.COL_SEPARATOR, str2, TLogConstant.COL_SEPARATOR, str3, TLogConstant.ROW_SEPARATOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(int i, String str) {
        String.format("onUploadStop! reason: %d, errCode: %s", Integer.valueOf(i), str);
        RealTimeLogManager.stop(this.context, i);
    }

    @Override // com.taobao.tao.log.interceptor.ITLogWriteCallback
    public void onLogWrite(long j, long j2, long j3, LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3) {
        if (canUpload(logCategory, logLevel, str, str2)) {
            this.uploader.onUpload(formatLog(j, j2, j3, logLevel, logCategory, str, str2, str3));
        }
    }

    public void start() {
        ITLogRealTimeUploader iTLogRealTimeUploader = this.uploader;
        if (iTLogRealTimeUploader != null) {
            iTLogRealTimeUploader.init(this.context, this.config, new ITLogRealTimeUploader.UploadCallback() { // from class: com.taobao.tao.log.interceptor.d
                @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader.UploadCallback
                public final void onUploadStop(int i, String str) {
                    this.a.lambda$start$0(i, str);
                }
            });
            TLogInterceptorManager.addWriteCallback(this.context, this);
        }
    }

    public void stop() {
        TLogInterceptorManager.removeWriteCallback(this);
        ITLogRealTimeUploader iTLogRealTimeUploader = this.uploader;
        if (iTLogRealTimeUploader != null) {
            iTLogRealTimeUploader.destroy();
        }
    }

    public void updateConfig(RealTimeLogConfig realTimeLogConfig) {
        this.config = realTimeLogConfig;
        ITLogRealTimeUploader iTLogRealTimeUploader = this.uploader;
        if (iTLogRealTimeUploader != null) {
            iTLogRealTimeUploader.updateConfig(realTimeLogConfig);
        }
    }
}
