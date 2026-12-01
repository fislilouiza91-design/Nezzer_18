package com.taobao.analysis.v3;

import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.impl.OTScopeManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class FalcoScopeManagerImpl extends OTScopeManager implements FalcoScopeManager {
    @Override // com.taobao.analysis.v3.FalcoScopeManager
    public FalcoScope activate(FalcoSpan falcoSpan) {
        return new FalcoScopeImpl(this, falcoSpan);
    }

    @Override // com.taobao.opentracing.impl.OTScopeManager, com.taobao.opentracing.api.ScopeManager
    public FalcoSpan activeSpan() {
        return (FalcoSpan) super.activeSpan();
    }

    @Override // com.taobao.opentracing.impl.OTScopeManager, com.taobao.opentracing.api.ScopeManager
    public FalcoScope activate(Span span) {
        return new FalcoScopeImpl(this, span);
    }
}
