package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.category.types.CategoryFeedDecision;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CategoryFeedDecision a(@NotNull hx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025423292")) {
            return (CategoryFeedDecision) iSurgeon.surgeon$dispatch("-2025423292", new Object[]{this, bVar});
        }
        kotlin.jvm.internal.i.f(bVar, ManifestProperty.FetchType.CONFIG);
        if (bVar.f()) {
            return CategoryFeedDecision.REAL_REQUEST;
        }
        if (bVar.d()) {
            return CategoryFeedDecision.SKIP_UPDATE;
        }
        if (bVar.c()) {
            return CategoryFeedDecision.CACHE_THEN_REFRESH;
        }
        return bVar.h() != null ? CategoryFeedDecision.RENDER_PREFETCH : CategoryFeedDecision.EMPTY_RECOMMEND;
    }
}
