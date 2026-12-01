package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d2 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r m;
    public String b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("webrtc_stats");
        m = rVar;
        StatsManager.a(rVar);
    }

    public d2(String str, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = j6;
        this.i = j7;
        this.j = j8;
        this.k = j9;
        this.l = j10;
        if (str == null || str.length() <= 64) {
            this.b = str;
        } else {
            this.b = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return m;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.l) + h2.a(this.k) + h2.a(this.j) + h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 34;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        map.put("_cv", String.valueOf(this.c));
        map.put("_ca", String.valueOf(this.d));
        map.put("_cmd", String.valueOf(this.e));
        map.put("_d1", String.valueOf(this.f));
        map.put("_d2", String.valueOf(this.g));
        map.put("_d3", String.valueOf(this.h));
        map.put("_d4", String.valueOf(this.i));
        map.put("_d5", String.valueOf(this.j));
        map.put("_cp", String.valueOf(this.k));
        map.put("_cd", String.valueOf(this.l));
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
