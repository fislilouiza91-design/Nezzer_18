package com.taobao.phenix.loader.network;

import com.taobao.phenix.entity.ResponseData;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface HttpLoader {

    public interface FinishCallback {
        void onError(Exception exc);

        void onFinished(ResponseData responseData);
    }

    void connectTimeout(int i12);

    Future<?> load(String str, Map<String, String> map, FinishCallback finishCallback);

    void readTimeout(int i12);
}
