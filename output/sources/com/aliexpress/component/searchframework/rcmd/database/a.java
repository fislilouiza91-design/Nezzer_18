package com.aliexpress.component.searchframework.rcmd.database;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final C0227a f26911w = new C0227a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f26912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26913b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f26921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26923l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public String f26926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public String f26927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f26929r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f26931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f26932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f26933v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f26914c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public String f26915d = "Page_Home";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26924m = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f26930s = System.currentTimeMillis();

    /* JADX INFO: renamed from: com.aliexpress.component.searchframework.rcmd.database.a$a, reason: collision with other inner class name */
    public static final class C0227a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a(@NotNull a origin) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2144125301")) {
                return (a) iSurgeon.surgeon$dispatch("-2144125301", new Object[]{this, origin});
            }
            i.f(origin, "origin");
            a aVar = new a();
            aVar.O(origin.s());
            aVar.A(origin.e());
            aVar.M(origin.q());
            aVar.E(origin.i());
            aVar.D(origin.h());
            aVar.z(origin.d());
            aVar.y(origin.c());
            aVar.I(origin.m());
            aVar.C(origin.g());
            aVar.B(origin.f());
            aVar.K(origin.o());
            aVar.G(origin.k());
            aVar.J(origin.n());
            aVar.x(origin.b());
            aVar.R(origin.v());
            aVar.H(origin.l());
            aVar.F(origin.j());
            aVar.P(origin.t());
            aVar.w(origin.a());
            aVar.Q(origin.u());
            aVar.L(origin.p());
            aVar.N(origin.r());
            return aVar;
        }
    }

    public final void A(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026516603")) {
            iSurgeon.surgeon$dispatch("1026516603", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26913b = z12;
        }
    }

    public final void B(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733374287")) {
            iSurgeon.surgeon$dispatch("1733374287", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26923l = z12;
        }
    }

    public final void C(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460016767")) {
            iSurgeon.surgeon$dispatch("-1460016767", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26922k = z12;
        }
    }

    public final void D(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643628876")) {
            iSurgeon.surgeon$dispatch("643628876", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26917f = z12;
        }
    }

    public final void E(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588722366")) {
            iSurgeon.surgeon$dispatch("1588722366", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26916e = z12;
        }
    }

    public final void F(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960153290")) {
            iSurgeon.surgeon$dispatch("-960153290", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f26933v = j12;
        }
    }

    public final void G(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748111425")) {
            iSurgeon.surgeon$dispatch("748111425", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26928q = z12;
        }
    }

    public final void H(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139050365")) {
            iSurgeon.surgeon$dispatch("-1139050365", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f26932u = j12;
        }
    }

    public final void I(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418949184")) {
            iSurgeon.surgeon$dispatch("-418949184", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26920i = z12;
        }
    }

    public final void J(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12485762")) {
            iSurgeon.surgeon$dispatch("12485762", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26929r = z12;
        }
    }

    public final void K(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674687825")) {
            iSurgeon.surgeon$dispatch("674687825", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26925n = z12;
        }
    }

    public final void L(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935767964")) {
            iSurgeon.surgeon$dispatch("-1935767964", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f26921j = j12;
        }
    }

    public final void M(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14082088")) {
            iSurgeon.surgeon$dispatch("14082088", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.f26915d = str;
        }
    }

    public final void N(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622024912")) {
            iSurgeon.surgeon$dispatch("622024912", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f26924m = i12;
        }
    }

    public final void O(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956332608")) {
            iSurgeon.surgeon$dispatch("-956332608", new Object[]{this, str});
        } else {
            this.f26912a = str;
        }
    }

    public final void P(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697656826")) {
            iSurgeon.surgeon$dispatch("1697656826", new Object[]{this, str});
        } else {
            this.f26926o = str;
        }
    }

    public final void Q(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112487029")) {
            iSurgeon.surgeon$dispatch("1112487029", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f26914c = j12;
        }
    }

    public final void R(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071524441")) {
            iSurgeon.surgeon$dispatch("-1071524441", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f26931t = j12;
        }
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786688029") ? (String) iSurgeon.surgeon$dispatch("-1786688029", new Object[]{this}) : this.f26927p;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26882849") ? ((Long) iSurgeon.surgeon$dispatch("26882849", new Object[]{this})).longValue() : this.f26930s;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1164431297") ? ((Boolean) iSurgeon.surgeon$dispatch("-1164431297", new Object[]{this})).booleanValue() : this.f26919h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1399842947") ? ((Boolean) iSurgeon.surgeon$dispatch("1399842947", new Object[]{this})).booleanValue() : this.f26918g;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "756176137") ? ((Boolean) iSurgeon.surgeon$dispatch("756176137", new Object[]{this})).booleanValue() : this.f26913b;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1272825419") ? ((Boolean) iSurgeon.surgeon$dispatch("-1272825419", new Object[]{this})).booleanValue() : this.f26923l;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2080908867") ? ((Boolean) iSurgeon.surgeon$dispatch("2080908867", new Object[]{this})).booleanValue() : this.f26922k;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2007651560") ? ((Boolean) iSurgeon.surgeon$dispatch("-2007651560", new Object[]{this})).booleanValue() : this.f26917f;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1495799758") ? ((Boolean) iSurgeon.surgeon$dispatch("1495799758", new Object[]{this})).booleanValue() : this.f26916e;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1317839306") ? ((Long) iSurgeon.surgeon$dispatch("-1317839306", new Object[]{this})).longValue() : this.f26933v;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881980547") ? ((Boolean) iSurgeon.surgeon$dispatch("1881980547", new Object[]{this})).booleanValue() : this.f26928q;
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1980787639") ? ((Long) iSurgeon.surgeon$dispatch("-1980787639", new Object[]{this})).longValue() : this.f26932u;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1846678156") ? ((Boolean) iSurgeon.surgeon$dispatch("1846678156", new Object[]{this})).booleanValue() : this.f26920i;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1217648778") ? ((Boolean) iSurgeon.surgeon$dispatch("1217648778", new Object[]{this})).booleanValue() : this.f26929r;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026119821") ? ((Boolean) iSurgeon.surgeon$dispatch("-2026119821", new Object[]{this})).booleanValue() : this.f26925n;
    }

    public final long p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421980344") ? ((Long) iSurgeon.surgeon$dispatch("-1421980344", new Object[]{this})).longValue() : this.f26921j;
    }

    @NotNull
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-490341362") ? (String) iSurgeon.surgeon$dispatch("-490341362", new Object[]{this}) : this.f26915d;
    }

    public final int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "285151354") ? ((Integer) iSurgeon.surgeon$dispatch("285151354", new Object[]{this})).intValue() : this.f26924m;
    }

    @Nullable
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660192394") ? (String) iSurgeon.surgeon$dispatch("-660192394", new Object[]{this}) : this.f26912a;
    }

    @Nullable
    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "743703908") ? (String) iSurgeon.surgeon$dispatch("743703908", new Object[]{this}) : this.f26926o;
    }

    public final long u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649153815") ? ((Long) iSurgeon.surgeon$dispatch("649153815", new Object[]{this})).longValue() : this.f26914c;
    }

    public final long v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1539252029") ? ((Long) iSurgeon.surgeon$dispatch("1539252029", new Object[]{this})).longValue() : this.f26931t;
    }

    public final void w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662637477")) {
            iSurgeon.surgeon$dispatch("-1662637477", new Object[]{this, str});
        } else {
            this.f26927p = str;
        }
    }

    public final void x(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-106753725")) {
            iSurgeon.surgeon$dispatch("-106753725", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f26930s = j12;
        }
    }

    public final void y(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-499457427")) {
            iSurgeon.surgeon$dispatch("-499457427", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26919h = z12;
        }
    }

    public final void z(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385938775")) {
            iSurgeon.surgeon$dispatch("-1385938775", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26918g = z12;
        }
    }
}
