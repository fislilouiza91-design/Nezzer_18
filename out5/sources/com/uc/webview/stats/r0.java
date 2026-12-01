package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r g;
    public long b;
    public long c;
    public long d;
    public long e;
    public String f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("pass_fail");
        g = rVar;
        StatsManager.a(rVar);
    }

    public r0(long j, long j2, long j3, long j4, String str) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        if (str == null || str.length() <= 64) {
            this.f = str;
        } else {
            this.f = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new r0(this.b, this.c, this.d, this.e, this.f);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 10;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_r", String.valueOf(this.b));
        map.put("_o", String.valueOf(this.c));
        map.put("_s", String.valueOf(this.d));
        map.put("_n", String.valueOf(this.e));
        String str = this.f;
        if (str == null) {
            str = "";
        }
        map.put("_m", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 10;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("pass_fail", g());
    }
}
