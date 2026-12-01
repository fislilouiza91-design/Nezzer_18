package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiAddressFloorData;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashSet a = new LinkedHashSet();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-118809122") ? ((Boolean) iSurgeon.surgeon$dispatch("-118809122", new Object[]{this, SemiAddressFloorData.COMP_NAME})).booleanValue() : this.a.add(SemiAddressFloorData.COMP_NAME);
    }
}
