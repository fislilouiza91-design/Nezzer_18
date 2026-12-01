package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49949s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f49951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f49956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f49957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f49958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f49959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f49960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f49961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f49962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f49963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f49964p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f49965q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f49966r;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("bfcache_v2");
        f49949s = rVar;
        StatsManager.a(rVar);
    }

    public f(long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j32) {
        this.f49950b = j12;
        this.f49951c = j13;
        this.f49952d = j14;
        this.f49953e = j15;
        this.f49954f = j16;
        this.f49955g = j17;
        this.f49956h = j18;
        this.f49957i = j19;
        this.f49958j = j22;
        this.f49959k = j23;
        this.f49960l = j24;
        this.f49961m = j25;
        this.f49962n = j26;
        this.f49963o = j27;
        this.f49964p = j28;
        this.f49965q = j29;
        this.f49966r = j32;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f(this.f49950b, this.f49951c, this.f49952d, this.f49953e, this.f49954f, this.f49955g, this.f49956h, this.f49957i, this.f49958j, this.f49959k, this.f49960l, this.f49961m, this.f49962n, this.f49963o, this.f49964p, this.f49965q, this.f49966r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49949s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49966r) + h2.a(this.f49965q) + h2.a(this.f49964p) + h2.a(this.f49963o) + h2.a(this.f49962n) + h2.a(this.f49961m) + h2.a(this.f49960l) + h2.a(this.f49959k) + h2.a(this.f49958j) + h2.a(this.f49957i) + h2.a(this.f49956h) + h2.a(this.f49955g) + h2.a(this.f49954f) + h2.a(this.f49953e) + h2.a(this.f49952d) + h2.a(this.f49951c) + h2.a(this.f49950b) + 51;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49950b = 0L;
        this.f49951c = 0L;
        this.f49952d = 0L;
        this.f49953e = 0L;
        this.f49954f = 0L;
        this.f49955g = 0L;
        this.f49956h = 0L;
        this.f49957i = 0L;
        this.f49958j = 0L;
        this.f49959k = 0L;
        this.f49960l = 0L;
        this.f49961m = 0L;
        this.f49962n = 0L;
        this.f49963o = 0L;
        this.f49964p = 0L;
        this.f49965q = 0L;
        this.f49966r = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_pv", String.valueOf(this.f49950b));
        map.put("_ec", String.valueOf(this.f49951c));
        map.put("_ns", String.valueOf(this.f49952d));
        map.put("_er", String.valueOf(this.f49953e));
        map.put("_fr", String.valueOf(this.f49954f));
        map.put("_rp", String.valueOf(this.f49955g));
        map.put("_sk", String.valueOf(this.f49956h));
        map.put("_nn", String.valueOf(this.f49957i));
        map.put("_ul", String.valueOf(this.f49958j));
        map.put("_rr", String.valueOf(this.f49959k));
        map.put("_bf", String.valueOf(this.f49960l));
        map.put("_hc", String.valueOf(this.f49961m));
        map.put("_mc", String.valueOf(this.f49962n));
        map.put("_pc", String.valueOf(this.f49963o));
        map.put("_rd", String.valueOf(this.f49964p));
        map.put("_ps", String.valueOf(this.f49965q));
        map.put("_pr", String.valueOf(this.f49966r));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 51;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("bfcache_v2", g());
    }
}
