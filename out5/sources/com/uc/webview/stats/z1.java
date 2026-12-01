package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r d;
    public String b;
    public long c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("v8cachecheck");
        d = rVar;
        StatsManager.a(rVar);
    }

    public z1(String str, long j) {
        this.c = j;
        if (str == null || str.length() <= 128) {
            this.b = str;
        } else {
            this.b = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new z1(this.b, this.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.c) + h2.a(this.b) + 11;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_fname", str);
        map.put("_ssiz", String.valueOf(this.c));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 11;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("v8cachecheck", g());
    }
}
