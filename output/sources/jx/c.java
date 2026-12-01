package jx;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f57315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f57316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f57317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f57318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f57319e;

    public c() {
        throw null;
    }

    public c(String appId, Map params) {
        i.f(appId, "appId");
        i.f(params, "params");
        this.f57315a = "aeGsearch";
        this.f57316b = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.f57317c = "1.0";
        this.f57318d = appId;
        this.f57319e = params;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950222513") ? (String) iSurgeon.surgeon$dispatch("950222513", new Object[]{this}) : this.f57316b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695940739") ? (String) iSurgeon.surgeon$dispatch("-695940739", new Object[]{this}) : this.f57318d;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1946750010") ? (Map) iSurgeon.surgeon$dispatch("1946750010", new Object[]{this}) : this.f57319e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "815063993") ? (String) iSurgeon.surgeon$dispatch("815063993", new Object[]{this}) : this.f57317c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846347030")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1846347030", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f57315a, cVar.f57315a) && i.a(this.f57316b, cVar.f57316b) && i.a(this.f57317c, cVar.f57317c) && i.a(this.f57318d, cVar.f57318d) && i.a(this.f57319e, cVar.f57319e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830159009") ? ((Integer) iSurgeon.surgeon$dispatch("1830159009", new Object[]{this})).intValue() : this.f57319e.hashCode() + d1.a(d1.a(d1.a(this.f57315a.hashCode() * 31, 31, this.f57316b), 31, this.f57317c), 31, this.f57318d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290506877")) {
            return (String) iSurgeon.surgeon$dispatch("-290506877", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AddCartOverlayRequest(api=");
        sb2.append(this.f57315a);
        sb2.append(", alias=");
        sb2.append(this.f57316b);
        sb2.append(", version=");
        sb2.append(this.f57317c);
        sb2.append(", appId=");
        sb2.append(this.f57318d);
        sb2.append(", params=");
        return m.b(sb2, this.f57319e, ')');
    }
}
