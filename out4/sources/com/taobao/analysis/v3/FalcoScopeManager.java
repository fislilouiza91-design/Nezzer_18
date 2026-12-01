package com.taobao.analysis.v3;

import com.taobao.opentracing.api.ScopeManager;
import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoScopeManager extends ScopeManager {
    FalcoScope activate(FalcoSpan falcoSpan);

    FalcoScope activate(Span span);

    FalcoSpan activeSpan();
}
