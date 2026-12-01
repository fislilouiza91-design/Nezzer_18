package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final y a = new y();

    public final boolean a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898723907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-898723907", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return i >= 2;
    }

    public final boolean b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699362906")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("699362906", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return i2 <= 0 || i < i2;
    }

    public final boolean c(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107410337")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1107410337", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        return z && !z2;
    }
}
