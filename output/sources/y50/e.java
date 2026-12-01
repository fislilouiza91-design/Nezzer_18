package y50;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f73830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f73831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f73832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f73833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f73834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f73835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f73836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f73837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f73838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f73839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f73840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f73841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f73842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f73843n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f73844o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f73845p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final String f73846q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f73847r;

    public e(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @Nullable String str11, @NotNull String pdpNPI, @NotNull String pdpExtF, @NotNull String socialShareParamJson, @NotNull String placeOrderParam, @NotNull Map<String, String> ext, @NotNull String str12, @NotNull Map<String, String> map) {
        kotlin.jvm.internal.i.f(pdpNPI, "pdpNPI");
        kotlin.jvm.internal.i.f(pdpExtF, "pdpExtF");
        kotlin.jvm.internal.i.f(socialShareParamJson, "socialShareParamJson");
        kotlin.jvm.internal.i.f(placeOrderParam, "placeOrderParam");
        kotlin.jvm.internal.i.f(ext, "ext");
        this.f73830a = str;
        this.f73831b = str2;
        this.f73832c = str3;
        this.f73833d = str4;
        this.f73834e = str5;
        this.f73835f = str6;
        this.f73836g = str7;
        this.f73837h = str8;
        this.f73838i = str9;
        this.f73839j = str10;
        this.f73840k = str11;
        this.f73841l = pdpNPI;
        this.f73842m = pdpExtF;
        this.f73843n = socialShareParamJson;
        this.f73844o = placeOrderParam;
        this.f73845p = ext;
        this.f73846q = str12;
        this.f73847r = map;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "72338448") ? (String) iSurgeon.surgeon$dispatch("72338448", new Object[]{this}) : this.f73833d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "454005259") ? (String) iSurgeon.surgeon$dispatch("454005259", new Object[]{this}) : this.f73835f;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1767116185") ? (Map) iSurgeon.surgeon$dispatch("-1767116185", new Object[]{this}) : this.f73845p;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1558401437") ? (String) iSurgeon.surgeon$dispatch("1558401437", new Object[]{this}) : this.f73836g;
    }

    @NotNull
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-122004891") ? (Map) iSurgeon.surgeon$dispatch("-122004891", new Object[]{this}) : this.f73847r;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075785406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1075785406", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.i.a(this.f73830a, eVar.f73830a) && kotlin.jvm.internal.i.a(this.f73831b, eVar.f73831b) && kotlin.jvm.internal.i.a(this.f73832c, eVar.f73832c) && kotlin.jvm.internal.i.a(this.f73833d, eVar.f73833d) && kotlin.jvm.internal.i.a(this.f73834e, eVar.f73834e) && kotlin.jvm.internal.i.a(this.f73835f, eVar.f73835f) && kotlin.jvm.internal.i.a(this.f73836g, eVar.f73836g) && kotlin.jvm.internal.i.a(this.f73837h, eVar.f73837h) && kotlin.jvm.internal.i.a(this.f73838i, eVar.f73838i) && kotlin.jvm.internal.i.a(this.f73839j, eVar.f73839j) && kotlin.jvm.internal.i.a(this.f73840k, eVar.f73840k) && kotlin.jvm.internal.i.a(this.f73841l, eVar.f73841l) && kotlin.jvm.internal.i.a(this.f73842m, eVar.f73842m) && kotlin.jvm.internal.i.a(this.f73843n, eVar.f73843n) && kotlin.jvm.internal.i.a(this.f73844o, eVar.f73844o) && kotlin.jvm.internal.i.a(this.f73845p, eVar.f73845p) && kotlin.jvm.internal.i.a(this.f73846q, eVar.f73846q) && kotlin.jvm.internal.i.a(this.f73847r, eVar.f73847r);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833516910") ? (String) iSurgeon.surgeon$dispatch("833516910", new Object[]{this}) : this.f73842m;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386574444") ? (String) iSurgeon.surgeon$dispatch("-1386574444", new Object[]{this}) : this.f73841l;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1621788627") ? (String) iSurgeon.surgeon$dispatch("1621788627", new Object[]{this}) : this.f73844o;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659792267")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-659792267", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(d1.a(this.f73830a.hashCode() * 31, 31, this.f73831b), 31, this.f73832c), 31, this.f73833d), 31, this.f73834e), 31, this.f73835f), 31, this.f73836g), 31, this.f73837h), 31, this.f73838i), 31, this.f73839j);
        String str = this.f73840k;
        return this.f73847r.hashCode() + d1.a(com.alibaba.aliexpresshd.home.ui.j.b(d1.a(d1.a(d1.a(d1.a((iA + (str != null ? str.hashCode() : 0)) * 31, 31, this.f73841l), 31, this.f73842m), 31, this.f73843n), 31, this.f73844o), 31, this.f73845p), 31, this.f73846q);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1725401590") ? (String) iSurgeon.surgeon$dispatch("1725401590", new Object[]{this}) : this.f73838i;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979227528") ? (String) iSurgeon.surgeon$dispatch("-1979227528", new Object[]{this}) : this.f73839j;
    }

    @NotNull
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1661429058") ? (String) iSurgeon.surgeon$dispatch("1661429058", new Object[]{this}) : this.f73837h;
    }

    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1225604233") ? (String) iSurgeon.surgeon$dispatch("-1225604233", new Object[]{this}) : this.f73830a;
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1549243477") ? (String) iSurgeon.surgeon$dispatch("-1549243477", new Object[]{this}) : this.f73834e;
    }

    @NotNull
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-80384530") ? (String) iSurgeon.surgeon$dispatch("-80384530", new Object[]{this}) : this.f73846q;
    }

    @NotNull
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-590805108") ? (String) iSurgeon.surgeon$dispatch("-590805108", new Object[]{this}) : this.f73843n;
    }

    @NotNull
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413327716") ? (String) iSurgeon.surgeon$dispatch("413327716", new Object[]{this}) : this.f73831b;
    }

    @NotNull
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2036219710") ? (String) iSurgeon.surgeon$dispatch("2036219710", new Object[]{this}) : this.f73832c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101285423")) {
            return (String) iSurgeon.surgeon$dispatch("101285423", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DetailParams(productId=");
        sb2.append(this.f73830a);
        sb2.append(", source=");
        sb2.append(this.f73831b);
        sb2.append(", sourceType=");
        sb2.append(this.f73832c);
        sb2.append(", channel=");
        sb2.append(this.f73833d);
        sb2.append(", promotionId=");
        sb2.append(this.f73834e);
        sb2.append(", compareFields=");
        sb2.append(this.f73835f);
        sb2.append(", extRequestParams=");
        sb2.append(this.f73836g);
        sb2.append(", preselectSkuId=");
        sb2.append(this.f73837h);
        sb2.append(", preselectLogisticsCompany=");
        sb2.append(this.f73838i);
        sb2.append(", preselectLogisticsGroup=");
        sb2.append(this.f73839j);
        sb2.append(", sourcePageFrom=");
        sb2.append(this.f73840k);
        sb2.append(", pdpNPI=");
        sb2.append(this.f73841l);
        sb2.append(", pdpExtF=");
        sb2.append(this.f73842m);
        sb2.append(", socialShareParamJson=");
        sb2.append(this.f73843n);
        sb2.append(", placeOrderParam=");
        sb2.append(this.f73844o);
        sb2.append(", ext=");
        sb2.append(this.f73845p);
        sb2.append(", queryParam=");
        sb2.append(this.f73846q);
        sb2.append(", levelOneExtF=");
        return m.b(sb2, this.f73847r, ')');
    }
}
