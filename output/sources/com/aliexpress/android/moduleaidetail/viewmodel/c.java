package com.aliexpress.android.moduleaidetail.viewmodel;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f22228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f22229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f22230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f22231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f22232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f22233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f22234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f22235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f22236i;

    public c(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z12, @Nullable String str8) {
        this.f22228a = str;
        this.f22229b = str2;
        this.f22230c = str3;
        this.f22231d = str4;
        this.f22232e = str5;
        this.f22233f = str6;
        this.f22234g = str7;
        this.f22235h = z12;
        this.f22236i = str8;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4006042") ? (String) iSurgeon.surgeon$dispatch("-4006042", new Object[]{this}) : this.f22230c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1806206529") ? (String) iSurgeon.surgeon$dispatch("-1806206529", new Object[]{this}) : this.f22236i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "757172420") ? (String) iSurgeon.surgeon$dispatch("757172420", new Object[]{this}) : this.f22232e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268256386") ? (String) iSurgeon.surgeon$dispatch("-268256386", new Object[]{this}) : this.f22233f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578215091") ? (String) iSurgeon.surgeon$dispatch("-1578215091", new Object[]{this}) : this.f22228a;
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
        return kotlin.jvm.internal.i.a(this.f22228a, cVar.f22228a) && kotlin.jvm.internal.i.a(this.f22229b, cVar.f22229b) && kotlin.jvm.internal.i.a(this.f22230c, cVar.f22230c) && kotlin.jvm.internal.i.a(this.f22231d, cVar.f22231d) && kotlin.jvm.internal.i.a(this.f22232e, cVar.f22232e) && kotlin.jvm.internal.i.a(this.f22233f, cVar.f22233f) && kotlin.jvm.internal.i.a(this.f22234g, cVar.f22234g) && this.f22235h == cVar.f22235h && kotlin.jvm.internal.i.a(this.f22236i, cVar.f22236i);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1939412167") ? (String) iSurgeon.surgeon$dispatch("1939412167", new Object[]{this}) : this.f22231d;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-919805192") ? (String) iSurgeon.surgeon$dispatch("-919805192", new Object[]{this}) : this.f22229b;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-304782296") ? (String) iSurgeon.surgeon$dispatch("-304782296", new Object[]{this}) : this.f22234g;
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
        int iHashCode = this.f22228a.hashCode() * 31;
        String str = this.f22229b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f22230c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f22231d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f22232e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f22233f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f22234g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        boolean z12 = this.f22235h;
        int i12 = (iHashCode7 + (z12 ? 1 : z12)) * 31;
        String str7 = this.f22236i;
        return i12 + (str7 != null ? str7.hashCode() : 0);
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306244185") ? ((Boolean) iSurgeon.surgeon$dispatch("306244185", new Object[]{this})).booleanValue() : this.f22235h;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55218427")) {
            return (String) iSurgeon.surgeon$dispatch("-55218427", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CacheLookupParams(productId=");
        sb2.append(this.f22228a);
        sb2.append(", sourceSpm=");
        sb2.append(this.f22229b);
        sb2.append(", channel=");
        sb2.append(this.f22230c);
        sb2.append(", sourcePageFrom=");
        sb2.append(this.f22231d);
        sb2.append(", pdpExtF=");
        sb2.append(this.f22232e);
        sb2.append(", pdpNpi=");
        sb2.append(this.f22233f);
        sb2.append(", sourceType=");
        sb2.append(this.f22234g);
        sb2.append(", isMiniDetail=");
        sb2.append(this.f22235h);
        sb2.append(", launchTid=");
        return z0.b(sb2, this.f22236i, ')');
    }
}
