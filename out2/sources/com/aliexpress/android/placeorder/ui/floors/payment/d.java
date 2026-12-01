package com.aliexpress.android.placeorder.ui.floors.payment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815090982")) {
            return (jt.b) iSurgeon.surgeon$dispatch("815090982", new Object[]{this, iGalaxyComponent});
        }
        String compName = iGalaxyComponent.getCompName();
        if (compName == null || !t.t(compName, "aeg_payment_checkout_std", false)) {
            return null;
        }
        return new b(iGalaxyComponent);
    }
}
