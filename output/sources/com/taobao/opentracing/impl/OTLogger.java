package com.taobao.opentracing.impl;

import com.taobao.opentracing.api.Logger;
import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OTLogger implements Logger {
    private static final String TAG = "OpenTracing";

    @Override // com.taobao.opentracing.api.Logger
    public void debugLog(Span span, String str) {
        span.toString();
    }

    @Override // com.taobao.opentracing.api.Logger
    public void finishSpan(Span span) {
        span.toString();
    }

    @Override // com.taobao.opentracing.api.Logger
    public void releaseLog(Span span, String str) {
        span.toString();
    }

    @Override // com.taobao.opentracing.api.Logger
    public void startSpan(Span span) {
        span.toString();
    }
}
