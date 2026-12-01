package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r f;
    public long b;
    public String c;
    public long d;
    public long e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("canvas_stats");
        f = rVar;
        StatsManager.a(rVar);
    }

    public n(long j, String str, long j2, long j3) {
        this.b = j;
        this.d = j2;
        this.e = j3;
        if (str == null || str.length() <= 64) {
            this.c = str;
        } else {
            this.c = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new n(this.b, this.c, this.d, this.e);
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
        this.c = null;
        this.d = 0L;
        this.e = 0L;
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
        map.put("_sm", String.valueOf(this.d));
        map.put("_pc", String.valueOf(this.e));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 12;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("canvas_stats", g());
    }
}
