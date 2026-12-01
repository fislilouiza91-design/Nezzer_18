package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50284s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f50290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f50291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f50292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f50293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f50294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f50295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f50296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f50297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f50298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f50299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f50300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f50301r;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("v8aot");
        f50284s = rVar;
        StatsManager.a(rVar);
    }

    public x1(long j12, long j13, long j14, long j15, long j16, long j17, String str, long j18, long j19, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29) {
        this.f50285b = j12;
        this.f50286c = j13;
        this.f50287d = j14;
        this.f50288e = j15;
        this.f50289f = j16;
        this.f50290g = j17;
        this.f50292i = j18;
        this.f50293j = j19;
        this.f50294k = j22;
        this.f50295l = j23;
        this.f50296m = j24;
        this.f50297n = j25;
        this.f50298o = j26;
        this.f50299p = j27;
        this.f50300q = j28;
        this.f50301r = j29;
        if (str == null || str.length() <= 128) {
            this.f50291h = str;
        } else {
            this.f50291h = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new x1(this.f50285b, this.f50286c, this.f50287d, this.f50288e, this.f50289f, this.f50290g, this.f50291h, this.f50292i, this.f50293j, this.f50294k, this.f50295l, this.f50296m, this.f50297n, this.f50298o, this.f50299p, this.f50300q, this.f50301r);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50284s;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50301r) + h2.a(this.f50300q) + h2.a(this.f50299p) + h2.a(this.f50298o) + h2.a(this.f50297n) + h2.a(this.f50296m) + h2.a(this.f50295l) + h2.a(this.f50294k) + h2.a(this.f50293j) + h2.a(this.f50292i) + h2.a(this.f50291h) + h2.a(this.f50290g) + h2.a(this.f50289f) + h2.a(this.f50288e) + h2.a(this.f50287d) + h2.a(this.f50286c) + h2.a(this.f50285b) + 72;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50285b = 0L;
        this.f50286c = 0L;
        this.f50287d = 0L;
        this.f50288e = 0L;
        this.f50289f = 0L;
        this.f50290g = 0L;
        this.f50291h = null;
        this.f50292i = 0L;
        this.f50293j = 0L;
        this.f50294k = 0L;
        this.f50295l = 0L;
        this.f50296m = 0L;
        this.f50297n = 0L;
        this.f50298o = 0L;
        this.f50299p = 0L;
        this.f50300q = 0L;
        this.f50301r = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        long j12 = this.f50285b;
        if (0 != j12) {
            map.put("_tal", Long.toString(j12));
        }
        long j13 = this.f50286c;
        if (0 != j13) {
            map.put("_suc", Long.toString(j13));
        }
        long j14 = this.f50287d;
        if (0 != j14) {
            map.put("_neww", Long.toString(j14));
        }
        long j15 = this.f50288e;
        if (0 != j15) {
            map.put("_otal", Long.toString(j15));
        }
        long j16 = this.f50289f;
        if (0 != j16) {
            map.put("_osuc", Long.toString(j16));
        }
        long j17 = this.f50290g;
        if (0 != j17) {
            map.put("_oupd", Long.toString(j17));
        }
        String str = this.f50291h;
        if (str != null && !str.isEmpty()) {
            map.put("_purl", this.f50291h);
        }
        long j18 = this.f50292i;
        if (0 != j18) {
            map.put("_js", Long.toString(j18));
        }
        long j19 = this.f50293j;
        if (0 != j19) {
            map.put("_ctc", Long.toString(j19));
        }
        long j22 = this.f50294k;
        if (0 != j22) {
            map.put("_hmc", Long.toString(j22));
        }
        long j23 = this.f50295l;
        if (0 != j23) {
            map.put("_tcc", Long.toString(j23));
        }
        long j24 = this.f50296m;
        if (0 != j24) {
            map.put("_hcc", Long.toString(j24));
        }
        long j25 = this.f50297n;
        if (0 != j25) {
            map.put("_tuc", Long.toString(j25));
        }
        long j26 = this.f50298o;
        if (0 != j26) {
            map.put("_huc", Long.toString(j26));
        }
        long j27 = this.f50299p;
        if (0 != j27) {
            map.put("_ncc", Long.toString(j27));
        }
        long j28 = this.f50300q;
        if (0 != j28) {
            map.put("_hac", Long.toString(j28));
        }
        long j29 = this.f50301r;
        if (0 != j29) {
            map.put("_afl", Long.toString(j29));
        }
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 72;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("v8aot", g());
    }
}
