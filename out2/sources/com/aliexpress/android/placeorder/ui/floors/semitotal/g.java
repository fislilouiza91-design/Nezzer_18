package com.aliexpress.android.placeorder.ui.floors.semitotal;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.half.SemiTotalFloorData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475865520")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1475865520", new Object[]{this, iGalaxyComponent});
        }
        if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), SemiTotalFloorData.COMP_NAME)) {
            return new h(iGalaxyComponent);
        }
        return null;
    }
}
