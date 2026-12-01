package com.taobao.opentracing.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Logger {
    void debugLog(Span span, String str);

    void finishSpan(Span span);

    void releaseLog(Span span, String str);

    void startSpan(Span span);
}
