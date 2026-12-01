package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r q;
    public long b;
    public long c;
    public long d;
    public long e;
    public String f;
    public String g;
    public long h;
    public String i;
    public long j;
    public long k;
    public long l;
    public String m;
    public String n;
    public String o;
    public long p;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("sdksat");
        q = rVar;
        StatsManager.a(rVar);
    }

    public h1(long j, long j2, long j3, long j4, String str, String str2, long j5, String str3, long j6, long j7, long j8, String str4, String str5, String str6, long j9) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.h = j5;
        this.j = j6;
        this.k = j7;
        this.l = j8;
        this.p = j9;
        if (str == null || str.length() <= 64) {
            this.f = str;
        } else {
            this.f = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.g = str2;
        } else {
            this.g = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.i = str3;
        } else {
            this.i = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.m = str4;
        } else {
            this.m = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.n = str5;
        } else {
            this.n = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.o = str6;
        } else {
            this.o = str6.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new h1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return q;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 57;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = null;
        this.g = null;
        this.h = 0L;
        this.i = null;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ia", String.valueOf(this.b));
        map.put("_rs", String.valueOf(this.c));
        map.put("_fs", String.valueOf(this.d));
        map.put("_kim", String.valueOf(this.e));
        String str = this.f;
        if (str == null) {
            str = "";
        }
        map.put("_kpd", str);
        String str2 = this.g;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_ket", str2);
        map.put("_src", String.valueOf(this.h));
        String str3 = this.i;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_srd", str3);
        map.put("_riv", String.valueOf(this.j));
        map.put("_ria", String.valueOf(this.k));
        map.put("_rie", String.valueOf(this.l));
        String str4 = this.m;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_ret", str4);
        String str5 = this.n;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_rsc", str5);
        String str6 = this.o;
        map.put("_rfm", str6 != null ? str6 : "");
        map.put("_rrs", String.valueOf(this.p));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 57;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("sdksat", g());
    }
}
