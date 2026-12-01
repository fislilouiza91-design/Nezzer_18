package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r s;
    public long b;
    public long c;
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

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("bfcache_v2");
        s = rVar;
        StatsManager.a(rVar);
    }

    public f(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.i = j8;
        this.j = j9;
        this.k = j10;
        this.l = j11;
        this.m = j12;
        this.n = j13;
        this.o = j14;
        this.p = j15;
        this.q = j16;
        this.r = j17;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.r) + h2.a(this.q) + h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 51;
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
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_pv", String.valueOf(this.b));
        map.put("_ec", String.valueOf(this.c));
        map.put("_ns", String.valueOf(this.d));
        map.put("_er", String.valueOf(this.e));
        map.put("_fr", String.valueOf(this.f));
        map.put("_rp", String.valueOf(this.g));
        map.put("_sk", String.valueOf(this.h));
        map.put("_nn", String.valueOf(this.i));
        map.put("_ul", String.valueOf(this.j));
        map.put("_rr", String.valueOf(this.k));
        map.put("_bf", String.valueOf(this.l));
        map.put("_hc", String.valueOf(this.m));
        map.put("_mc", String.valueOf(this.n));
        map.put("_pc", String.valueOf(this.o));
        map.put("_rd", String.valueOf(this.p));
        map.put("_ps", String.valueOf(this.q));
        map.put("_pr", String.valueOf(this.r));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 51;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("bfcache_v2", g());
    }
}
