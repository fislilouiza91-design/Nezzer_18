package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i0 extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140728169")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2140728169", new Object[]{this, iGalaxyComponent})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), "native") && kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_oml_search_recommend_std");
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1419454550") ? (jt.b) iSurgeon.surgeon$dispatch("-1419454550", new Object[]{this, iGalaxyComponent}) : new h0(iGalaxyComponent);
    }
}
