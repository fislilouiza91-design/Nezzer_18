package com.aliexpress.android.placeorder.ui.floors.semiaddress;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.half.SemiAddressFloorData;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661475706")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1661475706", new Object[]{this, iGalaxyComponent});
        }
        if (i.a(iGalaxyComponent.getCompName(), SemiAddressFloorData.COMP_NAME)) {
            return new c(iGalaxyComponent);
        }
        return null;
    }
}
