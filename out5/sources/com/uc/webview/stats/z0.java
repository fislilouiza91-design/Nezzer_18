package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r f;
    public long b;
    public long c;
    public long d;
    public long e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("prerender_v0");
        f = rVar;
        StatsManager.a(rVar);
    }

    public z0(long j, long j2, long j3, long j4) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new z0(this.b, this.c, this.d, this.e);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 12;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ps", String.valueOf(this.b));
        map.put("_pr", String.valueOf(this.c));
        map.put("_rs", String.valueOf(this.d));
        map.put("_pt", String.valueOf(this.e));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 12;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("prerender_v0", g());
    }
}
