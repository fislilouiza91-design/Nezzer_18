package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r e;
    public long b;
    public String c;
    public long d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("ac_stats");
        e = rVar;
        StatsManager.a(rVar);
    }

    public b(String str, long j, long j2) {
        this.b = j;
        this.d = j2;
        if (str == null || str.length() <= 64) {
            this.c = str;
        } else {
            this.c = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b(this.c, this.b, this.d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 9;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = null;
        this.d = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ac", String.valueOf(this.b));
        String str = this.c;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        map.put("_dc", String.valueOf(this.d));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 9;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("ac_stats", g());
    }
}
