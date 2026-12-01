package gs;

import anet.channel.status.NetworkStatusHelper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f53920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f53921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53923d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f53926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f53927h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f53930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f53931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f53932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f53933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f53934o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public String f53924e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public String f53925f = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public String f53928i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public String f53929j = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public String f53935p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public String f53936q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public String f53937r = "";

    public m(double d12, double d13, int i12, int i13) {
        this.f53920a = d12;
        this.f53921b = d13;
        this.f53922c = i12;
        this.f53923d = i13;
    }

    public final void a() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730992451")) {
            iSurgeon.surgeon$dispatch("-1730992451", new Object[]{this});
            return;
        }
        com.aliexpress.adc.sre.white.g gVarV = WhiteDetectConfig.f15717d.V(this.f53924e);
        if (gVarV == null || (strA = gVarV.a()) == null) {
            strA = "";
        }
        this.f53925f = strA;
        this.f53933n = gVarV != null ? gVarV.c() : 0;
        this.f53934o = gVarV != null ? gVarV.b() : 0;
        try {
            NetWorkStatus netWorkStatus = NetWorkStatus.f15711a;
            this.f53935p = nr.b.b(netWorkStatus.h());
            this.f53936q = nr.b.b(NetworkStatusHelper.d());
            this.f53937r = nr.b.a(Double.valueOf(netWorkStatus.e()));
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-903041088") ? (String) iSurgeon.surgeon$dispatch("-903041088", new Object[]{this}) : this.f53935p;
    }

    public final double c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660641276") ? ((Double) iSurgeon.surgeon$dispatch("-660641276", new Object[]{this})).doubleValue() : this.f53921b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552320174") ? (String) iSurgeon.surgeon$dispatch("-1552320174", new Object[]{this}) : this.f53929j;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2069023367") ? ((Long) iSurgeon.surgeon$dispatch("2069023367", new Object[]{this})).longValue() : this.f53927h;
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
        return Double.compare(this.f53920a, mVar.f53920a) == 0 && Double.compare(this.f53921b, mVar.f53921b) == 0 && this.f53922c == mVar.f53922c && this.f53923d == mVar.f53923d;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-821819814") ? (String) iSurgeon.surgeon$dispatch("-821819814", new Object[]{this}) : this.f53928i;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1356824089") ? ((Integer) iSurgeon.surgeon$dispatch("1356824089", new Object[]{this})).intValue() : this.f53926g;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1510807883") ? (String) iSurgeon.surgeon$dispatch("1510807883", new Object[]{this}) : this.f53936q;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961089527")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1961089527", new Object[]{this})).intValue();
        }
        long jDoubleToLongBits = Double.doubleToLongBits(this.f53920a);
        int i12 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f53921b);
        return ((((i12 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + this.f53922c) * 31) + this.f53923d;
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313947002") ? (String) iSurgeon.surgeon$dispatch("1313947002", new Object[]{this}) : this.f53925f;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1926419533") ? (String) iSurgeon.surgeon$dispatch("1926419533", new Object[]{this}) : this.f53924e;
    }

    @NotNull
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-633928123") ? (String) iSurgeon.surgeon$dispatch("-633928123", new Object[]{this}) : this.f53937r;
    }

    public final double l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1109500618") ? ((Double) iSurgeon.surgeon$dispatch("1109500618", new Object[]{this})).doubleValue() : this.f53920a;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "185341264") ? ((Integer) iSurgeon.surgeon$dispatch("185341264", new Object[]{this})).intValue() : this.f53930k;
    }

    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117930223") ? ((Integer) iSurgeon.surgeon$dispatch("-117930223", new Object[]{this})).intValue() : this.f53932m;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1939891613") ? ((Integer) iSurgeon.surgeon$dispatch("1939891613", new Object[]{this})).intValue() : this.f53931l;
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "796961116") ? ((Boolean) iSurgeon.surgeon$dispatch("796961116", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.f53925f, "Cart");
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020903613") ? ((Boolean) iSurgeon.surgeon$dispatch("2020903613", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.f53925f, "Home");
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498600629")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1498600629", new Object[]{this})).booleanValue();
        }
        return this.f53920a >= ((double) this.f53933n) && this.f53921b >= ((double) this.f53934o);
    }

    public final void s(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5608140")) {
            iSurgeon.surgeon$dispatch("5608140", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.f53929j = str;
        }
    }

    public final void t(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224907107")) {
            iSurgeon.surgeon$dispatch("-1224907107", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53927h = j12;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1432923877")) {
            return (String) iSurgeon.surgeon$dispatch("-1432923877", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("WhiteScreenDetectResult(topElementRate=");
        sb2.append(this.f53920a);
        sb2.append(", bottomElementRate=");
        sb2.append(this.f53921b);
        sb2.append(", topElementCount=");
        sb2.append(this.f53922c);
        sb2.append(", bottomElementCount=");
        return android.taobao.windvane.webview.c.a(sb2, this.f53923d, ')');
    }

    public final void u(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816493884")) {
            iSurgeon.surgeon$dispatch("-1816493884", new Object[]{this, str});
        } else {
            this.f53928i = str;
        }
    }

    public final void v(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061337257")) {
            iSurgeon.surgeon$dispatch("2061337257", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f53926g = i12;
        }
    }

    public final void w(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015766985")) {
            iSurgeon.surgeon$dispatch("2015766985", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.f53924e = str;
        }
    }

    public final void x(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308114606")) {
            iSurgeon.surgeon$dispatch("-308114606", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f53930k = i12;
        }
    }

    public final void y(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119596111")) {
            iSurgeon.surgeon$dispatch("-1119596111", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f53932m = i12;
        }
    }

    public final void z(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751628635")) {
            iSurgeon.surgeon$dispatch("-1751628635", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f53931l = i12;
        }
    }
}
