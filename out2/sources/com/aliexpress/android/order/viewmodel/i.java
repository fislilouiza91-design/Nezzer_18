package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1247694637") ? ((Boolean) iSurgeon.surgeon$dispatch("1247694637", new Object[]{this, iGalaxyComponent})).booleanValue() : kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), IGlobalHouyiService.Constant.TYPE_AHE);
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "844668608") ? (jt.b) iSurgeon.surgeon$dispatch("844668608", new Object[]{this, iGalaxyComponent}) : new h(iGalaxyComponent);
    }
}
