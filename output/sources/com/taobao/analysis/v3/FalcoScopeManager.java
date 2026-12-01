package com.taobao.analysis.v3;

import com.taobao.opentracing.api.ScopeManager;
import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoScopeManager extends ScopeManager {
    FalcoScope activate(FalcoSpan falcoSpan);

    @Override // com.taobao.opentracing.api.ScopeManager
    FalcoScope activate(Span span);

    @Override // com.taobao.opentracing.api.ScopeManager
    FalcoSpan activeSpan();
}
