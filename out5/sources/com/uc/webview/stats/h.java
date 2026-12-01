package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r e;
    public long b;
    public long c;
    public String d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("bfcache_w");
        e = rVar;
        StatsManager.a(rVar);
    }

    public h(String str, long j, long j2) {
        this.b = j;
        this.c = j2;
        if (str == null || str.length() <= 128) {
            this.d = str;
        } else {
            this.d = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new h(this.d, this.b, this.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 6;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_c", String.valueOf(this.b));
        map.put("_m", String.valueOf(this.c));
        String str = this.d;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 6;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("bfcache_w", g());
    }
}
