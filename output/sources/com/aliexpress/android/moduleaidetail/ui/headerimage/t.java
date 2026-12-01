package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t f21645a = new t();

    public final boolean a(int i12, int i13, boolean z12, boolean z13, boolean z14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415508690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-415508690", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14)})).booleanValue();
        }
        return i12 > i13 && z12 && z13 && z14;
    }
}
