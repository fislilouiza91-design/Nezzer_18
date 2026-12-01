package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final t a = new t();

    public final boolean a(int i, int i2, boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415508690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-415508690", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)})).booleanValue();
        }
        return i > i2 && z && z2 && z3;
    }
}
