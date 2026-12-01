package com.taobao.tao.log.interceptor;

import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ISpanLogCallback {
    void onSpanFinish(Span span);
}
