package com.taobao.message.common.inter.service.listener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface OnDataGetResultListener<T, C> {
    void onComplete(C c12);

    void onData(T t7, DataInfo dataInfo, C c12);

    void onError(String str, String str2, C c12);
}
