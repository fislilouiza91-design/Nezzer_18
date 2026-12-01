package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d2 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49937m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f49939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f49944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f49945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f49946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f49947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f49948l;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("webrtc_stats");
        f49937m = rVar;
        StatsManager.a(rVar);
    }

    public d2(String str, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j22, long j23) {
        this.f49939c = j12;
        this.f49940d = j13;
        this.f49941e = j14;
        this.f49942f = j15;
        this.f49943g = j16;
        this.f49944h = j17;
        this.f49945i = j18;
        this.f49946j = j19;
        this.f49947k = j22;
        this.f49948l = j23;
        if (str == null || str.length() <= 64) {
            this.f49938b = str;
        } else {
            this.f49938b = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d2(this.f49938b, this.f49939c, this.f49940d, this.f49941e, this.f49942f, this.f49943g, this.f49944h, this.f49945i, this.f49946j, this.f49947k, this.f49948l);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49937m;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49948l) + h2.a(this.f49947k) + h2.a(this.f49946j) + h2.a(this.f49945i) + h2.a(this.f49944h) + h2.a(this.f49943g) + h2.a(this.f49942f) + h2.a(this.f49941e) + h2.a(this.f49940d) + h2.a(this.f49939c) + h2.a(this.f49938b) + 34;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49938b = null;
        this.f49939c = 0L;
        this.f49940d = 0L;
        this.f49941e = 0L;
        this.f49942f = 0L;
        this.f49943g = 0L;
        this.f49944h = 0L;
        this.f49945i = 0L;
        this.f49946j = 0L;
        this.f49947k = 0L;
        this.f49948l = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49938b;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        map.put("_cv", String.valueOf(this.f49939c));
        map.put("_ca", String.valueOf(this.f49940d));
        map.put("_cmd", String.valueOf(this.f49941e));
        map.put("_d1", String.valueOf(this.f49942f));
        map.put("_d2", String.valueOf(this.f49943g));
        map.put("_d3", String.valueOf(this.f49944h));
        map.put("_d4", String.valueOf(this.f49945i));
        map.put("_d5", String.valueOf(this.f49946j));
        map.put("_cp", String.valueOf(this.f49947k));
        map.put("_cd", String.valueOf(this.f49948l));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 34;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("webrtc_stats", g());
    }
}
