package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1197881054") ? ((Boolean) iSurgeon.surgeon$dispatch("1197881054", new Object[]{this, iGalaxyComponent})).booleanValue() : kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_oml_order_actions_std");
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23112399")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-23112399", new Object[]{this, iGalaxyComponent});
        }
        l lVar = new l(iGalaxyComponent);
        lVar.f1(iGalaxyComponent.getFields());
        return lVar;
    }
}
