package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19795a;

    public f() {
        this(false);
    }

    @NotNull
    public final f a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1627017579") ? (f) iSurgeon.surgeon$dispatch("-1627017579", new Object[]{this, Boolean.valueOf(z12)}) : new f(z12);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-815630598") ? ((Boolean) iSurgeon.surgeon$dispatch("-815630598", new Object[]{this})).booleanValue() : this.f19795a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068482311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2068482311", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof f) && this.f19795a == ((f) obj).f19795a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587164350")) {
            return ((Integer) iSurgeon.surgeon$dispatch("587164350", new Object[]{this})).intValue();
        }
        boolean z12 = this.f19795a;
        if (z12) {
            return 1;
        }
        return z12 ? 1 : 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "810118406") ? (String) iSurgeon.surgeon$dispatch("810118406", new Object[]{this}) : androidx.recyclerview.widget.c.c(new StringBuilder("BuildInFilterUiState(pendingVehicleRefresh="), this.f19795a, ')');
    }

    public f(boolean z12) {
        this.f19795a = z12;
    }
}
