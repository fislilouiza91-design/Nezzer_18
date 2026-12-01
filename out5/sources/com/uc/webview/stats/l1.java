package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r e;
    public long b;
    public long c;
    public long d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("shader_cache");
        e = rVar;
        StatsManager.a(rVar);
    }

    public l1(long j, long j2, long j3) {
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new l1(this.b, this.c, this.d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 13;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_hit", String.valueOf(this.b));
        map.put("_use", String.valueOf(this.c));
        map.put("_time", String.valueOf(this.d));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 13;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("shader_cache", g());
    }

    public l1(long j, long j2, long j3, int i) {
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
