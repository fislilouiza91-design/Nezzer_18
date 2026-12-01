package com.uc.webview.stats;

import com.google.firebase.messaging.Constants;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50240s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f50246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f50248i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f50249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f50250k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f50251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f50252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f50253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f50254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f50255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f50256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f50257r;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("core_errpage");
        f50240s = rVar;
        StatsManager.a(rVar);
    }

    public t(String str, String str2, long j12, long j13, long j14, long j15, long j16, long j17, long j18, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.f50243d = j12;
        this.f50244e = j13;
        this.f50245f = j14;
        this.f50246g = j15;
        this.f50247h = j16;
        this.f50248i = j17;
        this.f50249j = j18;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f50241b = str;
        if (str2 != null && str2.length() > 64) {
            str2 = str2.substring(0, 64);
        }
        this.f50242c = str2;
        if (str3 == null || str3.length() <= 64) {
            this.f50250k = str3;
        } else {
            this.f50250k = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f50251l = str4;
        } else {
            this.f50251l = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.f50252m = str5;
        } else {
            this.f50252m = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.f50253n = str6;
        } else {
            this.f50253n = str6.substring(0, 64);
        }
        if (str7 == null || str7.length() <= 64) {
            this.f50254o = str7;
        } else {
            this.f50254o = str7.substring(0, 64);
        }
        if (str8 == null || str8.length() <= 64) {
            this.f50255p = str8;
        } else {
            this.f50255p = str8.substring(0, 64);
        }
        if (str9 == null || str9.length() <= 64) {
            this.f50256q = str9;
        } else {
            this.f50256q = str9.substring(0, 64);
        }
        if (str10 == null || str10.length() <= 64) {
            this.f50257r = str10;
        } else {
            this.f50257r = str10.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new t(this.f50241b, this.f50242c, this.f50243d, this.f50244e, this.f50245f, this.f50246g, this.f50247h, this.f50248i, this.f50249j, this.f50250k, this.f50251l, this.f50252m, this.f50253n, this.f50254o, this.f50255p, this.f50256q, this.f50257r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50240s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50257r) + h2.a(this.f50256q) + h2.a(this.f50255p) + h2.a(this.f50254o) + h2.a(this.f50253n) + h2.a(this.f50252m) + h2.a(this.f50251l) + h2.a(this.f50250k) + h2.a(this.f50249j) + h2.a(this.f50248i) + h2.a(this.f50247h) + h2.a(this.f50246g) + h2.a(this.f50245f) + h2.a(this.f50244e) + h2.a(this.f50243d) + h2.a(this.f50242c) + h2.a(this.f50241b) + 54;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50241b = null;
        this.f50242c = null;
        this.f50243d = 0L;
        this.f50244e = 0L;
        this.f50245f = 0L;
        this.f50246g = 0L;
        this.f50247h = 0L;
        this.f50248i = 0L;
        this.f50249j = 0L;
        this.f50250k = null;
        this.f50251l = null;
        this.f50252m = null;
        this.f50253n = null;
        this.f50254o = null;
        this.f50255p = null;
        this.f50256q = null;
        this.f50257r = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50241b;
        if (str == null) {
            str = "";
        }
        map.put("_ht", str);
        String str2 = this.f50242c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_ad", str2);
        map.put("_rt", String.valueOf(this.f50243d));
        map.put("_ec", String.valueOf(this.f50244e));
        map.put("_oe", String.valueOf(this.f50245f));
        map.put("_nc", String.valueOf(this.f50246g));
        map.put(Constants.ScionAnalytics.PARAM_TOPIC, String.valueOf(this.f50247h));
        map.put("_rc", String.valueOf(this.f50248i));
        map.put("_fp", String.valueOf(this.f50249j));
        String str3 = this.f50250k;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_nhi", str3);
        String str4 = this.f50251l;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_nht", str4);
        String str5 = this.f50252m;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_nhe", str5);
        String str6 = this.f50253n;
        if (str6 == null) {
            str6 = "";
        }
        map.put("_fm", str6);
        String str7 = this.f50254o;
        if (str7 == null) {
            str7 = "";
        }
        map.put("_mc", str7);
        String str8 = this.f50255p;
        if (str8 == null) {
            str8 = "";
        }
        map.put("_mr", str8);
        String str9 = this.f50256q;
        if (str9 == null) {
            str9 = "";
        }
        map.put("_mf", str9);
        String str10 = this.f50257r;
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
