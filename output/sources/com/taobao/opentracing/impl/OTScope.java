package com.taobao.opentracing.impl;

import com.taobao.opentracing.api.Scope;
import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OTScope implements Scope {
    private final OTScopeManager scopeManager;
    private final OTScope toRestore;
    private final Span wrapped;

    public OTScope(OTScopeManager oTScopeManager, Span span) {
        this.scopeManager = oTScopeManager;
        this.wrapped = span;
        this.toRestore = oTScopeManager.tlsScope.get();
        oTScopeManager.tlsScope.set(this);
    }

    @Override // com.taobao.opentracing.api.Scope, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.scopeManager.tlsScope.get() != this) {
            return;
        }
        this.scopeManager.tlsScope.set(this.toRestore);
    }

    public Span span() {
        return this.wrapped;
    }
}
