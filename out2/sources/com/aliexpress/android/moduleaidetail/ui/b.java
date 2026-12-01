package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends com.aliexpress.anc.core.container.vm.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIDetailPageSource o;

    public b(@NotNull AIDetailPageSource aIDetailPageSource) {
        super(new androidx.lifecycle.e0(aIDetailPageSource));
        this.o = aIDetailPageSource;
    }

    public final void p1(@NotNull com.alibaba.arch.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766178526")) {
            iSurgeon.surgeon$dispatch("-1766178526", new Object[]{this, hVar});
        } else {
            kotlin.jvm.internal.i.f(hVar, "newState");
            this.o.h0(hVar);
        }
    }
}
