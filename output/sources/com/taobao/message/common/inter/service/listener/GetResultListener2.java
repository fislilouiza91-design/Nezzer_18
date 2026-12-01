package com.taobao.message.common.inter.service.listener;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface GetResultListener2<T, C> extends GetResultListener<T, C> {
    void onSuccess(T t7, C c12, @Nullable DataInfo dataInfo);
}
