package com.taobao.tao.log.interceptor;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ITLogRealTimeUploader {

    public interface UploadCallback {
        void onUploadStop(int i12, String str);
    }

    void destroy();

    void init(Context context, RealTimeLogConfig realTimeLogConfig, UploadCallback uploadCallback);

    void onUpload(String str);

    void updateConfig(RealTimeLogConfig realTimeLogConfig);
}
