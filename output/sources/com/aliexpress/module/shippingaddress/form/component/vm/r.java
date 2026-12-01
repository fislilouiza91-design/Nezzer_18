package com.aliexpress.module.shippingaddress.form.component.vm;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36063a;

    public r(boolean z12) {
        this.f36063a = z12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508132198") ? ((Boolean) iSurgeon.surgeon$dispatch("1508132198", new Object[]{this})).booleanValue() : this.f36063a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2120616942")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2120616942", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof r) && this.f36063a == ((r) obj).f36063a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798544293")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1798544293", new Object[]{this})).intValue();
        }
        boolean z12 = this.f36063a;
        if (z12) {
            return 1;
        }
        return z12 ? 1 : 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868675329") ? (String) iSurgeon.surgeon$dispatch("-1868675329", new Object[]{this}) : z0.c(new StringBuilder("Style(bold="), ")", this.f36063a);
    }
}
