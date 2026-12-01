package d80;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String A;

    @Nullable
    public String B;

    @Nullable
    public String C;
    public boolean D;
    public boolean E;

    @Nullable
    public Boolean F;

    @Nullable
    public AEFrontPaymentEngine a;

    @Nullable
    public String b;

    @Nullable
    public String c;

    @Nullable
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    @Nullable
    public MailingAddressView j;
    public boolean k;

    @Nullable
    public String l;
    public boolean m;
    public boolean n;
    public boolean o;

    @NotNull
    public final LinkedHashMap p = new LinkedHashMap();

    @NotNull
    public final JSONObject q = new JSONObject();

    @NotNull
    public final JSONObject r = new JSONObject();

    @Nullable
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;

    @Nullable
    public DialogData w;

    @Nullable
    public String x;

    @Nullable
    public String y;

    @Nullable
    public String z;

    @NotNull
    public final Map<String, Object> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "955577176") ? (Map) iSurgeon.surgeon$dispatch("955577176", new Object[]{this}) : this.r;
    }

    @Nullable
    public final String B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-419921172") ? (String) iSurgeon.surgeon$dispatch("-419921172", new Object[]{this}) : this.y;
    }

    @Nullable
    public final String C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2047658108") ? (String) iSurgeon.surgeon$dispatch("-2047658108", new Object[]{this}) : this.x;
    }

    public final boolean D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-663012180") ? ((Boolean) iSurgeon.surgeon$dispatch("-663012180", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1513054561") ? ((Boolean) iSurgeon.surgeon$dispatch("1513054561", new Object[]{this})).booleanValue() : this.t;
    }

    public final boolean F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-653394999") ? ((Boolean) iSurgeon.surgeon$dispatch("-653394999", new Object[]{this})).booleanValue() : this.i;
    }

    public final boolean G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2105816796") ? ((Boolean) iSurgeon.surgeon$dispatch("-2105816796", new Object[]{this})).booleanValue() : this.k;
    }

    public final boolean H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "600614737") ? ((Boolean) iSurgeon.surgeon$dispatch("600614737", new Object[]{this})).booleanValue() : this.E;
    }

    public final void I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-639749346")) {
            iSurgeon.surgeon$dispatch("-639749346", new Object[]{this});
            return;
        }
        this.a = null;
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = null;
        this.k = false;
        this.l = null;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p.clear();
        this.q.clear();
        this.s = null;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = null;
    }

    public final void J(@Nullable MailingAddressView mailingAddressView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221801998")) {
            iSurgeon.surgeon$dispatch("-1221801998", new Object[]{this, mailingAddressView});
        } else {
            this.j = mailingAddressView;
        }
    }

    public final void K(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815978604")) {
            iSurgeon.surgeon$dispatch("-1815978604", new Object[]{this, str});
        } else {
            this.s = str;
        }
    }

    public final void L(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943441767")) {
            iSurgeon.surgeon$dispatch("-943441767", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.e = z;
        }
    }

    public final void M(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124296540")) {
            iSurgeon.surgeon$dispatch("-2124296540", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.g = z;
        }
    }

    public final void N(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27641311")) {
            iSurgeon.surgeon$dispatch("27641311", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }

    public final void O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53676695")) {
            iSurgeon.surgeon$dispatch("-53676695", new Object[]{this, Boolean.TRUE});
        } else {
            this.m = true;
        }
    }

    public final void P(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320079969")) {
            iSurgeon.surgeon$dispatch("320079969", new Object[]{this, str});
        } else {
            this.C = str;
        }
    }

    public final void Q(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269712115")) {
            iSurgeon.surgeon$dispatch("1269712115", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.D = z;
        }
    }

    public final void R(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485544235")) {
            iSurgeon.surgeon$dispatch("-485544235", new Object[]{this, str});
        } else {
            this.z = str;
        }
    }

    public final void S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22293663")) {
            iSurgeon.surgeon$dispatch("22293663", new Object[]{this, Boolean.TRUE});
        } else {
            this.t = true;
        }
    }

    public final void T(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558834722")) {
            iSurgeon.surgeon$dispatch("-558834722", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }

    public final void U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660946432")) {
            iSurgeon.surgeon$dispatch("-1660946432", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }

    public final void V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149835139")) {
            iSurgeon.surgeon$dispatch("-149835139", new Object[]{this, Boolean.TRUE});
        } else {
            this.o = true;
        }
    }

    public final void W() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791726785")) {
            iSurgeon.surgeon$dispatch("1791726785", new Object[]{this, Boolean.TRUE});
        } else {
            this.n = true;
        }
    }

    public final void X(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685681262")) {
            iSurgeon.surgeon$dispatch("685681262", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void Y(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85281409")) {
            iSurgeon.surgeon$dispatch("-85281409", new Object[]{this, str});
        } else {
            this.A = str;
        }
    }

    public final void Z(@Nullable DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528633181")) {
            iSurgeon.surgeon$dispatch("-528633181", new Object[]{this, dialogData});
        } else {
            this.w = dialogData;
        }
    }

    @Nullable
    public final MailingAddressView a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182641666") ? (MailingAddressView) iSurgeon.surgeon$dispatch("-1182641666", new Object[]{this}) : this.j;
    }

    public final void a0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582002780")) {
            iSurgeon.surgeon$dispatch("1582002780", new Object[]{this, str});
        } else {
            this.B = str;
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1729700490") ? (String) iSurgeon.surgeon$dispatch("1729700490", new Object[]{this}) : this.s;
    }

    public final void b0(@Nullable AEFrontPaymentEngine aEFrontPaymentEngine) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471447759")) {
            iSurgeon.surgeon$dispatch("-471447759", new Object[]{this, aEFrontPaymentEngine});
        } else {
            this.a = aEFrontPaymentEngine;
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319720045") ? ((Boolean) iSurgeon.surgeon$dispatch("-1319720045", new Object[]{this})).booleanValue() : this.e;
    }

    public final void c0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826163929")) {
            iSurgeon.surgeon$dispatch("-1826163929", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.i = z;
        }
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1875377289") ? (String) iSurgeon.surgeon$dispatch("-1875377289", new Object[]{this}) : this.b;
    }

    public final void d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310130679")) {
            iSurgeon.surgeon$dispatch("-1310130679", new Object[]{this, Boolean.TRUE});
        } else {
            this.u = true;
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "566466651") ? ((Boolean) iSurgeon.surgeon$dispatch("566466651", new Object[]{this})).booleanValue() : this.m;
    }

    public final void e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093673570")) {
            iSurgeon.surgeon$dispatch("-1093673570", new Object[]{this, Boolean.TRUE});
        } else {
            this.v = true;
        }
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573855945")) {
            return (String) iSurgeon.surgeon$dispatch("-1573855945", new Object[]{this});
        }
        return null;
    }

    public final void f0(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770716122")) {
            iSurgeon.surgeon$dispatch("-770716122", new Object[]{this, bool});
        } else {
            this.F = bool;
        }
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1841837597") ? (String) iSurgeon.surgeon$dispatch("1841837597", new Object[]{this}) : this.C;
    }

    public final void g0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786319044")) {
            iSurgeon.surgeon$dispatch("-786319044", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.k = z;
        }
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830064633") ? ((Boolean) iSurgeon.surgeon$dispatch("1830064633", new Object[]{this})).booleanValue() : this.D;
    }

    public final void h0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509309722")) {
            iSurgeon.surgeon$dispatch("-509309722", new Object[]{this, str});
        } else {
            this.l = str;
        }
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-24753471") ? (String) iSurgeon.surgeon$dispatch("-24753471", new Object[]{this}) : this.z;
    }

    public final void i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "78919632")) {
            iSurgeon.surgeon$dispatch("78919632", new Object[]{this, Boolean.TRUE});
        } else {
            this.f = true;
        }
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-381281896") ? (String) iSurgeon.surgeon$dispatch("-381281896", new Object[]{this}) : this.c;
    }

    public final void j0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060838575")) {
            iSurgeon.surgeon$dispatch("2060838575", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.E = z;
        }
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181337932") ? ((Boolean) iSurgeon.surgeon$dispatch("1181337932", new Object[]{this})).booleanValue() : this.h;
    }

    public final void k0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381497714")) {
            iSurgeon.surgeon$dispatch("1381497714", new Object[]{this, str});
        } else {
            this.y = str;
        }
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "647962159") ? ((Boolean) iSurgeon.surgeon$dispatch("647962159", new Object[]{this})).booleanValue() : this.o;
    }

    public final void l0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4797402")) {
            iSurgeon.surgeon$dispatch("4797402", new Object[]{this, str});
        } else {
            this.x = str;
        }
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "877072491") ? ((Boolean) iSurgeon.surgeon$dispatch("877072491", new Object[]{this})).booleanValue() : this.n;
    }

    @Nullable
    public final JSONObject n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521382545")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1521382545", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final Map<String, String> o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1047258490") ? (Map) iSurgeon.surgeon$dispatch("-1047258490", new Object[]{this}) : this.p;
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-194696440") ? (String) iSurgeon.surgeon$dispatch("-194696440", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1274572095") ? (String) iSurgeon.surgeon$dispatch("1274572095", new Object[]{this}) : this.A;
    }

    @Nullable
    public final DialogData r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "452085539") ? (DialogData) iSurgeon.surgeon$dispatch("452085539", new Object[]{this}) : this.w;
    }

    @Nullable
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-589317286") ? (String) iSurgeon.surgeon$dispatch("-589317286", new Object[]{this}) : this.B;
    }

    @NotNull
    public final Map<String, Object> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1228081949") ? (Map) iSurgeon.surgeon$dispatch("-1228081949", new Object[]{this}) : this.q;
    }

    @Nullable
    public final AEFrontPaymentEngine u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-373489991") ? (AEFrontPaymentEngine) iSurgeon.surgeon$dispatch("-373489991", new Object[]{this}) : this.a;
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "620794403") ? ((Boolean) iSurgeon.surgeon$dispatch("620794403", new Object[]{this})).booleanValue() : this.u;
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "76063110") ? ((Boolean) iSurgeon.surgeon$dispatch("76063110", new Object[]{this})).booleanValue() : this.v;
    }

    @Nullable
    public final Boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "357173520") ? (Boolean) iSurgeon.surgeon$dispatch("357173520", new Object[]{this}) : this.F;
    }

    @Nullable
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2057984760") ? (String) iSurgeon.surgeon$dispatch("2057984760", new Object[]{this}) : this.l;
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1447096444") ? ((Boolean) iSurgeon.surgeon$dispatch("1447096444", new Object[]{this})).booleanValue() : this.f;
    }
}
