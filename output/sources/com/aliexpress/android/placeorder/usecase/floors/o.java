package com.aliexpress.android.placeorder.usecase.floors;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f24814b;

    public o(@NotNull String schema, @Nullable String str) {
        kotlin.jvm.internal.i.f(schema, "schema");
        this.f24813a = schema;
        this.f24814b = str;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1968175520") ? (String) iSurgeon.surgeon$dispatch("1968175520", new Object[]{this}) : this.f24814b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1570046121") ? (String) iSurgeon.surgeon$dispatch("-1570046121", new Object[]{this}) : this.f24813a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161122965")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-161122965", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.i.a(this.f24813a, oVar.f24813a) && kotlin.jvm.internal.i.a(this.f24814b, oVar.f24814b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-358113502")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-358113502", new Object[]{this})).intValue();
        }
        int iHashCode = this.f24813a.hashCode() * 31;
        String str = this.f24814b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411831586")) {
            return (String) iSurgeon.surgeon$dispatch("411831586", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SemiTotalClickTarget(schema=");
        sb2.append(this.f24813a);
        sb2.append(", data=");
        return z0.b(sb2, this.f24814b, ')');
    }
}
