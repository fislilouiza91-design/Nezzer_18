package com.aliexpress.android.aesearch.srp.module.brandzone;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @NotNull
    public final String b;

    public d(boolean z, @NotNull String str) {
        this.a = z;
        this.b = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1935823677") ? (String) iSurgeon.surgeon$dispatch("-1935823677", new Object[]{this}) : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-76335216") ? ((Boolean) iSurgeon.surgeon$dispatch("-76335216", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486643127")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-486643127", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && i.a(this.b, dVar.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651300864")) {
            return ((Integer) iSurgeon.surgeon$dispatch("651300864", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        return this.b.hashCode() + ((z ? 1 : z) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089358844")) {
            return (String) iSurgeon.surgeon$dispatch("-1089358844", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BrandZoneBackgroundState(visible=");
        sb.append(this.a);
        sb.append(", backgroundUrl=");
        return z0.b(sb, this.b, ')');
    }
}
