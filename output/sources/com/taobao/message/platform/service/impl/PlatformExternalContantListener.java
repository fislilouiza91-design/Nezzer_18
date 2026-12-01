package com.taobao.message.platform.service.impl;

import com.taobao.message.common.inter.service.listener.GetResultCacheListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public interface PlatformExternalContantListener<T, C> extends GetResultCacheListener<T, C> {
    void onExternalCache(T t7, C c12);

    void onExternalResult(T t7, C c12);
}
