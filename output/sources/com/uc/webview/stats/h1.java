package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49998q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f50004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f50006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f50007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f50008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f50009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f50010m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f50011n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f50012o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f50013p;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("sdksat");
        f49998q = rVar;
        StatsManager.a(rVar);
    }

    public h1(long j12, long j13, long j14, long j15, String str, String str2, long j16, String str3, long j17, long j18, long j19, String str4, String str5, String str6, long j22) {
        this.f49999b = j12;
        this.f50000c = j13;
        this.f50001d = j14;
        this.f50002e = j15;
        this.f50005h = j16;
        this.f50007j = j17;
        this.f50008k = j18;
        this.f50009l = j19;
        this.f50013p = j22;
        if (str == null || str.length() <= 64) {
            this.f50003f = str;
        } else {
            this.f50003f = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.f50004g = str2;
        } else {
            this.f50004g = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.f50006i = str3;
        } else {
            this.f50006i = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f50010m = str4;
        } else {
            this.f50010m = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.f50011n = str5;
        } else {
            this.f50011n = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.f50012o = str6;
        } else {
            this.f50012o = str6.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new h1(this.f49999b, this.f50000c, this.f50001d, this.f50002e, this.f50003f, this.f50004g, this.f50005h, this.f50006i, this.f50007j, this.f50008k, this.f50009l, this.f50010m, this.f50011n, this.f50012o, this.f50013p);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49998q;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50013p) + h2.a(this.f50012o) + h2.a(this.f50011n) + h2.a(this.f50010m) + h2.a(this.f50009l) + h2.a(this.f50008k) + h2.a(this.f50007j) + h2.a(this.f50006i) + h2.a(this.f50005h) + h2.a(this.f50004g) + h2.a(this.f50003f) + h2.a(this.f50002e) + h2.a(this.f50001d) + h2.a(this.f50000c) + h2.a(this.f49999b) + 57;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49999b = 0L;
        this.f50000c = 0L;
        this.f50001d = 0L;
        this.f50002e = 0L;
        this.f50003f = null;
        this.f50004g = null;
        this.f50005h = 0L;
        this.f50006i = null;
        this.f50007j = 0L;
        this.f50008k = 0L;
        this.f50009l = 0L;
        this.f50010m = null;
        this.f50011n = null;
        this.f50012o = null;
        this.f50013p = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ia", String.valueOf(this.f49999b));
        map.put("_rs", String.valueOf(this.f50000c));
        map.put("_fs", String.valueOf(this.f50001d));
        map.put("_kim", String.valueOf(this.f50002e));
        String str = this.f50003f;
        if (str == null) {
            str = "";
        }
        map.put("_kpd", str);
        String str2 = this.f50004g;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_ket", str2);
        map.put("_src", String.valueOf(this.f50005h));
        String str3 = this.f50006i;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_srd", str3);
        map.put("_riv", String.valueOf(this.f50007j));
        map.put("_ria", String.valueOf(this.f50008k));
        map.put("_rie", String.valueOf(this.f50009l));
        String str4 = this.f50010m;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_ret", str4);
        String str5 = this.f50011n;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_rsc", str5);
        String str6 = this.f50012o;
        map.put("_rfm", str6 != null ? str6 : "");
        map.put("_rrs", String.valueOf(this.f50013p));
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
