package com.taobao.opentracing.impl.propagation;

import com.taobao.opentracing.impl.OTSpanContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Codec<T> {
    OTSpanContext extract(T t7);

    void inject(OTSpanContext oTSpanContext, T t7);
}
