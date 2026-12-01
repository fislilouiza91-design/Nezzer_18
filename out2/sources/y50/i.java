package y50;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String A;

    @Nullable
    public final String B;

    @Nullable
    public final String C;

    @Nullable
    public final String D;

    @Nullable
    public final String E;

    @Nullable
    public final String F;

    @Nullable
    public final String G;

    @Nullable
    public final String H;

    @Nullable
    public final String I;
    public final boolean J;
    public final boolean K;
    public final boolean L;

    @Nullable
    public final String M;

    @Nullable
    public final String N;

    @Nullable
    public final String O;

    @Nullable
    public final String P;

    @Nullable
    public final String Q;

    @Nullable
    public final String R;

    @Nullable
    public final String S;

    @Nullable
    public final String T;

    @Nullable
    public final String U;

    @Nullable
    public final String V;

    @Nullable
    public final String W;

    @Nullable
    public final String X;

    @Nullable
    public final String Y;

    @Nullable
    public final String Z;

    @Nullable
    public final String a;

    @Nullable
    public final String a0;

    @Nullable
    public final String b;

    @Nullable
    public final String b0;

    @Nullable
    public final String c;

    @Nullable
    public final String c0;

    @Nullable
    public final String d;

    @Nullable
    public final String d0;

    @Nullable
    public final String e;

    @Nullable
    public final Map<String, String> e0;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final String n;

    @Nullable
    public final String o;

    @Nullable
    public final String p;

    @Nullable
    public final String q;

    @Nullable
    public final String r;

    @Nullable
    public final String s;

    @Nullable
    public final String t;

    @Nullable
    public final String u;

    @Nullable
    public final String v;

    @Nullable
    public final String w;

    @Nullable
    public final String x;

    @Nullable
    public final String y;

    @Nullable
    public final String z;

    public i() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
    }

    public static i a(i iVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, int i, int i2) {
        String str8 = iVar.a;
        String str9 = (i & 2) != 0 ? iVar.b : str;
        String str10 = iVar.c;
        String str11 = (i & 8) != 0 ? iVar.d : str2;
        String str12 = iVar.e;
        String str13 = iVar.f;
        String str14 = iVar.g;
        String str15 = iVar.h;
        String str16 = iVar.i;
        String str17 = iVar.j;
        String str18 = iVar.k;
        String str19 = iVar.l;
        String str20 = iVar.m;
        String str21 = iVar.n;
        String str22 = (i & 16384) != 0 ? iVar.o : str3;
        String str23 = (32768 & i) != 0 ? iVar.p : str4;
        String str24 = (65536 & i) != 0 ? iVar.q : str5;
        String str25 = iVar.r;
        String str26 = iVar.s;
        String str27 = iVar.t;
        String str28 = iVar.u;
        String str29 = iVar.v;
        String str30 = iVar.w;
        String str31 = (i & 8388608) != 0 ? iVar.x : str6;
        String str32 = iVar.y;
        String str33 = iVar.z;
        String str34 = iVar.A;
        String str35 = iVar.B;
        String str36 = iVar.C;
        String str37 = iVar.D;
        String str38 = iVar.E;
        String str39 = iVar.F;
        String str40 = iVar.G;
        String str41 = iVar.H;
        String str42 = iVar.I;
        boolean z = iVar.J;
        boolean z2 = iVar.K;
        boolean z3 = iVar.L;
        String str43 = iVar.M;
        String str44 = iVar.N;
        String str45 = iVar.O;
        String str46 = iVar.P;
        String str47 = iVar.Q;
        String str48 = iVar.R;
        String str49 = iVar.S;
        String str50 = iVar.T;
        String str51 = iVar.U;
        String str52 = iVar.V;
        String str53 = iVar.W;
        String str54 = iVar.X;
        String str55 = iVar.Y;
        String str56 = iVar.Z;
        String str57 = iVar.a0;
        String str58 = iVar.b0;
        String str59 = iVar.c0;
        String str60 = (i2 & 8388608) != 0 ? iVar.d0 : str7;
        Map map2 = (i2 & 16777216) != 0 ? iVar.e0 : map;
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1261616934") ? (i) iSurgeon.surgeon$dispatch("-1261616934", new Object[]{iVar, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, map2}) : new i(str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, z, z2, z3, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, (Map<String, String>) map2);
    }

    @Nullable
    public final String A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218659058") ? (String) iSurgeon.surgeon$dispatch("218659058", new Object[]{this}) : this.Q;
    }

    @Nullable
    public final String B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "173167525") ? (String) iSurgeon.surgeon$dispatch("173167525", new Object[]{this}) : this.Z;
    }

    @Nullable
    public final String C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1423357922") ? (String) iSurgeon.surgeon$dispatch("-1423357922", new Object[]{this}) : this.x;
    }

    @Nullable
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1559481770") ? (String) iSurgeon.surgeon$dispatch("1559481770", new Object[]{this}) : this.w;
    }

    @Nullable
    public final String E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1499569126") ? (String) iSurgeon.surgeon$dispatch("-1499569126", new Object[]{this}) : this.v;
    }

    @Nullable
    public final String F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121559711") ? (String) iSurgeon.surgeon$dispatch("-1121559711", new Object[]{this}) : this.c0;
    }

    @Nullable
    public final String G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1596264614") ? (String) iSurgeon.surgeon$dispatch("1596264614", new Object[]{this}) : this.k;
    }

    @Nullable
    public final String H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1670982360") ? (String) iSurgeon.surgeon$dispatch("-1670982360", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1307258002") ? (String) iSurgeon.surgeon$dispatch("1307258002", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1123833305") ? (String) iSurgeon.surgeon$dispatch("-1123833305", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1763337819") ? (String) iSurgeon.surgeon$dispatch("1763337819", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "9746874") ? (String) iSurgeon.surgeon$dispatch("9746874", new Object[]{this}) : this.B;
    }

    @Nullable
    public final String M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-176193862") ? (String) iSurgeon.surgeon$dispatch("-176193862", new Object[]{this}) : this.M;
    }

    @Nullable
    public final String N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-149225052") ? (String) iSurgeon.surgeon$dispatch("-149225052", new Object[]{this}) : this.E;
    }

    @Nullable
    public final String O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1220453058") ? (String) iSurgeon.surgeon$dispatch("-1220453058", new Object[]{this}) : this.d0;
    }

    @Nullable
    public final String P() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-250613641") ? (String) iSurgeon.surgeon$dispatch("-250613641", new Object[]{this}) : this.U;
    }

    @Nullable
    public final String Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-466954297") ? (String) iSurgeon.surgeon$dispatch("-466954297", new Object[]{this}) : this.D;
    }

    @Nullable
    public final String R() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1668622885") ? (String) iSurgeon.surgeon$dispatch("1668622885", new Object[]{this}) : this.N;
    }

    @Nullable
    public final String S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1346449195") ? (String) iSurgeon.surgeon$dispatch("1346449195", new Object[]{this}) : this.O;
    }

    @Nullable
    public final String T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "471149918") ? (String) iSurgeon.surgeon$dispatch("471149918", new Object[]{this}) : this.F;
    }

    @Nullable
    public final String U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1876232012") ? (String) iSurgeon.surgeon$dispatch("-1876232012", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-178897875") ? (String) iSurgeon.surgeon$dispatch("-178897875", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "896151182") ? (String) iSurgeon.surgeon$dispatch("896151182", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-980135955") ? (String) iSurgeon.surgeon$dispatch("-980135955", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "457584614") ? (String) iSurgeon.surgeon$dispatch("457584614", new Object[]{this}) : this.W;
    }

    @Nullable
    public final String Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-524634355") ? (String) iSurgeon.surgeon$dispatch("-524634355", new Object[]{this}) : this.T;
    }

    @Nullable
    public final String a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-839873319") ? (String) iSurgeon.surgeon$dispatch("-839873319", new Object[]{this}) : this.y;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1593773430") ? (String) iSurgeon.surgeon$dispatch("-1593773430", new Object[]{this}) : this.C;
    }

    @Nullable
    public final String b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049731225") ? (String) iSurgeon.surgeon$dispatch("-2049731225", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-68187458") ? (String) iSurgeon.surgeon$dispatch("-68187458", new Object[]{this}) : this.t;
    }

    @Nullable
    public final String c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-256037556") ? (String) iSurgeon.surgeon$dispatch("-256037556", new Object[]{this}) : this.S;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1051284010") ? (String) iSurgeon.surgeon$dispatch("-1051284010", new Object[]{this}) : this.s;
    }

    @Nullable
    public final String d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1608325010") ? (String) iSurgeon.surgeon$dispatch("-1608325010", new Object[]{this}) : this.Y;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-125558730") ? (String) iSurgeon.surgeon$dispatch("-125558730", new Object[]{this}) : this.r;
    }

    @Nullable
    public final String e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1516896812") ? (String) iSurgeon.surgeon$dispatch("1516896812", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845470222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("845470222", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.i.a(this.a, iVar.a) && kotlin.jvm.internal.i.a(this.b, iVar.b) && kotlin.jvm.internal.i.a(this.c, iVar.c) && kotlin.jvm.internal.i.a(this.d, iVar.d) && kotlin.jvm.internal.i.a(this.e, iVar.e) && kotlin.jvm.internal.i.a(this.f, iVar.f) && kotlin.jvm.internal.i.a(this.g, iVar.g) && kotlin.jvm.internal.i.a(this.h, iVar.h) && kotlin.jvm.internal.i.a(this.i, iVar.i) && kotlin.jvm.internal.i.a(this.j, iVar.j) && kotlin.jvm.internal.i.a(this.k, iVar.k) && kotlin.jvm.internal.i.a(this.l, iVar.l) && kotlin.jvm.internal.i.a(this.m, iVar.m) && kotlin.jvm.internal.i.a(this.n, iVar.n) && kotlin.jvm.internal.i.a(this.o, iVar.o) && kotlin.jvm.internal.i.a(this.p, iVar.p) && kotlin.jvm.internal.i.a(this.q, iVar.q) && kotlin.jvm.internal.i.a(this.r, iVar.r) && kotlin.jvm.internal.i.a(this.s, iVar.s) && kotlin.jvm.internal.i.a(this.t, iVar.t) && kotlin.jvm.internal.i.a(this.u, iVar.u) && kotlin.jvm.internal.i.a(this.v, iVar.v) && kotlin.jvm.internal.i.a(this.w, iVar.w) && kotlin.jvm.internal.i.a(this.x, iVar.x) && kotlin.jvm.internal.i.a(this.y, iVar.y) && kotlin.jvm.internal.i.a(this.z, iVar.z) && kotlin.jvm.internal.i.a(this.A, iVar.A) && kotlin.jvm.internal.i.a(this.B, iVar.B) && kotlin.jvm.internal.i.a(this.C, iVar.C) && kotlin.jvm.internal.i.a(this.D, iVar.D) && kotlin.jvm.internal.i.a(this.E, iVar.E) && kotlin.jvm.internal.i.a(this.F, iVar.F) && kotlin.jvm.internal.i.a(this.G, iVar.G) && kotlin.jvm.internal.i.a(this.H, iVar.H) && kotlin.jvm.internal.i.a(this.I, iVar.I) && this.J == iVar.J && this.K == iVar.K && this.L == iVar.L && kotlin.jvm.internal.i.a(this.M, iVar.M) && kotlin.jvm.internal.i.a(this.N, iVar.N) && kotlin.jvm.internal.i.a(this.O, iVar.O) && kotlin.jvm.internal.i.a(this.P, iVar.P) && kotlin.jvm.internal.i.a(this.Q, iVar.Q) && kotlin.jvm.internal.i.a(this.R, iVar.R) && kotlin.jvm.internal.i.a(this.S, iVar.S) && kotlin.jvm.internal.i.a(this.T, iVar.T) && kotlin.jvm.internal.i.a(this.U, iVar.U) && kotlin.jvm.internal.i.a(this.V, iVar.V) && kotlin.jvm.internal.i.a(this.W, iVar.W) && kotlin.jvm.internal.i.a(this.X, iVar.X) && kotlin.jvm.internal.i.a(this.Y, iVar.Y) && kotlin.jvm.internal.i.a(this.Z, iVar.Z) && kotlin.jvm.internal.i.a(this.a0, iVar.a0) && kotlin.jvm.internal.i.a(this.b0, iVar.b0) && kotlin.jvm.internal.i.a(this.c0, iVar.c0) && kotlin.jvm.internal.i.a(this.d0, iVar.d0) && kotlin.jvm.internal.i.a(this.e0, iVar.e0);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805447039") ? (String) iSurgeon.surgeon$dispatch("-805447039", new Object[]{this}) : this.u;
    }

    @Nullable
    public final String f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1245206866") ? (String) iSurgeon.surgeon$dispatch("-1245206866", new Object[]{this}) : this.p;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2075742119") ? (String) iSurgeon.surgeon$dispatch("-2075742119", new Object[]{this}) : this.H;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1075344461") ? (String) iSurgeon.surgeon$dispatch("-1075344461", new Object[]{this}) : this.V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r3v104, types: [int] */
    /* JADX WARN: Type inference failed for: r3v106, types: [int] */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v144 */
    /* JADX WARN: Type inference failed for: r3v145 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573396539")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-573396539", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.h;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.i;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.j;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.k;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.l;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.m;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.n;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.o;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.p;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.q;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.r;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.s;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.t;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.u;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.v;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.w;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.x;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.y;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.z;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.A;
        int iHashCode27 = (iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.B;
        int iHashCode28 = (iHashCode27 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.C;
        int iHashCode29 = (iHashCode28 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.D;
        int iHashCode30 = (iHashCode29 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.E;
        int iHashCode31 = (iHashCode30 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.F;
        int iHashCode32 = (iHashCode31 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.G;
        int iHashCode33 = (iHashCode32 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.H;
        int iHashCode34 = (iHashCode33 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.I;
        int iHashCode35 = (iHashCode34 + (str35 == null ? 0 : str35.hashCode())) * 31;
        boolean z = this.J;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iHashCode35 + r3) * 31;
        boolean z2 = this.K;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (i + r4) * 31;
        boolean z3 = this.L;
        int i3 = (i2 + (z3 ? 1 : z3)) * 31;
        String str36 = this.M;
        int iHashCode36 = (i3 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.N;
        int iHashCode37 = (iHashCode36 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.O;
        int iHashCode38 = (iHashCode37 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.P;
        int iHashCode39 = (iHashCode38 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.Q;
        int iHashCode40 = (iHashCode39 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.R;
        int iHashCode41 = (iHashCode40 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.S;
        int iHashCode42 = (iHashCode41 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.T;
        int iHashCode43 = (iHashCode42 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.U;
        int iHashCode44 = (iHashCode43 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.V;
        int iHashCode45 = (iHashCode44 + (str45 == null ? 0 : str45.hashCode())) * 31;
        String str46 = this.W;
        int iHashCode46 = (iHashCode45 + (str46 == null ? 0 : str46.hashCode())) * 31;
        String str47 = this.X;
        int iHashCode47 = (iHashCode46 + (str47 == null ? 0 : str47.hashCode())) * 31;
        String str48 = this.Y;
        int iHashCode48 = (iHashCode47 + (str48 == null ? 0 : str48.hashCode())) * 31;
        String str49 = this.Z;
        int iHashCode49 = (iHashCode48 + (str49 == null ? 0 : str49.hashCode())) * 31;
        String str50 = this.a0;
        int iHashCode50 = (iHashCode49 + (str50 == null ? 0 : str50.hashCode())) * 31;
        String str51 = this.b0;
        int iHashCode51 = (iHashCode50 + (str51 == null ? 0 : str51.hashCode())) * 31;
        String str52 = this.c0;
        int iHashCode52 = (iHashCode51 + (str52 == null ? 0 : str52.hashCode())) * 31;
        String str53 = this.d0;
        int iHashCode53 = (iHashCode52 + (str53 == null ? 0 : str53.hashCode())) * 31;
        Map<String, String> map = this.e0;
        return iHashCode53 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2110430912") ? (String) iSurgeon.surgeon$dispatch("2110430912", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "580295766") ? (String) iSurgeon.surgeon$dispatch("580295766", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1470947385") ? (String) iSurgeon.surgeon$dispatch("-1470947385", new Object[]{this}) : this.a0;
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1273864379") ? (String) iSurgeon.surgeon$dispatch("1273864379", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1964812409") ? (String) iSurgeon.surgeon$dispatch("-1964812409", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1389067708") ? (String) iSurgeon.surgeon$dispatch("-1389067708", new Object[]{this}) : this.X;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1817366467") ? ((Boolean) iSurgeon.surgeon$dispatch("1817366467", new Object[]{this})).booleanValue() : this.L;
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1127087598") ? (String) iSurgeon.surgeon$dispatch("-1127087598", new Object[]{this}) : this.I;
    }

    @Nullable
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "502433005") ? (String) iSurgeon.surgeon$dispatch("502433005", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-292828177") ? (String) iSurgeon.surgeon$dispatch("-292828177", new Object[]{this}) : this.P;
    }

    @Nullable
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-897132000") ? (String) iSurgeon.surgeon$dispatch("-897132000", new Object[]{this}) : this.G;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1491205854") ? ((Boolean) iSurgeon.surgeon$dispatch("1491205854", new Object[]{this})).booleanValue() : this.J;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551449311")) {
            return (String) iSurgeon.surgeon$dispatch("1551449311", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RawRouteParams(url=");
        sb.append(this.a);
        sb.append(", productId=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", sourceType=");
        sb.append(this.d);
        sb.append(", spm=");
        sb.append(this.e);
        sb.append(", channel=");
        sb.append(this.f);
        sb.append(", promotionId=");
        sb.append(this.g);
        sb.append(", compareFields=");
        sb.append(this.h);
        sb.append(", extRequestParams=");
        sb.append(this.i);
        sb.append(", preselectSkuId=");
        sb.append(this.j);
        sb.append(", preselectLogisticsCompany=");
        sb.append(this.k);
        sb.append(", preselectLogisticsGroup=");
        sb.append(this.l);
        sb.append(", sourcePageFrom=");
        sb.append(this.m);
        sb.append(", channelLinkTag=");
        sb.append(this.n);
        sb.append(", currentVehicleId=");
        sb.append(this.o);
        sb.append(", vehicleTreeKey=");
        sb.append(this.p);
        sb.append(", tdIdentity=");
        sb.append(this.q);
        sb.append(", affFsk=");
        sb.append(this.r);
        sb.append(", affFcid=");
        sb.append(this.s);
        sb.append(", af=");
        sb.append(this.t);
        sb.append(", affShortKey=");
        sb.append(this.u);
        sb.append(", pdpNpiRaw=");
        sb.append(this.v);
        sb.append(", pdpNpiFromIntent=");
        sb.append(this.w);
        sb.append(", pdpExtF=");
        sb.append(this.x);
        sb.append(", targetPage=");
        sb.append(this.y);
        sb.append(", miniEntryPool=");
        sb.append(this.z);
        sb.append(", invitationCode=");
        sb.append(this.A);
        sb.append(", promotionType=");
        sb.append(this.B);
        sb.append(", actId=");
        sb.append(this.C);
        sb.append(", requestId=");
        sb.append(this.D);
        sb.append(", quantity=");
        sb.append(this.E);
        sb.append(", selectedPropValueIds=");
        sb.append(this.F);
        sb.append(", fromPageHash=");
        sb.append(this.G);
        sb.append(", business=");
        sb.append(this.H);
        sb.append(", eventId=");
        sb.append(this.I);
        sb.append(", hideQuantity=");
        sb.append(this.J);
        sb.append(", hideShipping=");
        sb.append(this.K);
        sb.append(", disableAddWhenInvalid=");
        sb.append(this.L);
        sb.append(", pvid=");
        sb.append(this.M);
        sb.append(", scmCnt=");
        sb.append(this.N);
        sb.append(", scmUrl=");
        sb.append(this.O);
        sb.append(", focusType=");
        sb.append(this.P);
        sb.append(", pageFrom=");
        sb.append(this.Q);
        sb.append(", md=");
        sb.append(this.R);
        sb.append(", tid=");
        sb.append(this.S);
        sb.append(", srcSns=");
        sb.append(this.T);
        sb.append(", rankingT=");
        sb.append(this.U);
        sb.append(", businessType=");
        sb.append(this.V);
        sb.append(", spreadType=");
        sb.append(this.W);
        sb.append(", customShareIcon=");
        sb.append(this.X);
        sb.append(", trackParams=");
        sb.append(this.Y);
        sb.append(", pdpCdi=");
        sb.append(this.Z);
        sb.append(", combineBizType=");
        sb.append(this.a0);
        sb.append(", launchTid=");
        sb.append(this.b0);
        sb.append(", pdpSrc=");
        sb.append(this.c0);
        sb.append(", queryParam=");
        sb.append(this.d0);
        sb.append(", levelOneExtF=");
        return m.b(sb, this.e0, ')');
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1193226533") ? ((Boolean) iSurgeon.surgeon$dispatch("-1193226533", new Object[]{this})).booleanValue() : this.K;
    }

    @Nullable
    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1547398081") ? (String) iSurgeon.surgeon$dispatch("-1547398081", new Object[]{this}) : this.A;
    }

    @Nullable
    public final String w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1351824743") ? (String) iSurgeon.surgeon$dispatch("-1351824743", new Object[]{this}) : this.b0;
    }

    @Nullable
    public final Map<String, String> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-20233963") ? (Map) iSurgeon.surgeon$dispatch("-20233963", new Object[]{this}) : this.e0;
    }

    @Nullable
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "822239024") ? (String) iSurgeon.surgeon$dispatch("822239024", new Object[]{this}) : this.R;
    }

    @Nullable
    public final String z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1603005268") ? (String) iSurgeon.surgeon$dispatch("1603005268", new Object[]{this}) : this.z;
    }

    public i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, boolean z, boolean z2, boolean z3, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable String str40, @Nullable String str41, @Nullable String str42, @Nullable String str43, @Nullable String str44, @Nullable String str45, @Nullable String str46, @Nullable String str47, @Nullable String str48, @Nullable String str49, @Nullable String str50, @Nullable String str51, @Nullable String str52, @Nullable String str53, @Nullable Map<String, String> map) {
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
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
        this.o = str15;
        this.p = str16;
        this.q = str17;
        this.r = str18;
        this.s = str19;
        this.t = str20;
        this.u = str21;
        this.v = str22;
        this.w = str23;
        this.x = str24;
        this.y = str25;
        this.z = str26;
        this.A = str27;
        this.B = str28;
        this.C = str29;
        this.D = str30;
        this.E = str31;
        this.F = str32;
        this.G = str33;
        this.H = str34;
        this.I = str35;
        this.J = z;
        this.K = z2;
        this.L = z3;
        this.M = str36;
        this.N = str37;
        this.O = str38;
        this.P = str39;
        this.Q = str40;
        this.R = str41;
        this.S = str42;
        this.T = str43;
        this.U = str44;
        this.V = str45;
        this.W = str46;
        this.X = str47;
        this.Y = str48;
        this.Z = str49;
        this.a0 = str50;
        this.b0 = str51;
        this.c0 = str52;
        this.d0 = str53;
        this.e0 = map;
    }

    public /* synthetic */ i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, boolean z, boolean z2, boolean z3, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, int i, int i2) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (String) null, (i & 131072) != 0 ? null : str17, (i & 262144) != 0 ? null : str18, (i & 524288) != 0 ? null : str19, (i & 1048576) != 0 ? null : str20, (i & 2097152) != 0 ? null : str21, (i & 4194304) != 0 ? null : str22, (i & 8388608) != 0 ? null : str23, (i & 16777216) != 0 ? null : str24, (i & 33554432) != 0 ? null : str25, (i & 67108864) != 0 ? null : str26, (i & 134217728) != 0 ? null : str27, (i & 268435456) != 0 ? null : str28, (i & 536870912) != 0 ? null : str29, (i & 1073741824) != 0 ? null : str30, (i & Integer.MIN_VALUE) != 0 ? null : str31, (i2 & 1) != 0 ? null : str32, (i2 & 2) != 0 ? null : str33, (i2 & 4) != 0 ? null : str34, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) == 0 ? z3 : false, (i2 & 64) != 0 ? null : str35, (i2 & 128) != 0 ? null : str36, (i2 & 256) != 0 ? null : str37, (i2 & 512) != 0 ? null : str38, (i2 & 1024) != 0 ? null : str39, (i2 & 2048) != 0 ? null : str40, (i2 & 4096) != 0 ? null : str41, (i2 & 8192) != 0 ? null : str42, (i2 & 16384) != 0 ? null : str43, (i2 & 32768) != 0 ? null : str44, (65536 & i2) != 0 ? null : str45, (i2 & 131072) != 0 ? null : str46, (i2 & 262144) != 0 ? null : str47, (i2 & 524288) != 0 ? null : str48, (i2 & 1048576) != 0 ? null : str49, (i2 & 2097152) != 0 ? null : str50, (i2 & 4194304) != 0 ? null : str51, (i2 & 8388608) != 0 ? null : str52, (Map<String, String>) null);
    }
}
