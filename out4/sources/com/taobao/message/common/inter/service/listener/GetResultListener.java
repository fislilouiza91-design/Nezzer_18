package com.taobao.message.common.inter.service.listener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface GetResultListener<T, C> {
    void onError(String str, String str2, C c);

    void onSuccess(T t, C c);
}
