package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r g;
    public String b;
    public long c;
    public long d;
    public long e;
    public long f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("snapsh_init");
        g = rVar;
        StatsManager.a(rVar);
    }

    public p1(long j, long j2, long j3, long j4, String str) {
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        if (str == null || str.length() <= 128) {
            this.b = str;
        } else {
            this.b = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new p1(this.c, this.d, this.e, this.f, this.b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 24;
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
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_key", str);
        map.put("_ssiz", String.valueOf(this.c));
        map.put("_siti", String.valueOf(this.d));
        map.put("_sire", String.valueOf(this.e));
        map.put("_sibd", String.valueOf(this.f));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 24;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("snapsh_init", g());
    }
}
