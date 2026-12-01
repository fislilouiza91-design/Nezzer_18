package com.uc.webview.stats;

import com.google.firebase.messaging.Constants;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r T0;
    public long A;
    public long A0;
    public long B;
    public long B0;
    public long C;
    public long C0;
    public long D;
    public String D0;
    public long E;
    public long E0;
    public long F;
    public long F0;
    public long G;
    public long G0;
    public long H;
    public long H0;
    public long I;
    public String I0;
    public long J;
    public long J0;
    public String K;
    public long K0;
    public long L;
    public long L0;
    public long M;
    public long M0;
    public long N;
    public long N0;
    public long O;
    public long O0;
    public long P;
    public long P0;
    public long Q;
    public String Q0;
    public long R;
    public long R0;
    public long S;
    public long S0;
    public long T;
    public long U;
    public long V;
    public long W;
    public long X;
    public long Y;
    public long Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f50170a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50171b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f50172b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50173c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f50174c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50175d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f50176d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f50177e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f50178e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50179f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f50180f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f50181g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f50182g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50183h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f50184h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f50185i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f50186i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f50187j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f50188j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f50189k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f50190k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f50191l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f50192l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f50193m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f50194m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f50195n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f50196n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f50197o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f50198o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f50199p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f50200p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f50201q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f50202q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f50203r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f50204r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f50205s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f50206s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f50207t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public long f50208t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f50209u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public long f50210u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f50211v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f50212v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f50213w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public long f50214w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f50215x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public long f50216x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f50217y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public long f50218y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f50219z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f50220z0;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("media_stats");
        T0 = rVar;
        StatsManager.a(rVar);
    }

    public p0(long j12, long j13, long j14, String str, String str2, long j15, long j16, long j17, long j18, long j19, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, String str3, long j52, long j53, long j54, long j55, long j56, long j57, long j58, long j59, long j62, long j63, long j64, long j65, long j66, long j67, long j68, long j69, long j72, long j73, long j74, long j75, long j76, long j77, long j78, long j79, long j81, long j82, long j83, long j84, long j85, long j86, long j87, long j88, long j89, long j91, long j92, long j93, long j94, long j95, long j96, long j97, long j98, long j99, long j100, long j101, String str4, long j102, long j103, long j104, long j105, String str5, long j106, long j107, long j108, long j109, long j110, long j111, long j112, String str6, long j113, long j114) {
        this.f50171b = j12;
        this.f50173c = j13;
        this.f50175d = j14;
        this.f50181g = j15;
        this.f50183h = j16;
        this.f50185i = j17;
        this.f50187j = j18;
        this.f50189k = j19;
        this.f50191l = j22;
        this.f50193m = j23;
        this.f50195n = j24;
        this.f50197o = j25;
        this.f50199p = j26;
        this.f50201q = j27;
        this.f50203r = j28;
        this.f50205s = j29;
        this.f50207t = j32;
        this.f50209u = j33;
        this.f50211v = j34;
        this.f50213w = j35;
        this.f50215x = j36;
        this.f50217y = j37;
        this.f50219z = j38;
        this.A = j39;
        this.B = j40;
        this.C = j42;
        this.D = j43;
        this.E = j44;
        this.F = j45;
        this.G = j46;
        this.H = j47;
        this.I = j48;
        this.J = j49;
        this.L = j52;
        this.M = j53;
        this.N = j54;
        this.O = j55;
        this.P = j56;
        this.Q = j57;
        this.R = j58;
        this.S = j59;
        this.T = j62;
        this.U = j63;
        this.V = j64;
        this.W = j65;
        this.X = j66;
        this.Y = j67;
        this.Z = j68;
        this.f50170a0 = j69;
        this.f50172b0 = j72;
        this.f50174c0 = j73;
        this.f50176d0 = j74;
        this.f50178e0 = j75;
        this.f50180f0 = j76;
        this.f50182g0 = j77;
        this.f50184h0 = j78;
        this.f50186i0 = j79;
        this.f50188j0 = j81;
        this.f50190k0 = j82;
        this.f50192l0 = j83;
        this.f50194m0 = j84;
        this.f50196n0 = j85;
        this.f50198o0 = j86;
        this.f50200p0 = j87;
        this.f50202q0 = j88;
        this.f50204r0 = j89;
        this.f50206s0 = j91;
        this.f50208t0 = j92;
        this.f50210u0 = j93;
        this.f50212v0 = j94;
        this.f50214w0 = j95;
        this.f50216x0 = j96;
        this.f50218y0 = j97;
        this.f50220z0 = j98;
        this.A0 = j99;
        this.B0 = j100;
        this.C0 = j101;
        this.E0 = j102;
        this.F0 = j103;
        this.G0 = j104;
        this.H0 = j105;
        this.J0 = j106;
        this.K0 = j107;
        this.L0 = j108;
        this.M0 = j109;
        this.N0 = j110;
        this.O0 = j111;
        this.P0 = j112;
        this.R0 = j113;
        this.S0 = j114;
        if (str == null || str.length() <= 64) {
            this.f50177e = str;
        } else {
            this.f50177e = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.f50179f = str2;
        } else {
            this.f50179f = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.K = str3;
        } else {
            this.K = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 10) {
            this.D0 = str4;
        } else {
            this.D0 = str4.substring(0, 10);
        }
        if (str5 == null || str5.length() <= 10) {
            this.I0 = str5;
        } else {
            this.I0 = str5.substring(0, 10);
        }
        if (str6 == null || str6.length() <= 128) {
            this.Q0 = str6;
        } else {
            this.Q0 = str6.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new p0(this.f50171b, this.f50173c, this.f50175d, this.f50177e, this.f50179f, this.f50181g, this.f50183h, this.f50185i, this.f50187j, this.f50189k, this.f50191l, this.f50193m, this.f50195n, this.f50197o, this.f50199p, this.f50201q, this.f50203r, this.f50205s, this.f50207t, this.f50209u, this.f50211v, this.f50213w, this.f50215x, this.f50217y, this.f50219z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f50170a0, this.f50172b0, this.f50174c0, this.f50176d0, this.f50178e0, this.f50180f0, this.f50182g0, this.f50184h0, this.f50186i0, this.f50188j0, this.f50190k0, this.f50192l0, this.f50194m0, this.f50196n0, this.f50198o0, this.f50200p0, this.f50202q0, this.f50204r0, this.f50206s0, this.f50208t0, this.f50210u0, this.f50212v0, this.f50214w0, this.f50216x0, this.f50218y0, this.f50220z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.O0, this.P0, this.Q0, this.R0, this.S0);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return T0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.S0) + h2.a(this.R0) + h2.a(this.Q0) + h2.a(this.P0) + h2.a(this.O0) + h2.a(this.N0) + h2.a(this.M0) + h2.a(this.L0) + h2.a(this.K0) + h2.a(this.J0) + h2.a(this.I0) + h2.a(this.H0) + h2.a(this.G0) + h2.a(this.F0) + h2.a(this.E0) + h2.a(this.D0) + h2.a(this.C0) + h2.a(this.B0) + h2.a(this.A0) + h2.a(this.f50220z0) + h2.a(this.f50218y0) + h2.a(this.f50216x0) + h2.a(this.f50214w0) + h2.a(this.f50212v0) + h2.a(this.f50210u0) + h2.a(this.f50208t0) + h2.a(this.f50206s0) + h2.a(this.f50204r0) + h2.a(this.f50202q0) + h2.a(this.f50200p0) + h2.a(this.f50198o0) + h2.a(this.f50196n0) + h2.a(this.f50194m0) + h2.a(this.f50192l0) + h2.a(this.f50190k0) + h2.a(this.f50188j0) + h2.a(this.f50186i0) + h2.a(this.f50184h0) + h2.a(this.f50182g0) + h2.a(this.f50180f0) + h2.a(this.f50178e0) + h2.a(this.f50176d0) + h2.a(this.f50174c0) + h2.a(this.f50172b0) + h2.a(this.f50170a0) + h2.a(this.Z) + h2.a(this.Y) + h2.a(this.X) + h2.a(this.W) + h2.a(this.V) + h2.a(this.U) + h2.a(this.T) + h2.a(this.S) + h2.a(this.R) + h2.a(this.Q) + h2.a(this.P) + h2.a(this.O) + h2.a(this.N) + h2.a(this.M) + h2.a(this.L) + h2.a(this.K) + h2.a(this.J) + h2.a(this.I) + h2.a(this.H) + h2.a(this.G) + h2.a(this.F) + h2.a(this.E) + h2.a(this.D) + h2.a(this.C) + h2.a(this.B) + h2.a(this.A) + h2.a(this.f50219z) + h2.a(this.f50217y) + h2.a(this.f50215x) + h2.a(this.f50213w) + h2.a(this.f50211v) + h2.a(this.f50209u) + h2.a(this.f50207t) + h2.a(this.f50205s) + h2.a(this.f50203r) + h2.a(this.f50201q) + h2.a(this.f50199p) + h2.a(this.f50197o) + h2.a(this.f50195n) + h2.a(this.f50193m) + h2.a(this.f50191l) + h2.a(this.f50189k) + h2.a(this.f50187j) + h2.a(this.f50185i) + h2.a(this.f50183h) + h2.a(this.f50181g) + h2.a(this.f50179f) + h2.a(this.f50177e) + h2.a(this.f50175d) + h2.a(this.f50173c) + h2.a(this.f50171b) + 353;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50171b = 0L;
        this.f50173c = 0L;
        this.f50175d = 0L;
        this.f50177e = null;
        this.f50179f = null;
        this.f50181g = 0L;
        this.f50183h = 0L;
        this.f50185i = 0L;
        this.f50187j = 0L;
        this.f50189k = 0L;
        this.f50191l = 0L;
        this.f50193m = 0L;
        this.f50195n = 0L;
        this.f50197o = 0L;
        this.f50199p = 0L;
        this.f50201q = 0L;
        this.f50203r = 0L;
        this.f50205s = 0L;
        this.f50207t = 0L;
        this.f50209u = 0L;
        this.f50211v = 0L;
        this.f50213w = 0L;
        this.f50215x = 0L;
        this.f50217y = 0L;
        this.f50219z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.G = 0L;
        this.H = 0L;
        this.I = 0L;
        this.J = 0L;
        this.K = null;
        this.L = 0L;
        this.M = 0L;
        this.N = 0L;
        this.O = 0L;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.S = 0L;
        this.T = 0L;
        this.U = 0L;
        this.V = 0L;
        this.W = 0L;
        this.X = 0L;
        this.Y = 0L;
        this.Z = 0L;
        this.f50170a0 = 0L;
        this.f50172b0 = 0L;
        this.f50174c0 = 0L;
        this.f50176d0 = 0L;
        this.f50178e0 = 0L;
        this.f50180f0 = 0L;
        this.f50182g0 = 0L;
        this.f50184h0 = 0L;
        this.f50186i0 = 0L;
        this.f50188j0 = 0L;
        this.f50190k0 = 0L;
        this.f50192l0 = 0L;
        this.f50194m0 = 0L;
        this.f50196n0 = 0L;
        this.f50198o0 = 0L;
        this.f50200p0 = 0L;
        this.f50202q0 = 0L;
        this.f50204r0 = 0L;
        this.f50206s0 = 0L;
        this.f50208t0 = 0L;
        this.f50210u0 = 0L;
        this.f50212v0 = 0L;
        this.f50214w0 = 0L;
        this.f50216x0 = 0L;
        this.f50218y0 = 0L;
        this.f50220z0 = 0L;
        this.A0 = 0L;
        this.B0 = 0L;
        this.C0 = 0L;
        this.D0 = null;
        this.E0 = 0L;
        this.F0 = 0L;
        this.G0 = 0L;
        this.H0 = 0L;
        this.I0 = null;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0L;
        this.Q0 = null;
        this.R0 = 0L;
        this.S0 = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_t3", String.valueOf(this.f50171b));
        map.put("_t3n", String.valueOf(this.f50173c));
        map.put("_blob", String.valueOf(this.f50175d));
        String str = this.f50177e;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        String str2 = this.f50179f;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_src", str2);
        map.put(Constants.ScionAnalytics.PARAM_TOPIC, String.valueOf(this.f50181g));
        map.put("_errt", String.valueOf(this.f50183h));
        map.put("_errc", String.valueOf(this.f50185i));
        map.put("_erre", String.valueOf(this.f50187j));
        map.put("_ket", String.valueOf(this.f50189k));
        map.put("_kec", String.valueOf(this.f50191l));
        map.put("_kee", String.valueOf(this.f50193m));
        map.put("_cv", String.valueOf(this.f50195n));
        map.put("_tm", String.valueOf(this.f50197o));
        map.put("_td", String.valueOf(this.f50199p));
        map.put("_tdn", String.valueOf(this.f50201q));
        map.put("_pr", String.valueOf(this.f50203r));
        map.put("_dur", String.valueOf(this.f50205s));
        map.put("_pd", String.valueOf(this.f50207t));
        map.put("_sc", String.valueOf(this.f50209u));
        map.put("_st", String.valueOf(this.f50211v));
        map.put("_bc", String.valueOf(this.f50213w));
        map.put("_bt", String.valueOf(this.f50215x));
        map.put("_pt", String.valueOf(this.f50217y));
        map.put("_t0", String.valueOf(this.f50219z));
        map.put("_gcf", String.valueOf(this.A));
        map.put("_bk", String.valueOf(this.B));
        map.put("_ap", String.valueOf(this.C));
        map.put("_mss", String.valueOf(this.D));
        map.put("_ctr", String.valueOf(this.E));
        map.put("_at", String.valueOf(this.F));
        map.put("_mt", String.valueOf(this.G));
        map.put("_aty", String.valueOf(this.H));
        map.put("_lp", String.valueOf(this.I));
        map.put("_fr", String.valueOf(this.J));
        String str3 = this.K;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_ver", str3);
        map.put("_rhp", String.valueOf(this.L));
        map.put("_ucf", String.valueOf(this.M));
        map.put("_tp", String.valueOf(this.N));
        map.put("_ts", String.valueOf(this.O));
        map.put("_tpp", String.valueOf(this.P));
        map.put("_tpp2", String.valueOf(this.Q));
        map.put("_dl", String.valueOf(this.R));
        map.put("_vm", String.valueOf(this.S));
        map.put("_sf", String.valueOf(this.T));
        map.put("_se", String.valueOf(this.U));
        map.put("_af", String.valueOf(this.V));
        map.put("_ef", String.valueOf(this.W));
        map.put("_cf", String.valueOf(this.X));
        map.put("_ef1", String.valueOf(this.Y));
        map.put("_cf1", String.valueOf(this.Z));
        map.put("_lw", String.valueOf(this.f50170a0));
        map.put("_lh", String.valueOf(this.f50172b0));
        map.put("_adt", String.valueOf(this.f50174c0));
        map.put("_adtd", String.valueOf(this.f50176d0));
        map.put("_rt", String.valueOf(this.f50178e0));
        map.put("_bc2", String.valueOf(this.f50180f0));
        map.put("_bt2", String.valueOf(this.f50182g0));
        map.put("_upr", String.valueOf(this.f50184h0));
        map.put("_upt", String.valueOf(this.f50186i0));
        map.put("_csv", String.valueOf(this.f50188j0));
        map.put("_csv1", String.valueOf(this.f50190k0));
        map.put("_usm", String.valueOf(this.f50192l0));
        map.put("_udmc", String.valueOf(this.f50194m0));
        map.put("_pl", String.valueOf(this.f50196n0));
        map.put("_wt", String.valueOf(this.f50198o0));
        map.put("_efc", String.valueOf(this.f50200p0));
        map.put("_efct", String.valueOf(this.f50202q0));
        map.put("_jsc", String.valueOf(this.f50204r0));
        map.put("_th", String.valueOf(this.f50206s0));
        map.put("_ce", String.valueOf(this.f50208t0));
        map.put("_hb", String.valueOf(this.f50210u0));
        map.put("_hbr", String.valueOf(this.f50212v0));
        map.put("_el", String.valueOf(this.f50214w0));
        map.put("_cl", String.valueOf(this.f50216x0));
        map.put("_ef3", String.valueOf(this.f50218y0));
        map.put("_cf3", String.valueOf(this.f50220z0));
        map.put("_sd", String.valueOf(this.A0));
        map.put("_sd2", String.valueOf(this.B0));
        map.put("_ib", String.valueOf(this.C0));
        String str4 = this.D0;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_bid", str4);
        map.put("_unca", String.valueOf(this.E0));
        map.put("_jsf", String.valueOf(this.F0));
        map.put("_cvc", String.valueOf(this.G0));
        map.put("_nafr", String.valueOf(this.H0));
        String str5 = this.I0;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_fd", str5);
        map.put("_mini", String.valueOf(this.J0));
        map.put("_fbm", String.valueOf(this.K0));
        map.put("_kp", String.valueOf(this.L0));
        map.put("_ef2", String.valueOf(this.M0));
        map.put("_sc2", String.valueOf(this.N0));
        map.put("_psmt", String.valueOf(this.O0));
        map.put("_prd", String.valueOf(this.P0));
        String str6 = this.Q0;
        map.put("_pu", str6 != null ? str6 : "");
        map.put("_jref", String.valueOf(this.R0));
        map.put("_fh", String.valueOf(this.S0));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 353;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("media_stats", g());
    }
}
