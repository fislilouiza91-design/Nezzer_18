package com.aliexpress.android.moduleaidetail.viewmodel;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;
    public final boolean h;

    @Nullable
    public final String i;

    public c(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z, @Nullable String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = z;
        this.i = str8;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4006042") ? (String) iSurgeon.surgeon$dispatch("-4006042", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1806206529") ? (String) iSurgeon.surgeon$dispatch("-1806206529", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "757172420") ? (String) iSurgeon.surgeon$dispatch("757172420", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268256386") ? (String) iSurgeon.surgeon$dispatch("-268256386", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578215091") ? (String) iSurgeon.surgeon$dispatch("-1578215091", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838757080")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1838757080", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c) && kotlin.jvm.internal.i.a(this.d, cVar.d) && kotlin.jvm.internal.i.a(this.e, cVar.e) && kotlin.jvm.internal.i.a(this.f, cVar.f) && kotlin.jvm.internal.i.a(this.g, cVar.g) && this.h == cVar.h && kotlin.jvm.internal.i.a(this.i, cVar.i);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1939412167") ? (String) iSurgeon.surgeon$dispatch("1939412167", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-919805192") ? (String) iSurgeon.surgeon$dispatch("-919805192", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-304782296") ? (String) iSurgeon.surgeon$dispatch("-304782296", new Object[]{this}) : this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107423521")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1107423521", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        boolean z = this.h;
        int i = (iHashCode7 + (z ? 1 : z)) * 31;
        String str7 = this.i;
        return i + (str7 != null ? str7.hashCode() : 0);
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306244185") ? ((Boolean) iSurgeon.surgeon$dispatch("306244185", new Object[]{this})).booleanValue() : this.h;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55218427")) {
            return (String) iSurgeon.surgeon$dispatch("-55218427", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CacheLookupParams(productId=");
        sb.append(this.a);
        sb.append(", sourceSpm=");
        sb.append(this.b);
        sb.append(", channel=");
        sb.append(this.c);
        sb.append(", sourcePageFrom=");
        sb.append(this.d);
        sb.append(", pdpExtF=");
        sb.append(this.e);
        sb.append(", pdpNpi=");
        sb.append(this.f);
        sb.append(", sourceType=");
        sb.append(this.g);
        sb.append(", isMiniDetail=");
        sb.append(this.h);
        sb.append(", launchTid=");
        return z0.b(sb, this.i, ')');
    }
}
