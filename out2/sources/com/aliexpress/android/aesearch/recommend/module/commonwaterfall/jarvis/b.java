package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import oy.j;
import py.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i a;

    @NotNull
    public final CommonRecommendJarvisController b;

    public b(@NotNull i iVar, @NotNull CommonRecommendJarvisController commonRecommendJarvisController) {
        this.a = iVar;
        this.b = commonRecommendJarvisController;
    }

    @NotNull
    public final j a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "729467714") ? (j) iSurgeon.surgeon$dispatch("729467714", new Object[]{this}) : this.b.f(this.a.b());
    }
}
