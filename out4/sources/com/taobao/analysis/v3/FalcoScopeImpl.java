package com.taobao.analysis.v3;

import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.impl.OTScope;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class FalcoScopeImpl extends OTScope implements FalcoScope {
    public FalcoScopeImpl(FalcoScopeManagerImpl falcoScopeManagerImpl, Span span) {
        super(falcoScopeManagerImpl, span);
    }
}
