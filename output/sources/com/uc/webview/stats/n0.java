package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50137s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f50143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f50145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f50146j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f50147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f50148l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f50149m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f50150n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f50151o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f50152p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f50153q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f50154r;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("lottie_stats");
        f50137s = rVar;
        StatsManager.a(rVar);
    }

    public n0(String str, String str2, String str3, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j22, long j23, long j24, long j25, long j26, long j27) {
        this.f50141e = j12;
        this.f50142f = j13;
        this.f50143g = j14;
        this.f50144h = j15;
        this.f50145i = j16;
        this.f50146j = j17;
        this.f50147k = j18;
        this.f50148l = j19;
        this.f50149m = j22;
        this.f50150n = j23;
        this.f50151o = j24;
        this.f50152p = j25;
        this.f50153q = j26;
        this.f50154r = j27;
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.f50138b = str;
        if (str2 == null || str2.length() <= 64) {
            this.f50139c = str2;
        } else {
            this.f50139c = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 128) {
            this.f50140d = str3;
        } else {
            this.f50140d = str3.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new n0(this.f50138b, this.f50139c, this.f50140d, this.f50141e, this.f50142f, this.f50143g, this.f50144h, this.f50145i, this.f50146j, this.f50147k, this.f50148l, this.f50149m, this.f50150n, this.f50151o, this.f50152p, this.f50153q, this.f50154r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50137s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50154r) + h2.a(this.f50153q) + h2.a(this.f50152p) + h2.a(this.f50151o) + h2.a(this.f50150n) + h2.a(this.f50149m) + h2.a(this.f50148l) + h2.a(this.f50147k) + h2.a(this.f50146j) + h2.a(this.f50145i) + h2.a(this.f50144h) + h2.a(this.f50143g) + h2.a(this.f50142f) + h2.a(this.f50141e) + h2.a(this.f50140d) + h2.a(this.f50139c) + h2.a(this.f50138b) + 53;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50138b = null;
        this.f50139c = null;
        this.f50140d = null;
        this.f50141e = 0L;
        this.f50142f = 0L;
        this.f50143g = 0L;
        this.f50144h = 0L;
        this.f50145i = 0L;
        this.f50146j = 0L;
        this.f50147k = 0L;
        this.f50148l = 0L;
        this.f50149m = 0L;
        this.f50150n = 0L;
        this.f50151o = 0L;
        this.f50152p = 0L;
        this.f50153q = 0L;
        this.f50154r = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50138b;
        if (str == null) {
            str = "";
        }
        map.put("_ver", str);
        String str2 = this.f50139c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_sv", str2);
        String str3 = this.f50140d;
        map.put("_url", str3 != null ? str3 : "");
        map.put("_jl", String.valueOf(this.f50141e));
        map.put("_js", String.valueOf(this.f50142f));
        map.put("_ja", String.valueOf(this.f50143g));
        map.put("_al", String.valueOf(this.f50144h));
        map.put("_bs", String.valueOf(this.f50145i));
        map.put("_dd", String.valueOf(this.f50146j));
        map.put("_id", String.valueOf(this.f50147k));
        map.put("_fd", String.valueOf(this.f50148l));
        map.put("_ff", String.valueOf(this.f50149m));
        map.put("_t2", String.valueOf(this.f50150n));
        map.put("_fr", String.valueOf(this.f50151o));
        map.put("_ex", String.valueOf(this.f50152p));
        map.put("_ac", String.valueOf(this.f50153q));
        map.put("_rr", String.valueOf(this.f50154r));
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
