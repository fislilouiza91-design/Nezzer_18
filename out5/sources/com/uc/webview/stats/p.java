package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r j;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public String i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("capture_stat");
        j = rVar;
        StatsManager.a(rVar);
    }

    public p(long j2, long j3, long j4, long j5, long j6, long j7, long j8, String str) {
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        if (str == null || str.length() <= 64) {
            this.i = str;
        } else {
            this.i = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new p(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 26;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_fs", String.valueOf(this.b));
        map.put("_pdf", String.valueOf(this.c));
        map.put("_dom", String.valueOf(this.d));
        map.put("_bf", String.valueOf(this.e));
        map.put("_st", String.valueOf(this.f));
        map.put("_ct", String.valueOf(this.g));
        map.put("_dl", String.valueOf(this.h));
        String str = this.i;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 26;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("capture_stat", g());
    }
}
