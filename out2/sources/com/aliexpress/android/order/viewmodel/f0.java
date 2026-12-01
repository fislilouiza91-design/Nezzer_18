package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f0 extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-950596785")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-950596785", new Object[]{this, iGalaxyComponent})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_oml_recommend_std") || kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_oml_recommend");
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-573044638") ? (jt.b) iSurgeon.surgeon$dispatch("-573044638", new Object[]{this, iGalaxyComponent}) : new e0(iGalaxyComponent);
    }
}
