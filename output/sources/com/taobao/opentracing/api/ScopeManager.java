package com.taobao.opentracing.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ScopeManager {
    Scope activate(Span span);

    Span activeSpan();
}
