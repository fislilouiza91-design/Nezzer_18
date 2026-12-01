package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r s;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public String h;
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

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("v8aot");
        s = rVar;
        StatsManager.a(rVar);
    }

    public x1(long j, long j2, long j3, long j4, long j5, long j6, String str, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.i = j7;
        this.j = j8;
        this.k = j9;
        this.l = j10;
        this.m = j11;
        this.n = j12;
        this.o = j13;
        this.p = j14;
        this.q = j15;
        this.r = j16;
        if (str == null || str.length() <= 128) {
            this.h = str;
        } else {
            this.h = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new x1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.r) + h2.a(this.q) + h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 72;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = null;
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
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        long j = this.b;
        if (0 != j) {
            map.put("_tal", Long.toString(j));
        }
        long j2 = this.c;
        if (0 != j2) {
            map.put("_suc", Long.toString(j2));
        }
        long j3 = this.d;
        if (0 != j3) {
            map.put("_neww", Long.toString(j3));
        }
        long j4 = this.e;
        if (0 != j4) {
            map.put("_otal", Long.toString(j4));
        }
        long j5 = this.f;
        if (0 != j5) {
            map.put("_osuc", Long.toString(j5));
        }
        long j6 = this.g;
        if (0 != j6) {
            map.put("_oupd", Long.toString(j6));
        }
        String str = this.h;
        if (str != null && !str.isEmpty()) {
            map.put("_purl", this.h);
        }
        long j7 = this.i;
        if (0 != j7) {
            map.put("_js", Long.toString(j7));
        }
        long j8 = this.j;
        if (0 != j8) {
            map.put("_ctc", Long.toString(j8));
        }
        long j9 = this.k;
        if (0 != j9) {
            map.put("_hmc", Long.toString(j9));
        }
        long j10 = this.l;
        if (0 != j10) {
            map.put("_tcc", Long.toString(j10));
        }
        long j11 = this.m;
        if (0 != j11) {
            map.put("_hcc", Long.toString(j11));
        }
        long j12 = this.n;
        if (0 != j12) {
            map.put("_tuc", Long.toString(j12));
        }
        long j13 = this.o;
        if (0 != j13) {
            map.put("_huc", Long.toString(j13));
        }
        long j14 = this.p;
        if (0 != j14) {
            map.put("_ncc", Long.toString(j14));
        }
        long j15 = this.q;
        if (0 != j15) {
            map.put("_hac", Long.toString(j15));
        }
        long j16 = this.r;
        if (0 != j16) {
            map.put("_afl", Long.toString(j16));
        }
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 72;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("v8aot", g());
    }
}
