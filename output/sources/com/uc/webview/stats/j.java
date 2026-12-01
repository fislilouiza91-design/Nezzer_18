package com.uc.webview.stats;

import com.google.firebase.messaging.Constants;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r D;
    public long A;
    public String B;
    public String C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f50019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f50020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f50021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f50022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f50023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f50024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f50025m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f50026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f50027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f50028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f50029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f50030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f50031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f50032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f50033u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f50034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f50035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f50036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f50037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f50038z;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("bkpg");
        D = rVar;
        StatsManager.a(rVar);
    }

    public j(long j12, long j13, long j14, long j15, long j16, long j17, String str, String str2, String str3, String str4, long j18, long j19, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j32, long j33, long j34, long j35, long j36, long j37, String str5, String str6) {
        this.f50014b = j12;
        this.f50015c = j13;
        this.f50016d = j14;
        this.f50017e = j15;
        this.f50018f = j16;
        this.f50019g = j17;
        this.f50024l = j18;
        this.f50025m = j19;
        this.f50026n = j22;
        this.f50027o = j23;
        this.f50028p = j24;
        this.f50029q = j25;
        this.f50030r = j26;
        this.f50031s = j27;
        this.f50032t = j28;
        this.f50033u = j29;
        this.f50034v = j32;
        this.f50035w = j33;
        this.f50036x = j34;
        this.f50037y = j35;
        this.f50038z = j36;
        this.A = j37;
        if (str == null || str.length() <= 64) {
            this.f50020h = str;
        } else {
            this.f50020h = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.f50021i = str2;
        } else {
            this.f50021i = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.f50022j = str3;
        } else {
            this.f50022j = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f50023k = str4;
        } else {
            this.f50023k = str4.substring(0, 64);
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
        return new j(this.f50014b, this.f50015c, this.f50016d, this.f50017e, this.f50018f, this.f50019g, this.f50020h, this.f50021i, this.f50022j, this.f50023k, this.f50024l, this.f50025m, this.f50026n, this.f50027o, this.f50028p, this.f50029q, this.f50030r, this.f50031s, this.f50032t, this.f50033u, this.f50034v, this.f50035w, this.f50036x, this.f50037y, this.f50038z, this.A, this.B, this.C);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return D;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.C) + h2.a(this.B) + h2.a(this.A) + h2.a(this.f50038z) + h2.a(this.f50037y) + h2.a(this.f50036x) + h2.a(this.f50035w) + h2.a(this.f50034v) + h2.a(this.f50033u) + h2.a(this.f50032t) + h2.a(this.f50031s) + h2.a(this.f50030r) + h2.a(this.f50029q) + h2.a(this.f50028p) + h2.a(this.f50027o) + h2.a(this.f50026n) + h2.a(this.f50025m) + h2.a(this.f50024l) + h2.a(this.f50023k) + h2.a(this.f50022j) + h2.a(this.f50021i) + h2.a(this.f50020h) + h2.a(this.f50019g) + h2.a(this.f50018f) + h2.a(this.f50017e) + h2.a(this.f50016d) + h2.a(this.f50015c) + h2.a(this.f50014b) + 99;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50014b = 0L;
        this.f50015c = 0L;
        this.f50016d = 0L;
        this.f50017e = 0L;
        this.f50018f = 0L;
        this.f50019g = 0L;
        this.f50020h = null;
        this.f50021i = null;
        this.f50022j = null;
        this.f50023k = null;
        this.f50024l = 0L;
        this.f50025m = 0L;
        this.f50026n = 0L;
        this.f50027o = 0L;
        this.f50028p = 0L;
        this.f50029q = 0L;
        this.f50030r = 0L;
        this.f50031s = 0L;
        this.f50032t = 0L;
        this.f50033u = 0L;
        this.f50034v = 0L;
        this.f50035w = 0L;
        this.f50036x = 0L;
        this.f50037y = 0L;
        this.f50038z = 0L;
        this.A = 0L;
        this.B = null;
        this.C = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_cc", String.valueOf(this.f50014b));
        map.put("_co", String.valueOf(this.f50015c));
        map.put("_ec", String.valueOf(this.f50016d));
        map.put("_ex", String.valueOf(this.f50017e));
        map.put("_sv", String.valueOf(this.f50018f));
        map.put("_rc", String.valueOf(this.f50019g));
        String str = this.f50020h;
        if (str == null) {
            str = "";
        }
        map.put("_sc", str);
        String str2 = this.f50021i;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_edl", str2);
        String str3 = this.f50022j;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_ebl", str3);
        String str4 = this.f50023k;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_len", str4);
        map.put("_src", String.valueOf(this.f50024l));
        map.put("_es", String.valueOf(this.f50025m));
        map.put("_fp", String.valueOf(this.f50026n));
        map.put("_pt", String.valueOf(this.f50027o));
        map.put("_aw", String.valueOf(this.f50028p));
        map.put("_wlc", String.valueOf(this.f50029q));
        map.put("_cmc", String.valueOf(this.f50030r));
        map.put(Constants.ScionAnalytics.PARAM_TOPIC, String.valueOf(this.f50031s));
        map.put("_t0", String.valueOf(this.f50032t));
        map.put("_t1", String.valueOf(this.f50033u));
        map.put("_t1l", String.valueOf(this.f50034v));
        map.put("_fpt", String.valueOf(this.f50035w));
        map.put("_t2", String.valueOf(this.f50036x));
        map.put("_t3", String.valueOf(this.f50037y));
        map.put("_sct", String.valueOf(this.f50038z));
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
