package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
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
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @NotNull
    public final String i;

    @NotNull
    public final String j;

    @Nullable
    public final JSONObject k;

    @NotNull
    public final String l;

    @Nullable
    public final JSONObject m;

    public g() {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null, InitSecurityBridge.BLANK_STRING, null);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2091428569") ? (String) iSurgeon.surgeon$dispatch("-2091428569", new Object[]{this}) : this.i;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1439152908") ? (String) iSurgeon.surgeon$dispatch("-1439152908", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "556262025") ? (String) iSurgeon.surgeon$dispatch("556262025", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1046032469") ? (String) iSurgeon.surgeon$dispatch("-1046032469", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1356464046") ? (String) iSurgeon.surgeon$dispatch("1356464046", new Object[]{this}) : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287030200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("287030200", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.i.a(this.a, gVar.a) && kotlin.jvm.internal.i.a(this.b, gVar.b) && kotlin.jvm.internal.i.a(this.c, gVar.c) && kotlin.jvm.internal.i.a(this.d, gVar.d) && kotlin.jvm.internal.i.a(this.e, gVar.e) && kotlin.jvm.internal.i.a(this.f, gVar.f) && kotlin.jvm.internal.i.a(this.g, gVar.g) && kotlin.jvm.internal.i.a(this.h, gVar.h) && kotlin.jvm.internal.i.a(this.i, gVar.i) && kotlin.jvm.internal.i.a(this.j, gVar.j) && kotlin.jvm.internal.i.a(this.k, gVar.k) && kotlin.jvm.internal.i.a(this.l, gVar.l) && kotlin.jvm.internal.i.a(this.m, gVar.m);
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1150969176") ? (JSONObject) iSurgeon.surgeon$dispatch("-1150969176", new Object[]{this}) : this.k;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1775977282") ? (String) iSurgeon.surgeon$dispatch("1775977282", new Object[]{this}) : this.g;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817488017")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-817488017", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        JSONObject jSONObject = this.k;
        int iA2 = d1.a((iA + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31, 31, this.l);
        JSONObject jSONObject2 = this.m;
        return iA2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1419677813")) {
            return (String) iSurgeon.surgeon$dispatch("1419677813", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryLv3Item(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", iconUrl=");
        sb.append(this.c);
        sb.append(", selectedIconUrl=");
        sb.append(this.d);
        sb.append(", cornerIconUrl=");
        sb.append(this.e);
        sb.append(", titleType=");
        sb.append(this.f);
        sb.append(", url=");
        sb.append(this.g);
        sb.append(", titleColor=");
        sb.append(this.h);
        sb.append(", bgdColor=");
        sb.append(this.i);
        sb.append(", subTitle=");
        sb.append(this.j);
        sb.append(", trace=");
        sb.append(this.k);
        sb.append(", feedsSwitch668=");
        sb.append(this.l);
        sb.append(", appUrlParams=");
        return android.taobao.windvane.webview.c.b(sb, this.m, ')');
    }

    public g(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @Nullable JSONObject jSONObject, @NotNull String str11, @Nullable JSONObject jSONObject2) {
        kotlin.jvm.internal.i.f(str5, "cornerIconUrl");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = jSONObject;
        this.l = str11;
        this.m = jSONObject2;
    }
}
