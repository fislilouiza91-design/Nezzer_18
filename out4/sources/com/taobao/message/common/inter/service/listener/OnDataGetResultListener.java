package com.taobao.message.common.inter.service.listener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface OnDataGetResultListener<T, C> {
    void onComplete(C c);

    void onData(T t, DataInfo dataInfo, C c);

    void onError(String str, String str2, C c);
}
