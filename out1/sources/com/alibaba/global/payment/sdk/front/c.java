package com.alibaba.global.payment.sdk.front;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f11123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f11124b;

    public c() {
        this(null, null);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-571118666") ? (String) iSurgeon.surgeon$dispatch("-571118666", new Object[]{this}) : this.f11124b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "831001934") ? (String) iSurgeon.surgeon$dispatch("831001934", new Object[]{this}) : this.f11123a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970984835")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1970984835", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f11123a, cVar.f11123a) && i.a(this.f11124b, cVar.f11124b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2015119820")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2015119820", new Object[]{this})).intValue();
        }
        String str = this.f11123a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f11124b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140688464")) {
            return (String) iSurgeon.surgeon$dispatch("140688464", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SubmitParam(params=");
        sb2.append(this.f11123a);
        sb2.append(", methodCode=");
        return z0.b(sb2, this.f11124b, ')');
    }

    public c(@Nullable String str, @Nullable String str2) {
        this.f11123a = str;
        this.f11124b = str2;
    }
}
