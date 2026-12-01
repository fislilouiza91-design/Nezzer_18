package com.taobao.message.common.inter.service.listener;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface GetFinalResultCacheListener2<T, C> extends GetFinalResultCacheListener<T, C>, GetResultListener2<T, C> {
    void onFinalSuccess(T t7, C c12, @Nullable DataInfo dataInfo);
}
