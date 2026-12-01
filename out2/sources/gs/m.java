package gs;

import anet.channel.status.NetworkStatusHelper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final double a;
    public final double b;
    public final int c;
    public final int d;
    public int g;
    public long h;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;

    @NotNull
    public String e = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String f = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String i = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String j = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String p = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String q = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String r = InitSecurityBridge.BLANK_STRING;

    public m(double d, double d2, int i, int i2) {
        this.a = d;
        this.b = d2;
        this.c = i;
        this.d = i2;
    }

    public final void a() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730992451")) {
            iSurgeon.surgeon$dispatch("-1730992451", new Object[]{this});
            return;
        }
        com.aliexpress.adc.sre.white.g gVarV = WhiteDetectConfig.d.V(this.e);
        if (gVarV == null || (strA = gVarV.a()) == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        this.f = strA;
        this.n = gVarV != null ? gVarV.c() : 0;
        this.o = gVarV != null ? gVarV.b() : 0;
        try {
            NetWorkStatus netWorkStatus = NetWorkStatus.a;
            this.p = nr.b.b(netWorkStatus.h());
            this.q = nr.b.b(NetworkStatusHelper.d());
            this.r = nr.b.a(Double.valueOf(netWorkStatus.e()));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-903041088") ? (String) iSurgeon.surgeon$dispatch("-903041088", new Object[]{this}) : this.p;
    }

    public final double c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660641276") ? ((Double) iSurgeon.surgeon$dispatch("-660641276", new Object[]{this})).doubleValue() : this.b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552320174") ? (String) iSurgeon.surgeon$dispatch("-1552320174", new Object[]{this}) : this.j;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2069023367") ? ((Long) iSurgeon.surgeon$dispatch("2069023367", new Object[]{this})).longValue() : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497725870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-497725870", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Double.compare(this.a, mVar.a) == 0 && Double.compare(this.b, mVar.b) == 0 && this.c == mVar.c && this.d == mVar.d;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-821819814") ? (String) iSurgeon.surgeon$dispatch("-821819814", new Object[]{this}) : this.i;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1356824089") ? ((Integer) iSurgeon.surgeon$dispatch("1356824089", new Object[]{this})).intValue() : this.g;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1510807883") ? (String) iSurgeon.surgeon$dispatch("1510807883", new Object[]{this}) : this.q;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961089527")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1961089527", new Object[]{this})).intValue();
        }
        long jDoubleToLongBits = Double.doubleToLongBits(this.a);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.b);
        return ((((i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + this.c) * 31) + this.d;
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313947002") ? (String) iSurgeon.surgeon$dispatch("1313947002", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1926419533") ? (String) iSurgeon.surgeon$dispatch("1926419533", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-633928123") ? (String) iSurgeon.surgeon$dispatch("-633928123", new Object[]{this}) : this.r;
    }

    public final double l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1109500618") ? ((Double) iSurgeon.surgeon$dispatch("1109500618", new Object[]{this})).doubleValue() : this.a;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "185341264") ? ((Integer) iSurgeon.surgeon$dispatch("185341264", new Object[]{this})).intValue() : this.k;
    }

    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117930223") ? ((Integer) iSurgeon.surgeon$dispatch("-117930223", new Object[]{this})).intValue() : this.m;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1939891613") ? ((Integer) iSurgeon.surgeon$dispatch("1939891613", new Object[]{this})).intValue() : this.l;
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "796961116") ? ((Boolean) iSurgeon.surgeon$dispatch("796961116", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.f, "Cart");
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020903613") ? ((Boolean) iSurgeon.surgeon$dispatch("2020903613", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.f, "Home");
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498600629")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1498600629", new Object[]{this})).booleanValue();
        }
        return this.a >= ((double) this.n) && this.b >= ((double) this.o);
    }

    public final void s(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5608140")) {
            iSurgeon.surgeon$dispatch("5608140", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.j = str;
        }
    }

    public final void t(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224907107")) {
            iSurgeon.surgeon$dispatch("-1224907107", new Object[]{this, Long.valueOf(j)});
        } else {
            this.h = j;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1432923877")) {
            return (String) iSurgeon.surgeon$dispatch("-1432923877", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("WhiteScreenDetectResult(topElementRate=");
        sb.append(this.a);
        sb.append(", bottomElementRate=");
        sb.append(this.b);
        sb.append(", topElementCount=");
        sb.append(this.c);
        sb.append(", bottomElementCount=");
        return android.taobao.windvane.webview.c.a(sb, this.d, ')');
    }

    public final void u(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816493884")) {
            iSurgeon.surgeon$dispatch("-1816493884", new Object[]{this, str});
        } else {
            this.i = str;
        }
    }

    public final void v(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061337257")) {
            iSurgeon.surgeon$dispatch("2061337257", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.g = i;
        }
    }

    public final void w(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015766985")) {
            iSurgeon.surgeon$dispatch("2015766985", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.e = str;
        }
    }

    public final void x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308114606")) {
            iSurgeon.surgeon$dispatch("-308114606", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.k = i;
        }
    }

    public final void y(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119596111")) {
            iSurgeon.surgeon$dispatch("-1119596111", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.m = i;
        }
    }

    public final void z(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751628635")) {
            iSurgeon.surgeon$dispatch("-1751628635", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.l = i;
        }
    }
}
