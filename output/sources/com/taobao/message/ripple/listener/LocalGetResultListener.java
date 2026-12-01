package com.taobao.message.ripple.listener;

import com.taobao.message.common.inter.service.listener.GetResultListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface LocalGetResultListener<T, V> extends GetResultListener<T, V> {
    void onLocalDataReady(T t7, V v12);

    void onLocalResultFailed(String str, String str2, V v12);

    void onLocalResultSuccess(T t7, V v12);
}
