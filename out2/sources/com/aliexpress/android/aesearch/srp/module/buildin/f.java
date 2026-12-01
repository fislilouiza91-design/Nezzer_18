package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    public f() {
        this(false);
    }

    @NotNull
    public final f a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1627017579") ? (f) iSurgeon.surgeon$dispatch("-1627017579", new Object[]{this, Boolean.valueOf(z)}) : new f(z);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-815630598") ? ((Boolean) iSurgeon.surgeon$dispatch("-815630598", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068482311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2068482311", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof f) && this.a == ((f) obj).a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587164350")) {
            return ((Integer) iSurgeon.surgeon$dispatch("587164350", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "810118406") ? (String) iSurgeon.surgeon$dispatch("810118406", new Object[]{this}) : androidx.recyclerview.widget.c.c(new StringBuilder("BuildInFilterUiState(pendingVehicleRefresh="), this.a, ')');
    }

    public f(boolean z) {
        this.a = z;
    }
}
