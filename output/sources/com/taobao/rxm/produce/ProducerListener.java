package com.taobao.rxm.produce;

import com.taobao.rxm.request.RequestContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ProducerListener<T extends RequestContext> {
    void onEnterIn(T t7, Class cls, boolean z12, boolean z13);

    void onExitOut(T t7, Class cls, boolean z12, boolean z13, boolean z14);
}
