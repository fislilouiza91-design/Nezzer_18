package com.aliexpress.android.aesearch.common.searchbar.repo;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f18810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f18811c;

    public g(int i12, @Nullable String str, @Nullable String str2) {
        this.f18809a = i12;
        this.f18810b = str;
        this.f18811c = str2;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986761617")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-986761617", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f18809a == gVar.f18809a && kotlin.jvm.internal.i.a(this.f18810b, gVar.f18810b) && kotlin.jvm.internal.i.a(this.f18811c, gVar.f18811c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779872294")) {
            return ((Integer) iSurgeon.surgeon$dispatch("779872294", new Object[]{this})).intValue();
        }
        int i12 = this.f18809a * 31;
        String str = this.f18810b;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18811c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586837150")) {
            return (String) iSurgeon.surgeon$dispatch("586837150", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ShadingErrorInfo(code=");
        sb2.append(this.f18809a);
        sb2.append(", message=");
        sb2.append(this.f18810b);
        sb2.append(", exceptionName=");
        return z0.b(sb2, this.f18811c, ')');
    }
}
