package oy;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a;

    @NotNull
    public final Map<String, String> b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    public h() {
        this(0);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2023374627") ? (String) iSurgeon.surgeon$dispatch("2023374627", new Object[]{this}) : this.f;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1332579036") ? (Map) iSurgeon.surgeon$dispatch("-1332579036", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1171214797") ? (String) iSurgeon.surgeon$dispatch("-1171214797", new Object[]{this}) : this.e;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-790545284") ? (Map) iSurgeon.surgeon$dispatch("-790545284", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922112174") ? (String) iSurgeon.surgeon$dispatch("-1922112174", new Object[]{this}) : this.c;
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
        return kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b) && kotlin.jvm.internal.i.a(this.c, hVar.c) && kotlin.jvm.internal.i.a(this.d, hVar.d) && kotlin.jvm.internal.i.a(this.e, hVar.e) && kotlin.jvm.internal.i.a(this.f, hVar.f);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1527199103") ? (String) iSurgeon.surgeon$dispatch("1527199103", new Object[]{this}) : this.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323695261") ? ((Integer) iSurgeon.surgeon$dispatch("-1323695261", new Object[]{this})).intValue() : this.f.hashCode() + d1.a(d1.a(d1.a(com.alibaba.aliexpresshd.home.ui.j.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447521535")) {
            return (String) iSurgeon.surgeon$dispatch("-1447521535", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendRequestContext(tppParams=");
        sb.append(this.a);
        sb.append(", extraConfig=");
        sb.append(this.b);
        sb.append(", ttid=");
        sb.append(this.c);
        sb.append(", utdId=");
        sb.append(this.d);
        sb.append(", osVersion=");
        sb.append(this.e);
        sb.append(", appClientVersion=");
        return z0.b(sb, this.f, ')');
    }

    public h(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Map map, @NotNull Map map2) {
        kotlin.jvm.internal.i.f(map, "tppParams");
        kotlin.jvm.internal.i.f(map2, "extraConfig");
        this.a = map;
        this.b = map2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public /* synthetic */ h(int i) {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, i0.e(), i0.e());
    }
}
