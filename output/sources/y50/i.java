package y50;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.webview.export.extension.SettingKeys;
import com.uc.webview.export.extension.UCCore;
import com.uc.webview.export.extension.UCExtension;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f73856a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @Nullable
    public final String f73857a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f73858b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @Nullable
    public final String f73859b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f73860c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @Nullable
    public final String f73861c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f73862d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @Nullable
    public final String f73863d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f73864e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f73865e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f73866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f73867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f73868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f73869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f73870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f73871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f73872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final String f73873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final String f73874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final String f73875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f73876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final String f73877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final String f73878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final String f73879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public final String f73880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public final String f73881u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final String f73882v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final String f73883w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public final String f73884x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public final String f73885y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public final String f73886z;

    public i() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
    }

    public static i a(i iVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, int i12, int i13) {
        String str8 = iVar.f73856a;
        String str9 = (i12 & 2) != 0 ? iVar.f73858b : str;
        String str10 = iVar.f73860c;
        String str11 = (i12 & 8) != 0 ? iVar.f73862d : str2;
        String str12 = iVar.f73864e;
        String str13 = iVar.f73866f;
        String str14 = iVar.f73867g;
        String str15 = iVar.f73868h;
        String str16 = iVar.f73869i;
        String str17 = iVar.f73870j;
        String str18 = iVar.f73871k;
        String str19 = iVar.f73872l;
        String str20 = iVar.f73873m;
        String str21 = iVar.f73874n;
        String str22 = (i12 & 16384) != 0 ? iVar.f73875o : str3;
        String str23 = (32768 & i12) != 0 ? iVar.f73876p : str4;
        String str24 = (65536 & i12) != 0 ? iVar.f73877q : str5;
        String str25 = iVar.f73878r;
        String str26 = iVar.f73879s;
        String str27 = iVar.f73880t;
        String str28 = iVar.f73881u;
        String str29 = iVar.f73882v;
        String str30 = iVar.f73883w;
        String str31 = (i12 & 8388608) != 0 ? iVar.f73884x : str6;
        String str32 = iVar.f73885y;
        String str33 = iVar.f73886z;
        String str34 = iVar.A;
        String str35 = iVar.B;
        String str36 = iVar.C;
        String str37 = iVar.D;
        String str38 = iVar.E;
        String str39 = iVar.F;
        String str40 = iVar.G;
        String str41 = iVar.H;
        String str42 = iVar.I;
        boolean z12 = iVar.J;
        boolean z13 = iVar.K;
        boolean z14 = iVar.L;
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
        String str57 = iVar.f73857a0;
        String str58 = iVar.f73859b0;
        String str59 = iVar.f73861c0;
        String str60 = (i13 & 8388608) != 0 ? iVar.f73863d0 : str7;
        Map map2 = (i13 & 16777216) != 0 ? iVar.f73865e0 : map;
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1261616934") ? (i) iSurgeon.surgeon$dispatch("-1261616934", new Object[]{iVar, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14), str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, map2}) : new i(str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, z12, z13, z14, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, (Map<String, String>) map2);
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
        return InstrumentAPI.support(iSurgeon, "-1423357922") ? (String) iSurgeon.surgeon$dispatch("-1423357922", new Object[]{this}) : this.f73884x;
    }

    @Nullable
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1559481770") ? (String) iSurgeon.surgeon$dispatch("1559481770", new Object[]{this}) : this.f73883w;
    }

    @Nullable
    public final String E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1499569126") ? (String) iSurgeon.surgeon$dispatch("-1499569126", new Object[]{this}) : this.f73882v;
    }

    @Nullable
    public final String F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121559711") ? (String) iSurgeon.surgeon$dispatch("-1121559711", new Object[]{this}) : this.f73861c0;
    }

    @Nullable
    public final String G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1596264614") ? (String) iSurgeon.surgeon$dispatch("1596264614", new Object[]{this}) : this.f73871k;
    }

    @Nullable
    public final String H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1670982360") ? (String) iSurgeon.surgeon$dispatch("-1670982360", new Object[]{this}) : this.f73872l;
    }

    @Nullable
    public final String I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1307258002") ? (String) iSurgeon.surgeon$dispatch("1307258002", new Object[]{this}) : this.f73870j;
    }

    @Nullable
    public final String J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1123833305") ? (String) iSurgeon.surgeon$dispatch("-1123833305", new Object[]{this}) : this.f73858b;
    }

    @Nullable
    public final String K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1763337819") ? (String) iSurgeon.surgeon$dispatch("1763337819", new Object[]{this}) : this.f73867g;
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
        return InstrumentAPI.support(iSurgeon, "-1220453058") ? (String) iSurgeon.surgeon$dispatch("-1220453058", new Object[]{this}) : this.f73863d0;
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
        return InstrumentAPI.support(iSurgeon, "-1876232012") ? (String) iSurgeon.surgeon$dispatch("-1876232012", new Object[]{this}) : this.f73860c;
    }

    @Nullable
    public final String V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-178897875") ? (String) iSurgeon.surgeon$dispatch("-178897875", new Object[]{this}) : this.f73873m;
    }

    @Nullable
    public final String W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "896151182") ? (String) iSurgeon.surgeon$dispatch("896151182", new Object[]{this}) : this.f73862d;
    }

    @Nullable
    public final String X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-980135955") ? (String) iSurgeon.surgeon$dispatch("-980135955", new Object[]{this}) : this.f73864e;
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
        return InstrumentAPI.support(iSurgeon, "-839873319") ? (String) iSurgeon.surgeon$dispatch("-839873319", new Object[]{this}) : this.f73885y;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1593773430") ? (String) iSurgeon.surgeon$dispatch("-1593773430", new Object[]{this}) : this.C;
    }

    @Nullable
    public final String b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049731225") ? (String) iSurgeon.surgeon$dispatch("-2049731225", new Object[]{this}) : this.f73877q;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-68187458") ? (String) iSurgeon.surgeon$dispatch("-68187458", new Object[]{this}) : this.f73880t;
    }

    @Nullable
    public final String c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-256037556") ? (String) iSurgeon.surgeon$dispatch("-256037556", new Object[]{this}) : this.S;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1051284010") ? (String) iSurgeon.surgeon$dispatch("-1051284010", new Object[]{this}) : this.f73879s;
    }

    @Nullable
    public final String d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1608325010") ? (String) iSurgeon.surgeon$dispatch("-1608325010", new Object[]{this}) : this.Y;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-125558730") ? (String) iSurgeon.surgeon$dispatch("-125558730", new Object[]{this}) : this.f73878r;
    }

    @Nullable
    public final String e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1516896812") ? (String) iSurgeon.surgeon$dispatch("1516896812", new Object[]{this}) : this.f73856a;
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
        return kotlin.jvm.internal.i.a(this.f73856a, iVar.f73856a) && kotlin.jvm.internal.i.a(this.f73858b, iVar.f73858b) && kotlin.jvm.internal.i.a(this.f73860c, iVar.f73860c) && kotlin.jvm.internal.i.a(this.f73862d, iVar.f73862d) && kotlin.jvm.internal.i.a(this.f73864e, iVar.f73864e) && kotlin.jvm.internal.i.a(this.f73866f, iVar.f73866f) && kotlin.jvm.internal.i.a(this.f73867g, iVar.f73867g) && kotlin.jvm.internal.i.a(this.f73868h, iVar.f73868h) && kotlin.jvm.internal.i.a(this.f73869i, iVar.f73869i) && kotlin.jvm.internal.i.a(this.f73870j, iVar.f73870j) && kotlin.jvm.internal.i.a(this.f73871k, iVar.f73871k) && kotlin.jvm.internal.i.a(this.f73872l, iVar.f73872l) && kotlin.jvm.internal.i.a(this.f73873m, iVar.f73873m) && kotlin.jvm.internal.i.a(this.f73874n, iVar.f73874n) && kotlin.jvm.internal.i.a(this.f73875o, iVar.f73875o) && kotlin.jvm.internal.i.a(this.f73876p, iVar.f73876p) && kotlin.jvm.internal.i.a(this.f73877q, iVar.f73877q) && kotlin.jvm.internal.i.a(this.f73878r, iVar.f73878r) && kotlin.jvm.internal.i.a(this.f73879s, iVar.f73879s) && kotlin.jvm.internal.i.a(this.f73880t, iVar.f73880t) && kotlin.jvm.internal.i.a(this.f73881u, iVar.f73881u) && kotlin.jvm.internal.i.a(this.f73882v, iVar.f73882v) && kotlin.jvm.internal.i.a(this.f73883w, iVar.f73883w) && kotlin.jvm.internal.i.a(this.f73884x, iVar.f73884x) && kotlin.jvm.internal.i.a(this.f73885y, iVar.f73885y) && kotlin.jvm.internal.i.a(this.f73886z, iVar.f73886z) && kotlin.jvm.internal.i.a(this.A, iVar.A) && kotlin.jvm.internal.i.a(this.B, iVar.B) && kotlin.jvm.internal.i.a(this.C, iVar.C) && kotlin.jvm.internal.i.a(this.D, iVar.D) && kotlin.jvm.internal.i.a(this.E, iVar.E) && kotlin.jvm.internal.i.a(this.F, iVar.F) && kotlin.jvm.internal.i.a(this.G, iVar.G) && kotlin.jvm.internal.i.a(this.H, iVar.H) && kotlin.jvm.internal.i.a(this.I, iVar.I) && this.J == iVar.J && this.K == iVar.K && this.L == iVar.L && kotlin.jvm.internal.i.a(this.M, iVar.M) && kotlin.jvm.internal.i.a(this.N, iVar.N) && kotlin.jvm.internal.i.a(this.O, iVar.O) && kotlin.jvm.internal.i.a(this.P, iVar.P) && kotlin.jvm.internal.i.a(this.Q, iVar.Q) && kotlin.jvm.internal.i.a(this.R, iVar.R) && kotlin.jvm.internal.i.a(this.S, iVar.S) && kotlin.jvm.internal.i.a(this.T, iVar.T) && kotlin.jvm.internal.i.a(this.U, iVar.U) && kotlin.jvm.internal.i.a(this.V, iVar.V) && kotlin.jvm.internal.i.a(this.W, iVar.W) && kotlin.jvm.internal.i.a(this.X, iVar.X) && kotlin.jvm.internal.i.a(this.Y, iVar.Y) && kotlin.jvm.internal.i.a(this.Z, iVar.Z) && kotlin.jvm.internal.i.a(this.f73857a0, iVar.f73857a0) && kotlin.jvm.internal.i.a(this.f73859b0, iVar.f73859b0) && kotlin.jvm.internal.i.a(this.f73861c0, iVar.f73861c0) && kotlin.jvm.internal.i.a(this.f73863d0, iVar.f73863d0) && kotlin.jvm.internal.i.a(this.f73865e0, iVar.f73865e0);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805447039") ? (String) iSurgeon.surgeon$dispatch("-805447039", new Object[]{this}) : this.f73881u;
    }

    @Nullable
    public final String f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1245206866") ? (String) iSurgeon.surgeon$dispatch("-1245206866", new Object[]{this}) : this.f73876p;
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
        String str = this.f73856a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f73858b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f73860c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f73862d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f73864e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f73866f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f73867g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f73868h;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f73869i;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f73870j;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f73871k;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f73872l;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f73873m;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.f73874n;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.f73875o;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.f73876p;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.f73877q;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.f73878r;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.f73879s;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.f73880t;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.f73881u;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.f73882v;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.f73883w;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.f73884x;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.f73885y;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.f73886z;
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
        boolean z12 = this.J;
        ?? r6 = z12;
        if (z12) {
            r6 = 1;
        }
        int i12 = (iHashCode35 + r6) * 31;
        boolean z13 = this.K;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i13 = (i12 + r12) * 31;
        boolean z14 = this.L;
        int i14 = (i13 + (z14 ? 1 : z14)) * 31;
        String str36 = this.M;
        int iHashCode36 = (i14 + (str36 == null ? 0 : str36.hashCode())) * 31;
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
        String str50 = this.f73857a0;
        int iHashCode50 = (iHashCode49 + (str50 == null ? 0 : str50.hashCode())) * 31;
        String str51 = this.f73859b0;
        int iHashCode51 = (iHashCode50 + (str51 == null ? 0 : str51.hashCode())) * 31;
        String str52 = this.f73861c0;
        int iHashCode52 = (iHashCode51 + (str52 == null ? 0 : str52.hashCode())) * 31;
        String str53 = this.f73863d0;
        int iHashCode53 = (iHashCode52 + (str53 == null ? 0 : str53.hashCode())) * 31;
        Map<String, String> map = this.f73865e0;
        return iHashCode53 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2110430912") ? (String) iSurgeon.surgeon$dispatch("2110430912", new Object[]{this}) : this.f73866f;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "580295766") ? (String) iSurgeon.surgeon$dispatch("580295766", new Object[]{this}) : this.f73874n;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1470947385") ? (String) iSurgeon.surgeon$dispatch("-1470947385", new Object[]{this}) : this.f73857a0;
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1273864379") ? (String) iSurgeon.surgeon$dispatch("1273864379", new Object[]{this}) : this.f73868h;
    }

    @Nullable
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1964812409") ? (String) iSurgeon.surgeon$dispatch("-1964812409", new Object[]{this}) : this.f73875o;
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
        return InstrumentAPI.support(iSurgeon, "502433005") ? (String) iSurgeon.surgeon$dispatch("502433005", new Object[]{this}) : this.f73869i;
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
        StringBuilder sb2 = new StringBuilder("RawRouteParams(url=");
        sb2.append(this.f73856a);
        sb2.append(", productId=");
        sb2.append(this.f73858b);
        sb2.append(", source=");
        sb2.append(this.f73860c);
        sb2.append(", sourceType=");
        sb2.append(this.f73862d);
        sb2.append(", spm=");
        sb2.append(this.f73864e);
        sb2.append(", channel=");
        sb2.append(this.f73866f);
        sb2.append(", promotionId=");
        sb2.append(this.f73867g);
        sb2.append(", compareFields=");
        sb2.append(this.f73868h);
        sb2.append(", extRequestParams=");
        sb2.append(this.f73869i);
        sb2.append(", preselectSkuId=");
        sb2.append(this.f73870j);
        sb2.append(", preselectLogisticsCompany=");
        sb2.append(this.f73871k);
        sb2.append(", preselectLogisticsGroup=");
        sb2.append(this.f73872l);
        sb2.append(", sourcePageFrom=");
        sb2.append(this.f73873m);
        sb2.append(", channelLinkTag=");
        sb2.append(this.f73874n);
        sb2.append(", currentVehicleId=");
        sb2.append(this.f73875o);
        sb2.append(", vehicleTreeKey=");
        sb2.append(this.f73876p);
        sb2.append(", tdIdentity=");
        sb2.append(this.f73877q);
        sb2.append(", affFsk=");
        sb2.append(this.f73878r);
        sb2.append(", affFcid=");
        sb2.append(this.f73879s);
        sb2.append(", af=");
        sb2.append(this.f73880t);
        sb2.append(", affShortKey=");
        sb2.append(this.f73881u);
        sb2.append(", pdpNpiRaw=");
        sb2.append(this.f73882v);
        sb2.append(", pdpNpiFromIntent=");
        sb2.append(this.f73883w);
        sb2.append(", pdpExtF=");
        sb2.append(this.f73884x);
        sb2.append(", targetPage=");
        sb2.append(this.f73885y);
        sb2.append(", miniEntryPool=");
        sb2.append(this.f73886z);
        sb2.append(", invitationCode=");
        sb2.append(this.A);
        sb2.append(", promotionType=");
        sb2.append(this.B);
        sb2.append(", actId=");
        sb2.append(this.C);
        sb2.append(", requestId=");
        sb2.append(this.D);
        sb2.append(", quantity=");
        sb2.append(this.E);
        sb2.append(", selectedPropValueIds=");
        sb2.append(this.F);
        sb2.append(", fromPageHash=");
        sb2.append(this.G);
        sb2.append(", business=");
        sb2.append(this.H);
        sb2.append(", eventId=");
        sb2.append(this.I);
        sb2.append(", hideQuantity=");
        sb2.append(this.J);
        sb2.append(", hideShipping=");
        sb2.append(this.K);
        sb2.append(", disableAddWhenInvalid=");
        sb2.append(this.L);
        sb2.append(", pvid=");
        sb2.append(this.M);
        sb2.append(", scmCnt=");
        sb2.append(this.N);
        sb2.append(", scmUrl=");
        sb2.append(this.O);
        sb2.append(", focusType=");
        sb2.append(this.P);
        sb2.append(", pageFrom=");
        sb2.append(this.Q);
        sb2.append(", md=");
        sb2.append(this.R);
        sb2.append(", tid=");
        sb2.append(this.S);
        sb2.append(", srcSns=");
        sb2.append(this.T);
        sb2.append(", rankingT=");
        sb2.append(this.U);
        sb2.append(", businessType=");
        sb2.append(this.V);
        sb2.append(", spreadType=");
        sb2.append(this.W);
        sb2.append(", customShareIcon=");
        sb2.append(this.X);
        sb2.append(", trackParams=");
        sb2.append(this.Y);
        sb2.append(", pdpCdi=");
        sb2.append(this.Z);
        sb2.append(", combineBizType=");
        sb2.append(this.f73857a0);
        sb2.append(", launchTid=");
        sb2.append(this.f73859b0);
        sb2.append(", pdpSrc=");
        sb2.append(this.f73861c0);
        sb2.append(", queryParam=");
        sb2.append(this.f73863d0);
        sb2.append(", levelOneExtF=");
        return m.b(sb2, this.f73865e0, ')');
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
        return InstrumentAPI.support(iSurgeon, "-1351824743") ? (String) iSurgeon.surgeon$dispatch("-1351824743", new Object[]{this}) : this.f73859b0;
    }

    @Nullable
    public final Map<String, String> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-20233963") ? (Map) iSurgeon.surgeon$dispatch("-20233963", new Object[]{this}) : this.f73865e0;
    }

    @Nullable
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "822239024") ? (String) iSurgeon.surgeon$dispatch("822239024", new Object[]{this}) : this.R;
    }

    @Nullable
    public final String z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1603005268") ? (String) iSurgeon.surgeon$dispatch("1603005268", new Object[]{this}) : this.f73886z;
    }

    public i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, boolean z12, boolean z13, boolean z14, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable String str40, @Nullable String str41, @Nullable String str42, @Nullable String str43, @Nullable String str44, @Nullable String str45, @Nullable String str46, @Nullable String str47, @Nullable String str48, @Nullable String str49, @Nullable String str50, @Nullable String str51, @Nullable String str52, @Nullable String str53, @Nullable Map<String, String> map) {
        this.f73856a = str;
        this.f73858b = str2;
        this.f73860c = str3;
        this.f73862d = str4;
        this.f73864e = str5;
        this.f73866f = str6;
        this.f73867g = str7;
        this.f73868h = str8;
        this.f73869i = str9;
        this.f73870j = str10;
        this.f73871k = str11;
        this.f73872l = str12;
        this.f73873m = str13;
        this.f73874n = str14;
        this.f73875o = str15;
        this.f73876p = str16;
        this.f73877q = str17;
        this.f73878r = str18;
        this.f73879s = str19;
        this.f73880t = str20;
        this.f73881u = str21;
        this.f73882v = str22;
        this.f73883w = str23;
        this.f73884x = str24;
        this.f73885y = str25;
        this.f73886z = str26;
        this.A = str27;
        this.B = str28;
        this.C = str29;
        this.D = str30;
        this.E = str31;
        this.F = str32;
        this.G = str33;
        this.H = str34;
        this.I = str35;
        this.J = z12;
        this.K = z13;
        this.L = z14;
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
        this.f73857a0 = str50;
        this.f73859b0 = str51;
        this.f73861c0 = str52;
        this.f73863d0 = str53;
        this.f73865e0 = map;
    }

    public /* synthetic */ i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, boolean z12, boolean z13, boolean z14, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, int i12, int i13) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? null : str5, (i12 & 32) != 0 ? null : str6, (i12 & 64) != 0 ? null : str7, (i12 & 128) != 0 ? null : str8, (i12 & 256) != 0 ? null : str9, (i12 & 512) != 0 ? null : str10, (i12 & 1024) != 0 ? null : str11, (i12 & 2048) != 0 ? null : str12, (i12 & 4096) != 0 ? null : str13, (i12 & 8192) != 0 ? null : str14, (i12 & 16384) != 0 ? null : str15, (i12 & 32768) != 0 ? null : str16, (String) null, (i12 & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) != 0 ? null : str17, (i12 & 262144) != 0 ? null : str18, (i12 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 0 ? null : str19, (i12 & 1048576) != 0 ? null : str20, (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : str21, (i12 & 4194304) != 0 ? null : str22, (i12 & 8388608) != 0 ? null : str23, (i12 & 16777216) != 0 ? null : str24, (i12 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : str25, (i12 & 67108864) != 0 ? null : str26, (i12 & 134217728) != 0 ? null : str27, (i12 & 268435456) != 0 ? null : str28, (i12 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : str29, (i12 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : str30, (i12 & Integer.MIN_VALUE) != 0 ? null : str31, (i13 & 1) != 0 ? null : str32, (i13 & 2) != 0 ? null : str33, (i13 & 4) != 0 ? null : str34, (i13 & 8) != 0 ? false : z12, (i13 & 16) != 0 ? false : z13, (i13 & 32) == 0 ? z14 : false, (i13 & 64) != 0 ? null : str35, (i13 & 128) != 0 ? null : str36, (i13 & 256) != 0 ? null : str37, (i13 & 512) != 0 ? null : str38, (i13 & 1024) != 0 ? null : str39, (i13 & 2048) != 0 ? null : str40, (i13 & 4096) != 0 ? null : str41, (i13 & 8192) != 0 ? null : str42, (i13 & 16384) != 0 ? null : str43, (i13 & 32768) != 0 ? null : str44, (65536 & i13) != 0 ? null : str45, (i13 & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) != 0 ? null : str46, (i13 & 262144) != 0 ? null : str47, (i13 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 0 ? null : str48, (i13 & 1048576) != 0 ? null : str49, (i13 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : str50, (i13 & 4194304) != 0 ? null : str51, (i13 & 8388608) != 0 ? null : str52, (Map<String, String>) null);
    }
}
