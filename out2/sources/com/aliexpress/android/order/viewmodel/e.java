package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702365264") ? ((Boolean) iSurgeon.surgeon$dispatch("-1702365264", new Object[]{this, iGalaxyComponent})).booleanValue() : kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_om_detail_delay_compensation_std");
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426780547") ? (jt.b) iSurgeon.surgeon$dispatch("426780547", new Object[]{this, iGalaxyComponent}) : new d(iGalaxyComponent);
    }
}
