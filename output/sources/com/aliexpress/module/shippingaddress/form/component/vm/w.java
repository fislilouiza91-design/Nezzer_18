package com.aliexpress.module.shippingaddress.form.component.vm;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36078a;

    public w(boolean z12) {
        this.f36078a = z12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2127825510") ? ((Boolean) iSurgeon.surgeon$dispatch("2127825510", new Object[]{this})).booleanValue() : this.f36078a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945350382")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("945350382", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof w) && this.f36078a == ((w) obj).f36078a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-465799515")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-465799515", new Object[]{this})).intValue();
        }
        boolean z12 = this.f36078a;
        if (z12) {
            return 1;
        }
        return z12 ? 1 : 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "352766975") ? (String) iSurgeon.surgeon$dispatch("352766975", new Object[]{this}) : z0.c(new StringBuilder("Style(bold="), ")", this.f36078a);
    }
}
