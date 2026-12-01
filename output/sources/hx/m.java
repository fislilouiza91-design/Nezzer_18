package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f55430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f55431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f55432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f55433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f55434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f55435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f55436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f55437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final JSONObject f55438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final JSONObject f55439k;

    /* JADX WARN: Multi-variable type inference failed */
    public m() {
        this(2047, null, 0 == true ? 1 : 0);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525563755") ? (JSONObject) iSurgeon.surgeon$dispatch("-525563755", new Object[]{this}) : this.f55438j;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1730344544") ? (String) iSurgeon.surgeon$dispatch("-1730344544", new Object[]{this}) : this.f55432d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1920325710") ? (String) iSurgeon.surgeon$dispatch("-1920325710", new Object[]{this}) : this.f55429a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1285686001") ? (String) iSurgeon.surgeon$dispatch("-1285686001", new Object[]{this}) : this.f55431c;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1216282537") ? (String) iSurgeon.surgeon$dispatch("-1216282537", new Object[]{this}) : this.f55430b;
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
        return kotlin.jvm.internal.i.a(this.f55429a, mVar.f55429a) && kotlin.jvm.internal.i.a(this.f55430b, mVar.f55430b) && kotlin.jvm.internal.i.a(this.f55431c, mVar.f55431c) && kotlin.jvm.internal.i.a(this.f55432d, mVar.f55432d) && kotlin.jvm.internal.i.a(this.f55433e, mVar.f55433e) && kotlin.jvm.internal.i.a(this.f55434f, mVar.f55434f) && kotlin.jvm.internal.i.a(this.f55435g, mVar.f55435g) && kotlin.jvm.internal.i.a(this.f55436h, mVar.f55436h) && kotlin.jvm.internal.i.a(this.f55437i, mVar.f55437i) && kotlin.jvm.internal.i.a(this.f55438j, mVar.f55438j) && kotlin.jvm.internal.i.a(this.f55439k, mVar.f55439k);
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2100608882") ? (JSONObject) iSurgeon.surgeon$dispatch("2100608882", new Object[]{this}) : this.f55439k;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143165251")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1143165251", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(this.f55429a.hashCode() * 31, 31, this.f55430b), 31, this.f55431c), 31, this.f55432d), 31, this.f55433e), 31, this.f55434f), 31, this.f55435g), 31, this.f55436h), 31, this.f55437i);
        JSONObject jSONObject = this.f55438j;
        int iHashCode = (iA + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.f55439k;
        return iHashCode + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249427745")) {
            return (String) iSurgeon.surgeon$dispatch("1249427745", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryTabItem(id=");
        sb2.append(this.f55429a);
        sb2.append(", title=");
        sb2.append(this.f55430b);
        sb2.append(", subTitle=");
        sb2.append(this.f55431c);
        sb2.append(", cornerIconUrl=");
        sb2.append(this.f55432d);
        sb2.append(", titleType=");
        sb2.append(this.f55433e);
        sb2.append(", titleColor=");
        sb2.append(this.f55434f);
        sb2.append(", bgdColor=");
        sb2.append(this.f55435g);
        sb2.append(", url=");
        sb2.append(this.f55436h);
        sb2.append(", feedsSwitch668=");
        sb2.append(this.f55437i);
        sb2.append(", appUrlParams=");
        sb2.append(this.f55438j);
        sb2.append(", utLogMap=");
        return android.taobao.windvane.webview.c.b(sb2, this.f55439k, ')');
    }

    public /* synthetic */ m(int i12, String str, JSONObject jSONObject) {
        this((i12 & 1) != 0 ? "" : str, "", "", "", "", "", "", "", "", (i12 & 512) != 0 ? null : jSONObject, null);
    }

    public m(@NotNull String id, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        kotlin.jvm.internal.i.f(id, "id");
        this.f55429a = id;
        this.f55430b = str;
        this.f55431c = str2;
        this.f55432d = str3;
        this.f55433e = str4;
        this.f55434f = str5;
        this.f55435g = str6;
        this.f55436h = str7;
        this.f55437i = str8;
        this.f55438j = jSONObject;
        this.f55439k = jSONObject2;
    }
}
