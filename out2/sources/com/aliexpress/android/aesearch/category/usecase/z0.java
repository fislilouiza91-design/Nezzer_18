package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a(@NotNull xw.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025450912")) {
            return (Map) iSurgeon.surgeon$dispatch("-2025450912", new Object[]{this, fVar});
        }
        String strA = fVar.a();
        return (strA == null || strA.length() == 0) ? kotlin.collections.i0.e() : com.alibaba.global.payment.cards.d.a("categoryRecommendInfo", fVar.a());
    }
}
