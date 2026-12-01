package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49924n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f49928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f49929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f49930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f49931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f49932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f49933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f49934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f49935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f49936m;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("sdkfs");
        f49924n = rVar;
        StatsManager.a(rVar);
    }

    public d1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.f49925b = str;
        if (str2 == null || str2.length() <= 128) {
            this.f49926c = str2;
        } else {
            this.f49926c = str2.substring(0, 128);
        }
        if (str3 == null || str3.length() <= 64) {
            this.f49927d = str3;
        } else {
            this.f49927d = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f49928e = str4;
        } else {
            this.f49928e = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.f49929f = str5;
        } else {
            this.f49929f = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.f49930g = str6;
        } else {
            this.f49930g = str6.substring(0, 64);
        }
        if (str7 == null || str7.length() <= 64) {
            this.f49931h = str7;
        } else {
            this.f49931h = str7.substring(0, 64);
        }
        if (str8 == null || str8.length() <= 64) {
            this.f49932i = str8;
        } else {
            this.f49932i = str8.substring(0, 64);
        }
        if (str9 == null || str9.length() <= 64) {
            this.f49933j = str9;
        } else {
            this.f49933j = str9.substring(0, 64);
        }
        if (str10 == null || str10.length() <= 64) {
            this.f49934k = str10;
        } else {
            this.f49934k = str10.substring(0, 64);
        }
        if (str11 == null || str11.length() <= 64) {
            this.f49935l = str11;
        } else {
            this.f49935l = str11.substring(0, 64);
        }
        if (str12 == null || str12.length() <= 64) {
            this.f49936m = str12;
        } else {
            this.f49936m = str12.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d1(this.f49925b, this.f49926c, this.f49927d, this.f49928e, this.f49929f, this.f49930g, this.f49931h, this.f49932i, this.f49933j, this.f49934k, this.f49935l, this.f49936m);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49924n;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49936m) + h2.a(this.f49935l) + h2.a(this.f49934k) + h2.a(this.f49933j) + h2.a(this.f49932i) + h2.a(this.f49931h) + h2.a(this.f49930g) + h2.a(this.f49929f) + h2.a(this.f49928e) + h2.a(this.f49927d) + h2.a(this.f49926c) + h2.a(this.f49925b) + 43;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49925b = null;
        this.f49926c = null;
        this.f49927d = null;
        this.f49928e = null;
        this.f49929f = null;
        this.f49930g = null;
        this.f49931h = null;
        this.f49932i = null;
        this.f49933j = null;
        this.f49934k = null;
        this.f49935l = null;
        this.f49936m = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49925b;
        if (str == null) {
            str = "";
        }
        map.put("_ht", str);
        String str2 = this.f49926c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_ph", str2);
        String str3 = this.f49927d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_t0", str3);
        String str4 = this.f49928e;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_t1", str4);
        String str5 = this.f49929f;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_t2", str5);
        String str6 = this.f49930g;
        if (str6 == null) {
            str6 = "";
        }
        map.put("_t3", str6);
        String str7 = this.f49931h;
        if (str7 == null) {
            str7 = "";
        }
        map.put("_fcp", str7);
        String str8 = this.f49932i;
        if (str8 == null) {
            str8 = "";
        }
        map.put("_fmp", str8);
        String str9 = this.f49933j;
        if (str9 == null) {
            str9 = "";
        }
        map.put("_mct", str9);
        String str10 = this.f49934k;
        if (str10 == null) {
            str10 = "";
        }
        map.put("_t2in", str10);
        String str11 = this.f49935l;
        if (str11 == null) {
            str11 = "";
        }
        map.put("_t2fs", str11);
        String str12 = this.f49936m;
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
