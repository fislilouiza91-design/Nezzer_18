package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d0 extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-379412450") ? ((Boolean) iSurgeon.surgeon$dispatch("-379412450", new Object[]{this, iGalaxyComponent})).booleanValue() : kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_omd_status_reminder_std");
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793825679") ? (jt.b) iSurgeon.surgeon$dispatch("-793825679", new Object[]{this, iGalaxyComponent}) : new c0(iGalaxyComponent);
    }
}
