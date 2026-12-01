package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r n;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("sdkfs");
        n = rVar;
        StatsManager.a(rVar);
    }

    public d1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 128) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 128);
        }
        if (str3 == null || str3.length() <= 64) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.e = str4;
        } else {
            this.e = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.f = str5;
        } else {
            this.f = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.g = str6;
        } else {
            this.g = str6.substring(0, 64);
        }
        if (str7 == null || str7.length() <= 64) {
            this.h = str7;
        } else {
            this.h = str7.substring(0, 64);
        }
        if (str8 == null || str8.length() <= 64) {
            this.i = str8;
        } else {
            this.i = str8.substring(0, 64);
        }
        if (str9 == null || str9.length() <= 64) {
            this.j = str9;
        } else {
            this.j = str9.substring(0, 64);
        }
        if (str10 == null || str10.length() <= 64) {
            this.k = str10;
        } else {
            this.k = str10.substring(0, 64);
        }
        if (str11 == null || str11.length() <= 64) {
            this.l = str11;
        } else {
            this.l = str11.substring(0, 64);
        }
        if (str12 == null || str12.length() <= 64) {
            this.m = str12;
        } else {
            this.m = str12.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return n;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.m) + h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 43;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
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
        map.put("_ph", str2);
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_t0", str3);
        String str4 = this.e;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_t1", str4);
        String str5 = this.f;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_t2", str5);
        String str6 = this.g;
        if (str6 == null) {
            str6 = "";
        }
        map.put("_t3", str6);
        String str7 = this.h;
        if (str7 == null) {
            str7 = "";
        }
        map.put("_fcp", str7);
        String str8 = this.i;
        if (str8 == null) {
            str8 = "";
        }
        map.put("_fmp", str8);
        String str9 = this.j;
        if (str9 == null) {
            str9 = "";
        }
        map.put("_mct", str9);
        String str10 = this.k;
        if (str10 == null) {
            str10 = "";
        }
        map.put("_t2in", str10);
        String str11 = this.l;
        if (str11 == null) {
            str11 = "";
        }
        map.put("_t2fs", str11);
        String str12 = this.m;
        map.put("_pt", str12 != null ? str12 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 43;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("sdkfs", g());
    }
}
