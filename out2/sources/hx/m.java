package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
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

    @Nullable
    public final JSONObject j;

    @Nullable
    public final JSONObject k;

    /* JADX WARN: Illegal instructions before constructor call */
    public m() {
        String str = null;
        this(2047, str, str);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525563755") ? (JSONObject) iSurgeon.surgeon$dispatch("-525563755", new Object[]{this}) : this.j;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1730344544") ? (String) iSurgeon.surgeon$dispatch("-1730344544", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1920325710") ? (String) iSurgeon.surgeon$dispatch("-1920325710", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1285686001") ? (String) iSurgeon.surgeon$dispatch("-1285686001", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1216282537") ? (String) iSurgeon.surgeon$dispatch("-1216282537", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082653580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2082653580", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.i.a(this.a, mVar.a) && kotlin.jvm.internal.i.a(this.b, mVar.b) && kotlin.jvm.internal.i.a(this.c, mVar.c) && kotlin.jvm.internal.i.a(this.d, mVar.d) && kotlin.jvm.internal.i.a(this.e, mVar.e) && kotlin.jvm.internal.i.a(this.f, mVar.f) && kotlin.jvm.internal.i.a(this.g, mVar.g) && kotlin.jvm.internal.i.a(this.h, mVar.h) && kotlin.jvm.internal.i.a(this.i, mVar.i) && kotlin.jvm.internal.i.a(this.j, mVar.j) && kotlin.jvm.internal.i.a(this.k, mVar.k);
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2100608882") ? (JSONObject) iSurgeon.surgeon$dispatch("2100608882", new Object[]{this}) : this.k;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143165251")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1143165251", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        JSONObject jSONObject = this.j;
        int iHashCode = (iA + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.k;
        return iHashCode + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249427745")) {
            return (String) iSurgeon.surgeon$dispatch("1249427745", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryTabItem(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subTitle=");
        sb.append(this.c);
        sb.append(", cornerIconUrl=");
        sb.append(this.d);
        sb.append(", titleType=");
        sb.append(this.e);
        sb.append(", titleColor=");
        sb.append(this.f);
        sb.append(", bgdColor=");
        sb.append(this.g);
        sb.append(", url=");
        sb.append(this.h);
        sb.append(", feedsSwitch668=");
        sb.append(this.i);
        sb.append(", appUrlParams=");
        sb.append(this.j);
        sb.append(", utLogMap=");
        return android.taobao.windvane.webview.c.b(sb, this.k, ')');
    }

    public /* synthetic */ m(int i, String str, JSONObject jSONObject) {
        this((i & 1) != 0 ? InitSecurityBridge.BLANK_STRING : str, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, (i & 512) != 0 ? null : jSONObject, null);
    }

    public m(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        kotlin.jvm.internal.i.f(str, "id");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = jSONObject;
        this.k = jSONObject2;
    }
}
