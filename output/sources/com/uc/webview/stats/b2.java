package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b2 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r G;
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f49897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f49898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f49899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f49900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f49901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f49902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f49903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f49904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f49905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f49906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f49907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f49908s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f49909t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f49910u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f49911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f49912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f49913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f49914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f49915z;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("v8stat");
        G = rVar;
        StatsManager.a(rVar);
    }

    public b2(String str, String str2, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j42, long j43, long j44, long j45) {
        this.f49893d = j12;
        this.f49894e = j13;
        this.f49895f = j14;
        this.f49896g = j15;
        this.f49897h = j16;
        this.f49898i = j17;
        this.f49899j = j18;
        this.f49900k = j19;
        this.f49901l = j22;
        this.f49902m = j23;
        this.f49903n = j24;
        this.f49904o = j25;
        this.f49905p = j26;
        this.f49906q = j27;
        this.f49907r = j28;
        this.f49908s = j29;
        this.f49909t = j32;
        this.f49910u = j33;
        this.f49911v = j34;
        this.f49912w = j35;
        this.f49913x = j36;
        this.f49914y = j37;
        this.f49915z = j38;
        this.A = j39;
        this.B = j40;
        this.C = j42;
        this.D = j43;
        this.E = j44;
        this.F = j45;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f49891b = str;
        if (str2 == null || str2.length() <= 96) {
            this.f49892c = str2;
        } else {
            this.f49892c = str2.substring(0, 96);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b2(this.f49891b, this.f49892c, this.f49893d, this.f49894e, this.f49895f, this.f49896g, this.f49897h, this.f49898i, this.f49899j, this.f49900k, this.f49901l, this.f49902m, this.f49903n, this.f49904o, this.f49905p, this.f49906q, this.f49907r, this.f49908s, this.f49909t, this.f49910u, this.f49911v, this.f49912w, this.f49913x, this.f49914y, this.f49915z, this.A, this.B, this.C, this.D, this.E, this.F);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return G;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.F) + h2.a(this.E) + h2.a(this.D) + h2.a(this.C) + h2.a(this.B) + h2.a(this.A) + h2.a(this.f49915z) + h2.a(this.f49914y) + h2.a(this.f49913x) + h2.a(this.f49912w) + h2.a(this.f49911v) + h2.a(this.f49910u) + h2.a(this.f49909t) + h2.a(this.f49908s) + h2.a(this.f49907r) + h2.a(this.f49906q) + h2.a(this.f49905p) + h2.a(this.f49904o) + h2.a(this.f49903n) + h2.a(this.f49902m) + h2.a(this.f49901l) + h2.a(this.f49900k) + h2.a(this.f49899j) + h2.a(this.f49898i) + h2.a(this.f49897h) + h2.a(this.f49896g) + h2.a(this.f49895f) + h2.a(this.f49894e) + h2.a(this.f49893d) + h2.a(this.f49892c) + h2.a(this.f49891b) + 119;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49891b = null;
        this.f49892c = null;
        this.f49893d = 0L;
        this.f49894e = 0L;
        this.f49895f = 0L;
        this.f49896g = 0L;
        this.f49897h = 0L;
        this.f49898i = 0L;
        this.f49899j = 0L;
        this.f49900k = 0L;
        this.f49901l = 0L;
        this.f49902m = 0L;
        this.f49903n = 0L;
        this.f49904o = 0L;
        this.f49905p = 0L;
        this.f49906q = 0L;
        this.f49907r = 0L;
        this.f49908s = 0L;
        this.f49909t = 0L;
        this.f49910u = 0L;
        this.f49911v = 0L;
        this.f49912w = 0L;
        this.f49913x = 0L;
        this.f49914y = 0L;
        this.f49915z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49891b;
        if (str == null) {
            str = "";
        }
        map.put("_purl", str);
        String str2 = this.f49892c;
        map.put("_jurl", str2 != null ? str2 : "");
        long j12 = this.f49893d;
        if (0 != j12) {
            map.put("_js", Long.toString(j12));
        }
        long j13 = this.f49894e;
        if (0 != j13) {
            map.put("_ctc", Long.toString(j13));
        }
        long j14 = this.f49895f;
        if (0 != j14) {
            map.put("_hmc", Long.toString(j14));
        }
        long j15 = this.f49896g;
        if (0 != j15) {
            map.put("_tcc", Long.toString(j15));
        }
        long j16 = this.f49897h;
        if (0 != j16) {
            map.put("_hcc", Long.toString(j16));
        }
        long j17 = this.f49898i;
        if (0 != j17) {
            map.put("_tuc", Long.toString(j17));
        }
        long j18 = this.f49899j;
        if (0 != j18) {
            map.put("_huc", Long.toString(j18));
        }
        long j19 = this.f49900k;
        if (0 != j19) {
            map.put("_ncc", Long.toString(j19));
        }
        long j22 = this.f49901l;
        if (0 != j22) {
            map.put("_hac", Long.toString(j22));
        }
        long j23 = this.f49902m;
        if (0 != j23) {
            map.put("_afl", Long.toString(j23));
        }
        long j24 = this.f49903n;
        if (0 != j24) {
            map.put("_ccs", Long.toString(j24));
        }
        long j25 = this.f49904o;
        if (0 != j25) {
            map.put("_ucs", Long.toString(j25));
        }
        long j26 = this.f49905p;
        if (0 != j26) {
            map.put("_pp", Long.toString(j26));
        }
        long j27 = this.f49906q;
        if (0 != j27) {
            map.put("_cc", Long.toString(j27));
        }
        long j28 = this.f49907r;
        if (0 != j28) {
            map.put("_ccc", Long.toString(j28));
        }
        long j29 = this.f49908s;
        if (0 != j29) {
            map.put("_ccu", Long.toString(j29));
        }
        long j32 = this.f49909t;
        if (0 != j32) {
            map.put("_ccp", Long.toString(j32));
        }
        long j33 = this.f49910u;
        if (0 != j33) {
            map.put("_ct", Long.toString(j33));
        }
        long j34 = this.f49911v;
        if (0 != j34) {
            map.put("_co", Long.toString(j34));
        }
        long j35 = this.f49912w;
        if (0 != j35) {
            map.put("_con", Long.toString(j35));
        }
        long j36 = this.f49913x;
        if (0 != j36) {
            map.put("_rs", Long.toString(j36));
        }
        long j37 = this.f49914y;
        if (0 != j37) {
            map.put("_rc", Long.toString(j37));
        }
        long j38 = this.f49915z;
        if (0 != j38) {
            map.put("_rc_o", Long.toString(j38));
        }
        long j39 = this.A;
        if (0 != j39) {
            map.put("_mt", Long.toString(j39));
        }
        long j40 = this.B;
        if (0 != j40) {
            map.put("_mt_o", Long.toString(j40));
        }
        long j42 = this.C;
        if (0 != j42) {
            map.put("_mg", Long.toString(j42));
        }
        long j43 = this.D;
        if (0 != j43) {
            map.put("_mgn", Long.toString(j43));
        }
        long j44 = this.E;
        if (0 != j44) {
            map.put("_cwt", Long.toString(j44));
        }
        long j45 = this.F;
        if (0 != j45) {
            map.put("_cin", Long.toString(j45));
        }
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 119;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("v8stat", g());
    }
}
