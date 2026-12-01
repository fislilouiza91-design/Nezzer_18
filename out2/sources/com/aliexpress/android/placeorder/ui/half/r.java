package com.aliexpress.android.placeorder.ui.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @NotNull
    public final SemiSummaryPageFragment$renderLines$renderContext$1 b;

    @NotNull
    public final SemiSummaryPageFragment$renderLines$renderContext$2 c;

    public r(@Nullable String str, @NotNull SemiSummaryPageFragment$renderLines$renderContext$1 semiSummaryPageFragment$renderLines$renderContext$1, @NotNull SemiSummaryPageFragment$renderLines$renderContext$2 semiSummaryPageFragment$renderLines$renderContext$2) {
        this.a = str;
        this.b = semiSummaryPageFragment$renderLines$renderContext$1;
        this.c = semiSummaryPageFragment$renderLines$renderContext$2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-473734496") ? (String) iSurgeon.surgeon$dispatch("-473734496", new Object[]{this}) : this.a;
    }

    @NotNull
    public final kv1.q<Integer, SemiSummaryData.SummaryLine, SemiSummaryData.LineBlock, kotlin.l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "60764874") ? (kv1.q) iSurgeon.surgeon$dispatch("60764874", new Object[]{this}) : this.c;
    }

    @NotNull
    public final kv1.p<String, String, kotlin.l> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1148686180") ? (kv1.p) iSurgeon.surgeon$dispatch("-1148686180", new Object[]{this}) : this.b;
    }
}
