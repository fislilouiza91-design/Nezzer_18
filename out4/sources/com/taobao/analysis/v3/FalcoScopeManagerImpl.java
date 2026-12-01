package com.taobao.analysis.v3;

import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.impl.OTScopeManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class FalcoScopeManagerImpl extends OTScopeManager implements FalcoScopeManager {
    @Override // com.taobao.analysis.v3.FalcoScopeManager
    public FalcoScope activate(FalcoSpan falcoSpan) {
        return new FalcoScopeImpl(this, falcoSpan);
    }

    @Override // com.taobao.analysis.v3.FalcoScopeManager
    /* JADX INFO: renamed from: activeSpan, reason: merged with bridge method [inline-methods] */
    public FalcoSpan m107activeSpan() {
        return (FalcoSpan) super.activeSpan();
    }

    @Override // com.taobao.analysis.v3.FalcoScopeManager
    /* JADX INFO: renamed from: activate, reason: merged with bridge method [inline-methods] */
    public FalcoScope m106activate(Span span) {
        return new FalcoScopeImpl(this, span);
    }
}
