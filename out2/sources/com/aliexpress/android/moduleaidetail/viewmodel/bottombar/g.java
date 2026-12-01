package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Integer A;

    @Nullable
    public final String B;

    @Nullable
    public final String C;

    @Nullable
    public final String D;

    @Nullable
    public final String a;
    public final boolean b;

    @Nullable
    public final String c;
    public final long d;
    public final int e;

    @Nullable
    public final String f;

    @NotNull
    public final q50.a g;

    @NotNull
    public final String h;
    public final boolean i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final JSONObject n;

    @Nullable
    public final JSONObject o;

    @Nullable
    public final JSONObject p;

    @NotNull
    public final HashMap<String, String> q;

    @NotNull
    public final HashMap<String, String> r;

    @Nullable
    public final Object s;

    @Nullable
    public final JSONObject t;

    @Nullable
    public final JSONObject u;

    @Nullable
    public final String v;

    @Nullable
    public final String w;

    @Nullable
    public final String x;
    public final int y;
    public final boolean z;

    public g(@Nullable String str, boolean z, @Nullable String str2, long j, int i, @Nullable String str3, @NotNull q50.a aVar, @NotNull String str4, boolean z2, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @NotNull HashMap map, @NotNull HashMap map2, @Nullable Object obj, @Nullable JSONObject jSONObject4, @Nullable JSONObject jSONObject5, @Nullable String str9, @Nullable String str10, @Nullable String str11, int i2, boolean z3, @Nullable Integer num, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        i.f(str4, "fragmentHashCode");
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = j;
        this.e = i;
        this.f = str3;
        this.g = aVar;
        this.h = str4;
        this.i = z2;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = jSONObject;
        this.o = jSONObject2;
        this.p = jSONObject3;
        this.q = map;
        this.r = map2;
        this.s = obj;
        this.t = jSONObject4;
        this.u = jSONObject5;
        this.v = str9;
        this.w = str10;
        this.x = str11;
        this.y = i2;
        this.z = z3;
        this.A = num;
        this.B = str12;
        this.C = str13;
        this.D = str14;
    }

    public final int A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-707470965") ? ((Integer) iSurgeon.surgeon$dispatch("-707470965", new Object[]{this})).intValue() : this.y;
    }

    @Nullable
    public final String B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1482237726") ? (String) iSurgeon.surgeon$dispatch("-1482237726", new Object[]{this}) : this.k;
    }

    @Nullable
    public final String C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1926073774") ? (String) iSurgeon.surgeon$dispatch("1926073774", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2042126242") ? (String) iSurgeon.surgeon$dispatch("-2042126242", new Object[]{this}) : this.C;
    }

    public final boolean E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1589941977") ? ((Boolean) iSurgeon.surgeon$dispatch("1589941977", new Object[]{this})).booleanValue() : this.b;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673610798") ? (JSONObject) iSurgeon.surgeon$dispatch("673610798", new Object[]{this}) : this.t;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "693460848") ? (String) iSurgeon.surgeon$dispatch("693460848", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2085847520") ? (String) iSurgeon.surgeon$dispatch("-2085847520", new Object[]{this}) : this.j;
    }

    @Nullable
    public final Object d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950051336") ? iSurgeon.surgeon$dispatch("950051336", new Object[]{this}) : this.s;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1331432585") ? ((Boolean) iSurgeon.surgeon$dispatch("-1331432585", new Object[]{this})).booleanValue() : this.i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911043332")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1911043332", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (this.a.equals(gVar.a) && this.b == gVar.b && i.a(this.c, gVar.c) && this.d == gVar.d && this.e == gVar.e && i.a(this.f, gVar.f) && this.g.equals(gVar.g) && i.a(this.h, gVar.h) && this.i == gVar.i && i.a(this.j, gVar.j) && i.a(this.k, gVar.k) && i.a(this.l, gVar.l) && i.a(this.m, gVar.m) && i.a(this.n, gVar.n) && i.a(this.o, gVar.o) && i.a(this.p, gVar.p) && this.q.equals(gVar.q) && this.r.equals(gVar.r) && i.a(this.s, gVar.s) && i.a(this.t, gVar.t) && i.a(this.u, gVar.u) && i.a(this.v, gVar.v) && i.a(this.w, gVar.w) && i.a(this.x, gVar.x) && this.y == gVar.y && this.z == gVar.z && i.a(this.A, gVar.A) && i.a(this.B, gVar.B) && i.a(this.C, gVar.C) && i.a(this.D, gVar.D)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426148123") ? (JSONObject) iSurgeon.surgeon$dispatch("426148123", new Object[]{this}) : this.u;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1588357135") ? (String) iSurgeon.surgeon$dispatch("-1588357135", new Object[]{this}) : this.v;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2122001306") ? (String) iSurgeon.surgeon$dispatch("2122001306", new Object[]{this}) : this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v17, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    public final int hashCode() {
        ?? r4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189523643")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1189523643", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        if (z) {
            r4 = z;
            r4 = 1;
        }
        r4 = z;
        int i = (iHashCode + r4) * 31;
        String str = this.c;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        long j = this.d;
        int i2 = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.e) * 31;
        String str2 = this.f;
        int iA = d1.a((this.g.hashCode() + ((i2 + (str2 == null ? 0 : str2.hashCode())) * 961)) * 31, 31, this.h);
        boolean z2 = this.i;
        ?? r5 = z2;
        if (z2) {
            r5 = 1;
        }
        int i3 = (iA + r5) * 31;
        String str3 = this.j;
        int iHashCode3 = (i3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        JSONObject jSONObject = this.n;
        int iHashCode7 = (iHashCode6 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.o;
        int iHashCode8 = (iHashCode7 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.p;
        int iHashCode9 = (this.r.hashCode() + ((this.q.hashCode() + ((iHashCode8 + (jSONObject3 == null ? 0 : jSONObject3.hashCode())) * 31)) * 31)) * 31;
        Object obj = this.s;
        int iHashCode10 = (iHashCode9 + (obj == null ? 0 : obj.hashCode())) * 31;
        JSONObject jSONObject4 = this.t;
        int iHashCode11 = (iHashCode10 + (jSONObject4 == null ? 0 : jSONObject4.hashCode())) * 31;
        JSONObject jSONObject5 = this.u;
        int iHashCode12 = (iHashCode11 + (jSONObject5 == null ? 0 : jSONObject5.hashCode())) * 31;
        String str7 = this.v;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.w;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.x;
        int iHashCode15 = (((iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.y) * 31;
        boolean z3 = this.z;
        int i4 = (iHashCode15 + (z3 ? 1 : z3)) * 31;
        Integer num = this.A;
        int iHashCode16 = (i4 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.B;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.C;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.D;
        return iHashCode18 + (str12 != null ? str12.hashCode() : 0);
    }

    @Nullable
    public final JSONObject i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-154724540") ? (JSONObject) iSurgeon.surgeon$dispatch("-154724540", new Object[]{this}) : this.p;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194781443") ? (String) iSurgeon.surgeon$dispatch("194781443", new Object[]{this}) : this.D;
    }

    @Nullable
    public final Integer k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "665577853") ? (Integer) iSurgeon.surgeon$dispatch("665577853", new Object[]{this}) : this.A;
    }

    @Nullable
    public final JSONObject l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148460421") ? (JSONObject) iSurgeon.surgeon$dispatch("1148460421", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1152141229") ? (String) iSurgeon.surgeon$dispatch("1152141229", new Object[]{this}) : this.B;
    }

    @NotNull
    public final q50.a n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-472734628") ? (q50.a) iSurgeon.surgeon$dispatch("-472734628", new Object[]{this}) : this.g;
    }

    @Nullable
    public final JSONObject o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-740361919") ? (JSONObject) iSurgeon.surgeon$dispatch("-740361919", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-279922447") ? (String) iSurgeon.surgeon$dispatch("-279922447", new Object[]{this}) : this.a;
    }

    public final int q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1928738887") ? ((Integer) iSurgeon.surgeon$dispatch("-1928738887", new Object[]{this})).intValue() : this.e;
    }

    @NotNull
    public final HashMap<String, String> r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399340453") ? (HashMap) iSurgeon.surgeon$dispatch("-1399340453", new Object[]{this}) : this.q;
    }

    @NotNull
    public final HashMap<String, String> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1379355490") ? (HashMap) iSurgeon.surgeon$dispatch("1379355490", new Object[]{this}) : this.r;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1804121605") ? ((Boolean) iSurgeon.surgeon$dispatch("1804121605", new Object[]{this})).booleanValue() : this.z;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224477353")) {
            return (String) iSurgeon.surgeon$dispatch("224477353", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BuyNowParams(productId=");
        sb.append(this.a);
        sb.append(", isVirtualProduct=");
        sb.append(this.b);
        sb.append(", skuAttr=");
        sb.append(this.c);
        sb.append(", skuId=");
        sb.append(this.d);
        sb.append(", quantity=");
        sb.append(this.e);
        sb.append(", shippingCarrierId=");
        sb.append(this.f);
        sb.append(", shippingCarrierGroupType=null, pageArgs=");
        sb.append(this.g);
        sb.append(", fragmentHashCode=");
        sb.append(this.h);
        sb.append(", enablePreload=");
        sb.append(this.i);
        sb.append(", currency=");
        sb.append(this.j);
        sb.append(", spmPre=");
        sb.append(this.k);
        sb.append(", spmUrl=");
        sb.append(this.l);
        sb.append(", carAdditionalInfo=");
        sb.append(this.m);
        sb.append(", pdpBuyParams=");
        sb.append(this.n);
        sb.append(", oneClickPayInfo=");
        sb.append(this.o);
        sb.append(", globalData=");
        sb.append(this.p);
        sb.append(", renderPriceInfo=");
        sb.append(this.q);
        sb.append(", renderShippingInfo=");
        sb.append(this.r);
        sb.append(", dxSelectedShippingData=");
        sb.append(this.s);
        sb.append(", assignCouponInfo=");
        sb.append(this.t);
        sb.append(", followStoreInfo=");
        sb.append(this.u);
        sb.append(", followSuccessTips=");
        sb.append(this.v);
        sb.append(", shareGroup=");
        sb.append(this.w);
        sb.append(", shareGroupCode=");
        sb.append(this.x);
        sb.append(", skuStock=");
        sb.append(this.y);
        sb.append(", salable=");
        sb.append(this.z);
        sb.append(", maxBuyingLimit=");
        sb.append(this.A);
        sb.append(", outOfStockText=");
        sb.append(this.B);
        sb.append(", stockHintTemplate=");
        sb.append(this.C);
        sb.append(", limitHintTemplate=");
        return z0.b(sb, this.D, ')');
    }

    @Nullable
    public final String u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1364018833") ? (String) iSurgeon.surgeon$dispatch("-1364018833", new Object[]{this}) : this.w;
    }

    @Nullable
    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1678631164") ? (String) iSurgeon.surgeon$dispatch("1678631164", new Object[]{this}) : this.x;
    }

    @Nullable
    public final String w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182063390")) {
            return (String) iSurgeon.surgeon$dispatch("1182063390", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final String x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "933858092") ? (String) iSurgeon.surgeon$dispatch("933858092", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "561187893") ? (String) iSurgeon.surgeon$dispatch("561187893", new Object[]{this}) : this.c;
    }

    public final long z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559093227") ? ((Long) iSurgeon.surgeon$dispatch("-559093227", new Object[]{this})).longValue() : this.d;
    }
}
