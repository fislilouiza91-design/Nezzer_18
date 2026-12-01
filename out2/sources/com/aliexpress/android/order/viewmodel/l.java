package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean o;

    public l(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        this.o = true;
    }

    @Override // com.aliexpress.android.order.viewmodel.j
    public final int P0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102006119")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-102006119", new Object[]{this, str})).intValue();
        }
        if (str.equals("primary") ? true : str.equals("primary_outline")) {
            return -2948324;
        }
        return super.P0(str);
    }

    @Override // com.aliexpress.android.order.viewmodel.j
    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "989400078") ? ((Boolean) iSurgeon.surgeon$dispatch("989400078", new Object[]{this})).booleanValue() : this.o;
    }
}
