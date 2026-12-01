package com.taobao.weaver.prefetch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface PrefetchDataCallback {
    void onComplete(PrefetchDataResponse prefetchDataResponse);

    void onError(String str, String str2);
}
