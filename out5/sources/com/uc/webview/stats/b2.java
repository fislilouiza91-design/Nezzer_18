package com.uc.webview.stats;

import com.uc.crashsdk.export.ExitType;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b2 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r G;
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public String b;
    public String c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("v8stat");
        G = rVar;
        StatsManager.a(rVar);
    }

    public b2(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29) {
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = j6;
        this.j = j7;
        this.k = j8;
        this.l = j9;
        this.m = j10;
        this.n = j11;
        this.o = j12;
        this.p = j13;
        this.q = j14;
        this.r = j15;
        this.s = j16;
        this.t = j17;
        this.u = j18;
        this.v = j19;
        this.w = j20;
        this.x = j21;
        this.y = j22;
        this.z = j23;
        this.A = j24;
        this.B = j25;
        this.C = j26;
        this.D = j27;
        this.E = j28;
        this.F = j29;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 96) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 96);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return G;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.F) + h2.a(this.E) + h2.a(this.D) + h2.a(this.C) + h2.a(this.B) + h2.a(this.A) + h2.a(this.z) + h2.a(this.y) + h2.a(this.x) + h2.a(this.w) + h2.a(this.v) + h2.a(this.u) + h2.a(this.t) + h2.a(this.s) + h2.a(this.r) + h2.a(this.q) + h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + ExitType.UNEXP_REASON_REASON_USER_STOPPED;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.m = 0L;
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.t = 0L;
        this.u = 0L;
        this.v = 0L;
        this.w = 0L;
        this.x = 0L;
        this.y = 0L;
        this.z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_purl", str);
        String str2 = this.c;
        map.put("_jurl", str2 != null ? str2 : "");
        long j = this.d;
        if (0 != j) {
            map.put("_js", Long.toString(j));
        }
        long j2 = this.e;
        if (0 != j2) {
            map.put("_ctc", Long.toString(j2));
        }
        long j3 = this.f;
        if (0 != j3) {
            map.put("_hmc", Long.toString(j3));
        }
        long j4 = this.g;
        if (0 != j4) {
            map.put("_tcc", Long.toString(j4));
        }
        long j5 = this.h;
        if (0 != j5) {
            map.put("_hcc", Long.toString(j5));
        }
        long j6 = this.i;
        if (0 != j6) {
            map.put("_tuc", Long.toString(j6));
        }
        long j7 = this.j;
        if (0 != j7) {
            map.put("_huc", Long.toString(j7));
        }
        long j8 = this.k;
        if (0 != j8) {
            map.put("_ncc", Long.toString(j8));
        }
        long j9 = this.l;
        if (0 != j9) {
            map.put("_hac", Long.toString(j9));
        }
        long j10 = this.m;
        if (0 != j10) {
            map.put("_afl", Long.toString(j10));
        }
        long j11 = this.n;
        if (0 != j11) {
            map.put("_ccs", Long.toString(j11));
        }
        long j12 = this.o;
        if (0 != j12) {
            map.put("_ucs", Long.toString(j12));
        }
        long j13 = this.p;
        if (0 != j13) {
            map.put("_pp", Long.toString(j13));
        }
        long j14 = this.q;
        if (0 != j14) {
            map.put("_cc", Long.toString(j14));
        }
        long j15 = this.r;
        if (0 != j15) {
            map.put("_ccc", Long.toString(j15));
        }
        long j16 = this.s;
        if (0 != j16) {
            map.put("_ccu", Long.toString(j16));
        }
        long j17 = this.t;
        if (0 != j17) {
            map.put("_ccp", Long.toString(j17));
        }
        long j18 = this.u;
        if (0 != j18) {
            map.put("_ct", Long.toString(j18));
        }
        long j19 = this.v;
        if (0 != j19) {
            map.put("_co", Long.toString(j19));
        }
        long j20 = this.w;
        if (0 != j20) {
            map.put("_con", Long.toString(j20));
        }
        long j21 = this.x;
        if (0 != j21) {
            map.put("_rs", Long.toString(j21));
        }
        long j22 = this.y;
        if (0 != j22) {
            map.put("_rc", Long.toString(j22));
        }
        long j23 = this.z;
        if (0 != j23) {
            map.put("_rc_o", Long.toString(j23));
        }
        long j24 = this.A;
        if (0 != j24) {
            map.put("_mt", Long.toString(j24));
        }
        long j25 = this.B;
        if (0 != j25) {
            map.put("_mt_o", Long.toString(j25));
        }
        long j26 = this.C;
        if (0 != j26) {
            map.put("_mg", Long.toString(j26));
        }
        long j27 = this.D;
        if (0 != j27) {
            map.put("_mgn", Long.toString(j27));
        }
        long j28 = this.E;
        if (0 != j28) {
            map.put("_cwt", Long.toString(j28));
        }
        long j29 = this.F;
        if (0 != j29) {
            map.put("_cin", Long.toString(j29));
        }
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return ExitType.UNEXP_REASON_REASON_USER_STOPPED;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("v8stat", g());
    }
}
