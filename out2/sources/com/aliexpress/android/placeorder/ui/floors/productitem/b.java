package com.aliexpress.android.placeorder.ui.floors.productitem;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879911932")) {
            return (jt.b) iSurgeon.surgeon$dispatch("879911932", new Object[]{this, iGalaxyComponent});
        }
        if (!kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "aeg_group_info_std")) {
            return null;
        }
        if (kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), "native") && iGalaxyComponent.getExtension() == null) {
            return null;
        }
        return new ProductItemListViewModelWithAHE(iGalaxyComponent);
    }
}
