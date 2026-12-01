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

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final Map<String, String> e;

    public c() {
        throw null;
    }

    public c(String str, Map map) {
        i.f(str, "appId");
        i.f(map, "params");
        this.a = "aeGsearch";
        this.b = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.c = "1.0";
        this.d = str;
        this.e = map;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950222513") ? (String) iSurgeon.surgeon$dispatch("950222513", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695940739") ? (String) iSurgeon.surgeon$dispatch("-695940739", new Object[]{this}) : this.d;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1946750010") ? (Map) iSurgeon.surgeon$dispatch("1946750010", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "815063993") ? (String) iSurgeon.surgeon$dispatch("815063993", new Object[]{this}) : this.c;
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
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && i.a(this.d, cVar.d) && i.a(this.e, cVar.e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830159009") ? ((Integer) iSurgeon.surgeon$dispatch("1830159009", new Object[]{this})).intValue() : this.e.hashCode() + d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290506877")) {
            return (String) iSurgeon.surgeon$dispatch("-290506877", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddCartOverlayRequest(api=");
        sb.append(this.a);
        sb.append(", alias=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", appId=");
        sb.append(this.d);
        sb.append(", params=");
        return m.b(sb, this.e, ')');
    }
}
