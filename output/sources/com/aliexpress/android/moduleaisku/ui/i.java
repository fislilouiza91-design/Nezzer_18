package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements he0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // he0.a
    public final void a(@NotNull SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966888446")) {
            iSurgeon.surgeon$dispatch("966888446", new Object[]{this, selectedShippingInfo});
        } else {
            kotlin.jvm.internal.i.f(selectedShippingInfo, "selectedShippingInfo");
        }
    }
}
