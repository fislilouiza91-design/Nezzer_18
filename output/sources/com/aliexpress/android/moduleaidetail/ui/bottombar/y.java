package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f21220a = new y();

    public final boolean a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898723907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-898723907", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return i12 >= 2;
    }

    public final boolean b(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699362906")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("699362906", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
        }
        return i13 <= 0 || i12 < i13;
    }

    public final boolean c(boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107410337")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1107410337", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)})).booleanValue();
        }
        return z12 && !z13;
    }
}
