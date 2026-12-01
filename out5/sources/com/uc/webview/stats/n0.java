package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r s;
    public String b;
    public String c;
    public String d;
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
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("lottie_stats");
        s = rVar;
        StatsManager.a(rVar);
    }

    public n0(String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = j5;
        this.j = j6;
        this.k = j7;
        this.l = j8;
        this.m = j9;
        this.n = j10;
        this.o = j11;
        this.p = j12;
        this.q = j13;
        this.r = j14;
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 64) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 128) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new n0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.r) + h2.a(this.q) + h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 53;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = null;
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
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_ver", str);
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_sv", str2);
        String str3 = this.d;
        map.put("_url", str3 != null ? str3 : "");
        map.put("_jl", String.valueOf(this.e));
        map.put("_js", String.valueOf(this.f));
        map.put("_ja", String.valueOf(this.g));
        map.put("_al", String.valueOf(this.h));
        map.put("_bs", String.valueOf(this.i));
        map.put("_dd", String.valueOf(this.j));
        map.put("_id", String.valueOf(this.k));
        map.put("_fd", String.valueOf(this.l));
        map.put("_ff", String.valueOf(this.m));
        map.put("_t2", String.valueOf(this.n));
        map.put("_fr", String.valueOf(this.o));
        map.put("_ex", String.valueOf(this.p));
        map.put("_ac", String.valueOf(this.q));
        map.put("_rr", String.valueOf(this.r));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 53;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("lottie_stats", g());
    }
}
