package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k2 implements t70.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuPanelFragment a;

    public k2(AISkuPanelFragment aISkuPanelFragment) {
        this.a = aISkuPanelFragment;
    }

    @Override // t70.d
    public final void a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749417733")) {
            iSurgeon.surgeon$dispatch("1749417733", new Object[]{this, str, str2, "findsimilar"});
            return;
        }
        com.aliexpress.android.moduleaisku.util.w wVar = this.a.K;
        if (wVar != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVar, str, str2, "findsimilar", null, 120);
        } else {
            kotlin.jvm.internal.i.o("skuTracker");
            throw null;
        }
    }

    @Override // t70.d
    public final void b(@NotNull String str, @NotNull String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013274850")) {
            iSurgeon.surgeon$dispatch("2013274850", new Object[]{this, str, str2, "findsimilar", Boolean.valueOf(z)});
            return;
        }
        com.aliexpress.android.moduleaisku.util.w wVar = this.a.K;
        if (wVar != null) {
            com.aliexpress.android.moduleaisku.util.w.a(wVar, str, str2, "findsimilar", null, z, 24);
        } else {
            kotlin.jvm.internal.i.o("skuTracker");
            throw null;
        }
    }
}
