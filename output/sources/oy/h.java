package oy;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f65272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f65273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f65274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f65275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f65276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f65277f;

    public h() {
        this(0);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2023374627") ? (String) iSurgeon.surgeon$dispatch("2023374627", new Object[]{this}) : this.f65277f;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1332579036") ? (Map) iSurgeon.surgeon$dispatch("-1332579036", new Object[]{this}) : this.f65273b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1171214797") ? (String) iSurgeon.surgeon$dispatch("-1171214797", new Object[]{this}) : this.f65276e;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-790545284") ? (Map) iSurgeon.surgeon$dispatch("-790545284", new Object[]{this}) : this.f65272a;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922112174") ? (String) iSurgeon.surgeon$dispatch("-1922112174", new Object[]{this}) : this.f65274c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857107884")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1857107884", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.f65272a, hVar.f65272a) && kotlin.jvm.internal.i.a(this.f65273b, hVar.f65273b) && kotlin.jvm.internal.i.a(this.f65274c, hVar.f65274c) && kotlin.jvm.internal.i.a(this.f65275d, hVar.f65275d) && kotlin.jvm.internal.i.a(this.f65276e, hVar.f65276e) && kotlin.jvm.internal.i.a(this.f65277f, hVar.f65277f);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1527199103") ? (String) iSurgeon.surgeon$dispatch("1527199103", new Object[]{this}) : this.f65275d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323695261") ? ((Integer) iSurgeon.surgeon$dispatch("-1323695261", new Object[]{this})).intValue() : this.f65277f.hashCode() + d1.a(d1.a(d1.a(com.alibaba.aliexpresshd.home.ui.j.b(this.f65272a.hashCode() * 31, 31, this.f65273b), 31, this.f65274c), 31, this.f65275d), 31, this.f65276e);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447521535")) {
            return (String) iSurgeon.surgeon$dispatch("-1447521535", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CommonRecommendRequestContext(tppParams=");
        sb2.append(this.f65272a);
        sb2.append(", extraConfig=");
        sb2.append(this.f65273b);
        sb2.append(", ttid=");
        sb2.append(this.f65274c);
        sb2.append(", utdId=");
        sb2.append(this.f65275d);
        sb2.append(", osVersion=");
        sb2.append(this.f65276e);
        sb2.append(", appClientVersion=");
        return z0.b(sb2, this.f65277f, ')');
    }

    public h(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Map tppParams, @NotNull Map extraConfig) {
        kotlin.jvm.internal.i.f(tppParams, "tppParams");
        kotlin.jvm.internal.i.f(extraConfig, "extraConfig");
        this.f65272a = tppParams;
        this.f65273b = extraConfig;
        this.f65274c = str;
        this.f65275d = str2;
        this.f65276e = str3;
        this.f65277f = str4;
    }

    public /* synthetic */ h(int i12) {
        this("", "", "", "", i0.e(), i0.e());
    }
}
