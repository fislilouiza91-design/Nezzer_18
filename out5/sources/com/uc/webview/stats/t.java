package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r s;
    public String b;
    public String c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("core_errpage");
        s = rVar;
        StatsManager.a(rVar);
    }

    public t(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = j6;
        this.j = j7;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.b = str;
        if (str2 != null && str2.length() > 64) {
            str2 = str2.substring(0, 64);
        }
        this.c = str2;
        if (str3 == null || str3.length() <= 64) {
            this.k = str3;
        } else {
            this.k = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.l = str4;
        } else {
            this.l = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.m = str5;
        } else {
            this.m = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.n = str6;
        } else {
            this.n = str6.substring(0, 64);
        }
        if (str7 == null || str7.length() <= 64) {
            this.o = str7;
        } else {
            this.o = str7.substring(0, 64);
        }
        if (str8 == null || str8.length() <= 64) {
            this.p = str8;
        } else {
            this.p = str8.substring(0, 64);
        }
        if (str9 == null || str9.length() <= 64) {
            this.q = str9;
        } else {
            this.q = str9.substring(0, 64);
        }
        if (str10 == null || str10.length() <= 64) {
            this.r = str10;
        } else {
            this.r = str10.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new t(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.r) + h2.a(this.q) + h2.a(this.p) + h2.a(this.o) + h2.a(this.n) + h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 54;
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
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_ht", str);
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_ad", str2);
        map.put("_rt", String.valueOf(this.d));
        map.put("_ec", String.valueOf(this.e));
        map.put("_oe", String.valueOf(this.f));
        map.put("_nc", String.valueOf(this.g));
        map.put("_nt", String.valueOf(this.h));
        map.put("_rc", String.valueOf(this.i));
        map.put("_fp", String.valueOf(this.j));
        String str3 = this.k;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_nhi", str3);
        String str4 = this.l;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_nht", str4);
        String str5 = this.m;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_nhe", str5);
        String str6 = this.n;
        if (str6 == null) {
            str6 = "";
        }
        map.put("_fm", str6);
        String str7 = this.o;
        if (str7 == null) {
            str7 = "";
        }
        map.put("_mc", str7);
        String str8 = this.p;
        if (str8 == null) {
            str8 = "";
        }
        map.put("_mr", str8);
        String str9 = this.q;
        if (str9 == null) {
            str9 = "";
        }
        map.put("_mf", str9);
        String str10 = this.r;
        map.put("_ma", str10 != null ? str10 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 54;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("core_errpage", g());
    }
}
