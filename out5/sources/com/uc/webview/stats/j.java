package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r D;
    public long A;
    public String B;
    public String C;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public String h;
    public String i;
    public String j;
    public String k;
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
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("bkpg");
        D = rVar;
        StatsManager.a(rVar);
    }

    public j(long j, long j2, long j3, long j4, long j5, long j6, String str, String str2, String str3, String str4, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, String str5, String str6) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.l = j7;
        this.m = j8;
        this.n = j9;
        this.o = j10;
        this.p = j11;
        this.q = j12;
        this.r = j13;
        this.s = j14;
        this.t = j15;
        this.u = j16;
        this.v = j17;
        this.w = j18;
        this.x = j19;
        this.y = j20;
        this.z = j21;
        this.A = j22;
        if (str == null || str.length() <= 64) {
            this.h = str;
        } else {
            this.h = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.i = str2;
        } else {
            this.i = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.j = str3;
        } else {
            this.j = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.k = str4;
        } else {
            this.k = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 128) {
            this.B = str5;
        } else {
            this.B = str5.substring(0, 128);
        }
        if (str6 == null || str6.length() <= 128) {
            this.C = str6;
        } else {
            this.C = str6.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new j(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return D;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.C) + h2.a(this.B) + h2.a(this.A) + h2.a(this.z) + h2.a(this.y) + h2.a(this.x) + h2.a(this.w) + h2.a(this.v) + h2.a(this.u) + h2.a(this.t) + h2.a(this.s) + h2.a(this.r) + h2.a(this.q) + h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 99;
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
        this.i = null;
        this.j = null;
        this.k = null;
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
        this.B = null;
        this.C = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_cc", String.valueOf(this.b));
        map.put("_co", String.valueOf(this.c));
        map.put("_ec", String.valueOf(this.d));
        map.put("_ex", String.valueOf(this.e));
        map.put("_sv", String.valueOf(this.f));
        map.put("_rc", String.valueOf(this.g));
        String str = this.h;
        if (str == null) {
            str = "";
        }
        map.put("_sc", str);
        String str2 = this.i;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_edl", str2);
        String str3 = this.j;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_ebl", str3);
        String str4 = this.k;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_len", str4);
        map.put("_src", String.valueOf(this.l));
        map.put("_es", String.valueOf(this.m));
        map.put("_fp", String.valueOf(this.n));
        map.put("_pt", String.valueOf(this.o));
        map.put("_aw", String.valueOf(this.p));
        map.put("_wlc", String.valueOf(this.q));
        map.put("_cmc", String.valueOf(this.r));
        map.put("_nt", String.valueOf(this.s));
        map.put("_t0", String.valueOf(this.t));
        map.put("_t1", String.valueOf(this.u));
        map.put("_t1l", String.valueOf(this.v));
        map.put("_fpt", String.valueOf(this.w));
        map.put("_t2", String.valueOf(this.x));
        map.put("_t3", String.valueOf(this.y));
        map.put("_sct", String.valueOf(this.z));
        map.put("_time", String.valueOf(this.A));
        String str5 = this.B;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_url", str5);
        String str6 = this.C;
        map.put("_frmid", str6 != null ? str6 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 99;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("bkpg", g());
    }
}
