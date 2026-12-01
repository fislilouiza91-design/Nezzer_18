package com.aliexpress.component.searchframework.rcmd.database;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0095a w = new C0095a();

    @Nullable
    public String a;
    public boolean b;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean n;

    @Nullable
    public String o;

    @Nullable
    public String p;
    public boolean q;
    public boolean r;
    public long t;
    public long u;
    public long v;
    public long c = System.currentTimeMillis();

    @NotNull
    public String d = "Page_Home";
    public int m = -1;
    public long s = System.currentTimeMillis();

    /* JADX INFO: renamed from: com.aliexpress.component.searchframework.rcmd.database.a$a, reason: collision with other inner class name */
    public static final class C0095a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a(@NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2144125301")) {
                return (a) iSurgeon.surgeon$dispatch("-2144125301", new Object[]{this, aVar});
            }
            i.f(aVar, "origin");
            a aVar2 = new a();
            aVar2.O(aVar.s());
            aVar2.A(aVar.e());
            aVar2.M(aVar.q());
            aVar2.E(aVar.i());
            aVar2.D(aVar.h());
            aVar2.z(aVar.d());
            aVar2.y(aVar.c());
            aVar2.I(aVar.m());
            aVar2.C(aVar.g());
            aVar2.B(aVar.f());
            aVar2.K(aVar.o());
            aVar2.G(aVar.k());
            aVar2.J(aVar.n());
            aVar2.x(aVar.b());
            aVar2.R(aVar.v());
            aVar2.H(aVar.l());
            aVar2.F(aVar.j());
            aVar2.P(aVar.t());
            aVar2.w(aVar.a());
            aVar2.Q(aVar.u());
            aVar2.L(aVar.p());
            aVar2.N(aVar.r());
            return aVar2;
        }
    }

    public final void A(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026516603")) {
            iSurgeon.surgeon$dispatch("1026516603", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }

    public final void B(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733374287")) {
            iSurgeon.surgeon$dispatch("1733374287", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.l = z;
        }
    }

    public final void C(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460016767")) {
            iSurgeon.surgeon$dispatch("-1460016767", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.k = z;
        }
    }

    public final void D(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643628876")) {
            iSurgeon.surgeon$dispatch("643628876", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    public final void E(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588722366")) {
            iSurgeon.surgeon$dispatch("1588722366", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.e = z;
        }
    }

    public final void F(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960153290")) {
            iSurgeon.surgeon$dispatch("-960153290", new Object[]{this, Long.valueOf(j)});
        } else {
            this.v = j;
        }
    }

    public final void G(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748111425")) {
            iSurgeon.surgeon$dispatch("748111425", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.q = z;
        }
    }

    public final void H(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139050365")) {
            iSurgeon.surgeon$dispatch("-1139050365", new Object[]{this, Long.valueOf(j)});
        } else {
            this.u = j;
        }
    }

    public final void I(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418949184")) {
            iSurgeon.surgeon$dispatch("-418949184", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.i = z;
        }
    }

    public final void J(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12485762")) {
            iSurgeon.surgeon$dispatch("12485762", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.r = z;
        }
    }

    public final void K(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674687825")) {
            iSurgeon.surgeon$dispatch("674687825", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.n = z;
        }
    }

    public final void L(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935767964")) {
            iSurgeon.surgeon$dispatch("-1935767964", new Object[]{this, Long.valueOf(j)});
        } else {
            this.j = j;
        }
    }

    public final void M(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14082088")) {
            iSurgeon.surgeon$dispatch("14082088", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.d = str;
        }
    }

    public final void N(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622024912")) {
            iSurgeon.surgeon$dispatch("622024912", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.m = i;
        }
    }

    public final void O(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956332608")) {
            iSurgeon.surgeon$dispatch("-956332608", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void P(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697656826")) {
            iSurgeon.surgeon$dispatch("1697656826", new Object[]{this, str});
        } else {
            this.o = str;
        }
    }

    public final void Q(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112487029")) {
            iSurgeon.surgeon$dispatch("1112487029", new Object[]{this, Long.valueOf(j)});
        } else {
            this.c = j;
        }
    }

    public final void R(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071524441")) {
            iSurgeon.surgeon$dispatch("-1071524441", new Object[]{this, Long.valueOf(j)});
        } else {
            this.t = j;
        }
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786688029") ? (String) iSurgeon.surgeon$dispatch("-1786688029", new Object[]{this}) : this.p;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26882849") ? ((Long) iSurgeon.surgeon$dispatch("26882849", new Object[]{this})).longValue() : this.s;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1164431297") ? ((Boolean) iSurgeon.surgeon$dispatch("-1164431297", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1399842947") ? ((Boolean) iSurgeon.surgeon$dispatch("1399842947", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "756176137") ? ((Boolean) iSurgeon.surgeon$dispatch("756176137", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1272825419") ? ((Boolean) iSurgeon.surgeon$dispatch("-1272825419", new Object[]{this})).booleanValue() : this.l;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2080908867") ? ((Boolean) iSurgeon.surgeon$dispatch("2080908867", new Object[]{this})).booleanValue() : this.k;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2007651560") ? ((Boolean) iSurgeon.surgeon$dispatch("-2007651560", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1495799758") ? ((Boolean) iSurgeon.surgeon$dispatch("1495799758", new Object[]{this})).booleanValue() : this.e;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1317839306") ? ((Long) iSurgeon.surgeon$dispatch("-1317839306", new Object[]{this})).longValue() : this.v;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881980547") ? ((Boolean) iSurgeon.surgeon$dispatch("1881980547", new Object[]{this})).booleanValue() : this.q;
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1980787639") ? ((Long) iSurgeon.surgeon$dispatch("-1980787639", new Object[]{this})).longValue() : this.u;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1846678156") ? ((Boolean) iSurgeon.surgeon$dispatch("1846678156", new Object[]{this})).booleanValue() : this.i;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1217648778") ? ((Boolean) iSurgeon.surgeon$dispatch("1217648778", new Object[]{this})).booleanValue() : this.r;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026119821") ? ((Boolean) iSurgeon.surgeon$dispatch("-2026119821", new Object[]{this})).booleanValue() : this.n;
    }

    public final long p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421980344") ? ((Long) iSurgeon.surgeon$dispatch("-1421980344", new Object[]{this})).longValue() : this.j;
    }

    @NotNull
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-490341362") ? (String) iSurgeon.surgeon$dispatch("-490341362", new Object[]{this}) : this.d;
    }

    public final int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "285151354") ? ((Integer) iSurgeon.surgeon$dispatch("285151354", new Object[]{this})).intValue() : this.m;
    }

    @Nullable
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660192394") ? (String) iSurgeon.surgeon$dispatch("-660192394", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "743703908") ? (String) iSurgeon.surgeon$dispatch("743703908", new Object[]{this}) : this.o;
    }

    public final long u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649153815") ? ((Long) iSurgeon.surgeon$dispatch("649153815", new Object[]{this})).longValue() : this.c;
    }

    public final long v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1539252029") ? ((Long) iSurgeon.surgeon$dispatch("1539252029", new Object[]{this})).longValue() : this.t;
    }

    public final void w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662637477")) {
            iSurgeon.surgeon$dispatch("-1662637477", new Object[]{this, str});
        } else {
            this.p = str;
        }
    }

    public final void x(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-106753725")) {
            iSurgeon.surgeon$dispatch("-106753725", new Object[]{this, Long.valueOf(j)});
        } else {
            this.s = j;
        }
    }

    public final void y(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-499457427")) {
            iSurgeon.surgeon$dispatch("-499457427", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.h = z;
        }
    }

    public final void z(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385938775")) {
            iSurgeon.surgeon$dispatch("-1385938775", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.g = z;
        }
    }
}
