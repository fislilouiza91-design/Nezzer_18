package x40;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Boolean A;

    @Nullable
    public static Boolean B;

    @Nullable
    public static Boolean C;
    public static int D;

    @NotNull
    public static final String F;

    @NotNull
    public static String G;

    @NotNull
    public static final String H;

    @NotNull
    public static final String I;

    @NotNull
    public static final String J;
    public static boolean K;
    public static final int L;
    public static int M;

    @NotNull
    public static String N;
    public static boolean O;
    public static boolean P;
    public static boolean Q;

    @Nullable
    public static Boolean R;
    public static boolean S;
    public static final boolean T;
    public static final boolean U;
    public static final boolean V;
    public static boolean W;
    public static boolean X;
    public static boolean Y;
    public static boolean Z;
    public static boolean a0;

    @Nullable
    public static Boolean b0;
    public static boolean c0;
    public static boolean d;
    public static boolean d0;
    public static boolean e;
    public static boolean e0;
    public static boolean f;
    public static boolean f0;
    public static boolean g;
    public static boolean g0;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;
    public static boolean r;
    public static boolean s;

    @Nullable
    public static Boolean t;
    public static boolean u;
    public static boolean w;

    @Nullable
    public static Boolean x;

    @Nullable
    public static Boolean y;

    @Nullable
    public static Boolean z;

    @NotNull
    public static final e a = new e();
    public static final boolean b = Log.isLoggable("isLowDevice", 2);
    public static final boolean c = Log.isLoggable("optLowDevice", 2);
    public static final boolean m = true;
    public static boolean v = true;

    @Nullable
    public static String E = InitSecurityBridge.BLANK_STRING;

    static {
        r.i(new String[]{"BR", "US"});
        F = "home_flag_first_install_open";
        G = InitSecurityBridge.BLANK_STRING;
        H = InitSecurityBridge.BLANK_STRING;
        I = InitSecurityBridge.BLANK_STRING;
        J = InitSecurityBridge.BLANK_STRING;
        L = -1;
        N = InitSecurityBridge.BLANK_STRING;
        T = Log.isLoggable("enableKeepSnapShot", 2);
        U = Log.isLoggable("localDisableScreenShot", 2);
        V = true;
    }

    public final boolean A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424482293")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1424482293", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("unifyAdapter", 2) || c) {
            return true;
        }
        return e0;
    }

    public final void A0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493727600")) {
            iSurgeon.surgeon$dispatch("-1493727600", new Object[]{this, Boolean.TRUE});
        } else {
            s = true;
        }
    }

    @NotNull
    public final String B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427056499") ? (String) iSurgeon.surgeon$dispatch("-1427056499", new Object[]{this}) : N;
    }

    public final void B0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734187148")) {
            iSurgeon.surgeon$dispatch("1734187148", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            g0 = z2;
        }
    }

    public final boolean C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "203995638") ? ((Boolean) iSurgeon.surgeon$dispatch("203995638", new Object[]{this})).booleanValue() : V;
    }

    public final void C0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843791200")) {
            iSurgeon.surgeon$dispatch("843791200", new Object[]{this, Boolean.valueOf(z2)});
        }
    }

    public final boolean D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-92650682") ? ((Boolean) iSurgeon.surgeon$dispatch("-92650682", new Object[]{this})).booleanValue() : U;
    }

    public final void D0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409728443")) {
            iSurgeon.surgeon$dispatch("-1409728443", new Object[]{this, Boolean.TRUE});
        } else {
            g = true;
        }
    }

    public final boolean E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37046124")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-37046124", new Object[]{this})).booleanValue();
        }
        return Log.isLoggable("asyncMultiTab", 2) || c;
    }

    public final void E0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830269065")) {
            iSurgeon.surgeon$dispatch("-1830269065", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            w = z2;
        }
    }

    @NotNull
    public final String F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1674995256") ? (String) iSurgeon.surgeon$dispatch("-1674995256", new Object[]{this}) : H;
    }

    public final void F0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279116744")) {
            iSurgeon.surgeon$dispatch("1279116744", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            d0 = z2;
        }
    }

    @NotNull
    public final String G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1294879915") ? (String) iSurgeon.surgeon$dispatch("1294879915", new Object[]{this}) : G;
    }

    public final void G0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896355698")) {
            iSurgeon.surgeon$dispatch("-896355698", new Object[]{this, Boolean.FALSE});
        }
    }

    @Nullable
    public final String H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-929862376") ? (String) iSurgeon.surgeon$dispatch("-929862376", new Object[]{this}) : E;
    }

    public final void H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066461377")) {
            iSurgeon.surgeon$dispatch("1066461377", new Object[]{this, Boolean.TRUE});
        } else {
            k = true;
        }
    }

    @Nullable
    public final Boolean I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1968919671") ? (Boolean) iSurgeon.surgeon$dispatch("-1968919671", new Object[]{this}) : t;
    }

    public final void I0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949344386")) {
            iSurgeon.surgeon$dispatch("-1949344386", new Object[]{this, Boolean.TRUE});
        } else {
            Z = true;
        }
    }

    @Nullable
    public final Boolean J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-193681619") ? (Boolean) iSurgeon.surgeon$dispatch("-193681619", new Object[]{this}) : R;
    }

    public final void J0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165010974")) {
            iSurgeon.surgeon$dispatch("1165010974", new Object[]{this, Boolean.TRUE});
        } else {
            f = true;
        }
    }

    public final int K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1177542042") ? ((Integer) iSurgeon.surgeon$dispatch("-1177542042", new Object[]{this})).intValue() : D;
    }

    public final void K0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345684418")) {
            iSurgeon.surgeon$dispatch("345684418", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            c0 = z2;
        }
    }

    public final boolean L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562490093") ? ((Boolean) iSurgeon.surgeon$dispatch("-562490093", new Object[]{this})).booleanValue() : o;
    }

    public final void L0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057775290")) {
            iSurgeon.surgeon$dispatch("-1057775290", new Object[]{this, Boolean.TRUE});
        } else {
            Y = true;
        }
    }

    public final boolean M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1299789943") ? ((Boolean) iSurgeon.surgeon$dispatch("-1299789943", new Object[]{this})).booleanValue() : n;
    }

    public final void M0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319485535")) {
            iSurgeon.surgeon$dispatch("319485535", new Object[]{this, Boolean.TRUE});
        } else {
            l = true;
        }
    }

    public final boolean N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1020773110") ? ((Boolean) iSurgeon.surgeon$dispatch("-1020773110", new Object[]{this})).booleanValue() : p;
    }

    public final void N0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131126365")) {
            iSurgeon.surgeon$dispatch("-1131126365", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            v = z2;
        }
    }

    public final boolean O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "801553227") ? ((Boolean) iSurgeon.surgeon$dispatch("801553227", new Object[]{this})).booleanValue() : r;
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682672180")) {
            iSurgeon.surgeon$dispatch("-682672180", new Object[]{this, Boolean.FALSE});
        }
    }

    public final boolean P() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555342513")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-555342513", new Object[]{this})).booleanValue();
        }
        return b || a41.a.b.d() >= c.a.c("downgradeDeviceLevel", 3);
    }

    public final void P0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037234722")) {
            iSurgeon.surgeon$dispatch("-2037234722", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            S = z2;
        }
    }

    public final boolean Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1294710992") ? ((Boolean) iSurgeon.surgeon$dispatch("1294710992", new Object[]{this})).booleanValue() : c.a.i("enableBottomBarGifLazySwitch", false);
    }

    public final void Q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861151116")) {
            iSurgeon.surgeon$dispatch("-861151116", new Object[]{this, Boolean.TRUE});
        }
    }

    public final boolean R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017404274")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1017404274", new Object[]{this})).booleanValue();
        }
        if (z == null) {
            z = Log.isLoggable("HomeCDNCacheOpt", 2) ? Boolean.TRUE : Boolean.valueOf(c.a.i("enableCDNCacheOpt", true));
        }
        Boolean bool = z;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void R0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43279037")) {
            iSurgeon.surgeon$dispatch("43279037", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            f0 = z2;
        }
    }

    public final boolean S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822045296")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-822045296", new Object[]{this})).booleanValue();
        }
        if (B == null) {
            B = Boolean.valueOf(c.a.i("enableCacheDBV2", true));
        }
        Boolean bool = B;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void S0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073438943")) {
            iSurgeon.surgeon$dispatch("-1073438943", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            e0 = z2;
        }
    }

    public final boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27843261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-27843261", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("cacheFlowLazy", 2)) {
            return true;
        }
        return c.a.i("enableCacheFlowOptV2", false);
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055686722")) {
            iSurgeon.surgeon$dispatch("1055686722", new Object[]{this, Boolean.TRUE});
        }
    }

    public final boolean U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426152220") ? ((Boolean) iSurgeon.surgeon$dispatch("426152220", new Object[]{this})).booleanValue() : u;
    }

    public final void U0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040683913")) {
            iSurgeon.surgeon$dispatch("1040683913", new Object[]{this, str});
        } else {
            N = str;
        }
    }

    public final boolean V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1169983694") ? ((Boolean) iSurgeon.surgeon$dispatch("1169983694", new Object[]{this})).booleanValue() : e;
    }

    public final void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448218963")) {
            iSurgeon.surgeon$dispatch("448218963", new Object[]{this, Boolean.FALSE});
        }
    }

    public final boolean W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-42806109") ? ((Boolean) iSurgeon.surgeon$dispatch("-42806109", new Object[]{this})).booleanValue() : m;
    }

    public final void W0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21323823")) {
            iSurgeon.surgeon$dispatch("21323823", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            d = z2;
        }
    }

    public final boolean X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-769023308") ? ((Boolean) iSurgeon.surgeon$dispatch("-769023308", new Object[]{this})).booleanValue() : s;
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464359484")) {
            iSurgeon.surgeon$dispatch("464359484", new Object[]{this, Boolean.TRUE});
        } else {
            K = true;
        }
    }

    public final boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1690361") ? ((Boolean) iSurgeon.surgeon$dispatch("-1690361", new Object[]{this})).booleanValue() : g;
    }

    public final void Y0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630910801")) {
            iSurgeon.surgeon$dispatch("1630910801", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            a0 = z2;
        }
    }

    public final boolean Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "701737640")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("701737640", new Object[]{this})).booleanValue();
        }
        if (y == null) {
            y = Log.isLoggable("HomeNetSceneOpt", 2) ? Boolean.TRUE : Boolean.valueOf(c.a.i("enableNetSceneOptV2", true));
        }
        Boolean bool = y;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440991745")) {
            iSurgeon.surgeon$dispatch("440991745", new Object[]{this, Boolean.TRUE});
        } else {
            i = true;
        }
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072237769")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1072237769", new Object[]{this})).booleanValue();
        }
        if (b0 == null) {
            b0 = Boolean.valueOf(c.a.i("disableImagePreload", false));
        }
        return i.a(b0, Boolean.TRUE);
    }

    public final boolean a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1147918") ? ((Boolean) iSurgeon.surgeon$dispatch("1147918", new Object[]{this})).booleanValue() : f;
    }

    public final void a1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623311725")) {
            iSurgeon.surgeon$dispatch("-623311725", new Object[]{this, str});
        } else {
            G = str;
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229534891")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1229534891", new Object[]{this})).booleanValue();
        }
        if (A == null) {
            A = Boolean.valueOf(c.a.i("disableWhiteTrack", false));
        }
        Boolean bool = A;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346796034")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("346796034", new Object[]{this})).booleanValue();
        }
        if (x == null) {
            x = Log.isLoggable("HomeRequestOpt", 2) ? Boolean.TRUE : Boolean.valueOf(c.a.i("enableRequestOpt", true));
        }
        Boolean bool = x;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void b1(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237198664")) {
            iSurgeon.surgeon$dispatch("-237198664", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            P = z2;
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138060811")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1138060811", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174240825")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1174240825", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void c1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923411362")) {
            iSurgeon.surgeon$dispatch("-1923411362", new Object[]{this, str});
        } else {
            E = str;
        }
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1601570521") ? (String) iSurgeon.surgeon$dispatch("1601570521", new Object[]{this}) : J;
    }

    public final boolean d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584560931") ? ((Boolean) iSurgeon.surgeon$dispatch("-1584560931", new Object[]{this})).booleanValue() : d;
    }

    public final void d1(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2047950539")) {
            iSurgeon.surgeon$dispatch("-2047950539", new Object[]{this, bool});
        } else {
            t = bool;
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420432700")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-420432700", new Object[]{this})).booleanValue();
        }
        return Log.isLoggable("splashOpt", 2) || c;
    }

    public final boolean e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "646487856") ? ((Boolean) iSurgeon.surgeon$dispatch("646487856", new Object[]{this})).booleanValue() : K;
    }

    public final void e1(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720357615")) {
            iSurgeon.surgeon$dispatch("-1720357615", new Object[]{this, bool});
        } else {
            R = bool;
        }
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518077790") ? ((Integer) iSurgeon.surgeon$dispatch("-1518077790", new Object[]{this})).intValue() : M;
    }

    public final boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "232791763") ? ((Boolean) iSurgeon.surgeon$dispatch("232791763", new Object[]{this})).booleanValue() : a0;
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675310035")) {
            iSurgeon.surgeon$dispatch("-1675310035", new Object[]{this, Boolean.TRUE});
        } else {
            W = true;
        }
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1793322888") ? ((Integer) iSurgeon.surgeon$dispatch("-1793322888", new Object[]{this})).intValue() : L;
    }

    public final boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-912284998")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-912284998", new Object[]{this})).booleanValue();
        }
        if (C == null) {
            ib0.a aVarC = ib0.a.c();
            String str = F;
            Boolean boolValueOf = Boolean.valueOf(aVarC.a(str, true));
            C = boolValueOf;
            if (i.a(boolValueOf, Boolean.TRUE)) {
                ib0.a.c().u(str, false);
            }
        }
        Boolean bool = C;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void g1(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379196004")) {
            iSurgeon.surgeon$dispatch("379196004", new Object[]{this, Integer.valueOf(i2)});
        } else {
            D = i2;
        }
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1104885833") ? (String) iSurgeon.surgeon$dispatch("-1104885833", new Object[]{this}) : I;
    }

    public final boolean h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904202293") ? ((Boolean) iSurgeon.surgeon$dispatch("-904202293", new Object[]{this})).booleanValue() : i;
    }

    public final void h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523151927")) {
            iSurgeon.surgeon$dispatch("523151927", new Object[]{this, Boolean.TRUE});
        } else {
            Q = true;
        }
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1019909400") ? ((Boolean) iSurgeon.surgeon$dispatch("-1019909400", new Object[]{this})).booleanValue() : X;
    }

    public final boolean i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "630929204") ? ((Boolean) iSurgeon.surgeon$dispatch("630929204", new Object[]{this})).booleanValue() : P;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1281163510") ? ((Boolean) iSurgeon.surgeon$dispatch("-1281163510", new Object[]{this})).booleanValue() : j;
    }

    public final boolean j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1544403026") ? ((Boolean) iSurgeon.surgeon$dispatch("-1544403026", new Object[]{this})).booleanValue() : c.a.i("skipSPFirstScreenLimit", false);
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-966799173") ? ((Boolean) iSurgeon.surgeon$dispatch("-966799173", new Object[]{this})).booleanValue() : h;
    }

    public final boolean k0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453758071") ? ((Boolean) iSurgeon.surgeon$dispatch("1453758071", new Object[]{this})).booleanValue() : W;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1455949353") ? ((Boolean) iSurgeon.surgeon$dispatch("-1455949353", new Object[]{this})).booleanValue() : q;
    }

    public final boolean l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740454699") ? ((Boolean) iSurgeon.surgeon$dispatch("-1740454699", new Object[]{this})).booleanValue() : Q;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-467280031") ? ((Boolean) iSurgeon.surgeon$dispatch("-467280031", new Object[]{this})).booleanValue() : O;
    }

    public final void m0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675665647")) {
            iSurgeon.surgeon$dispatch("-1675665647", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            o = z2;
        }
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-992836771") ? ((Boolean) iSurgeon.surgeon$dispatch("-992836771", new Object[]{this})).booleanValue() : T;
    }

    public final void n0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987699621")) {
            iSurgeon.surgeon$dispatch("-987699621", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            n = z2;
        }
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190106944")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("190106944", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("asyncLoadImage", 2) || c) {
            return true;
        }
        return g0;
    }

    public final void o0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1297430010")) {
            iSurgeon.surgeon$dispatch("1297430010", new Object[]{this, Boolean.TRUE});
        } else {
            p = true;
        }
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490916341")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1490916341", new Object[]{this})).booleanValue();
        }
        return w || Log.isLoggable("optHomeTabLayout", 2);
    }

    public final void p0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313085313")) {
            iSurgeon.surgeon$dispatch("313085313", new Object[]{this, Boolean.TRUE});
        } else {
            r = true;
        }
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414321276")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-414321276", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("asyncNavi", 2) || c) {
            return true;
        }
        return d0;
    }

    public final void q0(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250060736")) {
            iSurgeon.surgeon$dispatch("-250060736", new Object[]{this, Integer.valueOf(i2)});
        } else {
            M = i2;
        }
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786627178")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1786627178", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938511588")) {
            iSurgeon.surgeon$dispatch("1938511588", new Object[]{this, Boolean.TRUE});
        } else {
            X = true;
        }
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752704509") ? ((Boolean) iSurgeon.surgeon$dispatch("-1752704509", new Object[]{this})).booleanValue() : k;
    }

    public final void s0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218025830")) {
            iSurgeon.surgeon$dispatch("-218025830", new Object[]{this, Boolean.TRUE});
        } else {
            j = true;
        }
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1418778126") ? ((Boolean) iSurgeon.surgeon$dispatch("1418778126", new Object[]{this})).booleanValue() : Z;
    }

    public final void t0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937334025")) {
            iSurgeon.surgeon$dispatch("937334025", new Object[]{this, Boolean.TRUE});
        } else {
            h = true;
        }
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650707018")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("650707018", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("PreFragment", 2) || c) {
            return true;
        }
        return c0;
    }

    public final void u0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830334306")) {
            iSurgeon.surgeon$dispatch("830334306", new Object[]{this, Boolean.TRUE});
        }
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1749870522") ? ((Boolean) iSurgeon.surgeon$dispatch("-1749870522", new Object[]{this})).booleanValue() : Y;
    }

    public final void v0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837541741")) {
            iSurgeon.surgeon$dispatch("1837541741", new Object[]{this, Boolean.TRUE});
        } else {
            q = true;
        }
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420586405") ? ((Boolean) iSurgeon.surgeon$dispatch("1420586405", new Object[]{this})).booleanValue() : l;
    }

    public final void w0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84473868")) {
            iSurgeon.surgeon$dispatch("-84473868", new Object[]{this, Boolean.TRUE});
        }
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682812641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1682812641", new Object[]{this})).booleanValue();
        }
        return v || Log.isLoggable("isEnableSearchSP", 2);
    }

    public final void x0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455242448")) {
            iSurgeon.surgeon$dispatch("1455242448", new Object[]{this, Boolean.TRUE});
        } else {
            u = true;
        }
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-118898002") ? ((Boolean) iSurgeon.surgeon$dispatch("-118898002", new Object[]{this})).booleanValue() : S;
    }

    public final void y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150472098")) {
            iSurgeon.surgeon$dispatch("-1150472098", new Object[]{this, Boolean.TRUE});
        } else {
            e = true;
        }
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1919590673")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1919590673", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("terBindTab", 2) || c) {
            return true;
        }
        return f0;
    }

    public final void z0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348700195")) {
            iSurgeon.surgeon$dispatch("1348700195", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            O = z2;
        }
    }
}
