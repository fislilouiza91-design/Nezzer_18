package com.alibaba.global.payment.ui.viewmodel;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f11737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f11738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f11739c;

    public c(@Nullable String str, @NotNull String str2, @NotNull String str3) {
        this.f11737a = str;
        this.f11738b = str2;
        this.f11739c = str3;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "384481040") ? (String) iSurgeon.surgeon$dispatch("384481040", new Object[]{this}) : this.f11737a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1460671073") ? (String) iSurgeon.surgeon$dispatch("1460671073", new Object[]{this}) : this.f11738b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642255696") ? (String) iSurgeon.surgeon$dispatch("642255696", new Object[]{this}) : this.f11739c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589925521")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("589925521", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.i.a(this.f11737a, cVar.f11737a) && kotlin.jvm.internal.i.a(this.f11738b, cVar.f11738b) && kotlin.jvm.internal.i.a(this.f11739c, cVar.f11739c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428503992")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1428503992", new Object[]{this})).intValue();
        }
        String str = this.f11737a;
        return this.f11739c.hashCode() + d1.a((str != null ? str.hashCode() : 0) * 31, 31, this.f11738b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075469124")) {
            return (String) iSurgeon.surgeon$dispatch("-2075469124", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FastPaymentTipItem(iconUrl=");
        sb2.append(this.f11737a);
        sb2.append(", message=");
        sb2.append(this.f11738b);
        sb2.append(", textColor=");
        return z0.b(sb2, this.f11739c, ')');
    }
}
