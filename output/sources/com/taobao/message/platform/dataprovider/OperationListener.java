package com.taobao.message.platform.dataprovider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OperationListener<T, S> {
    void onError(String str, String str2, Object obj);

    void onSuccess(T t7, S s12);
}
