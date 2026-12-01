package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r j;
    public String b;
    public String c;
    public String d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("embed_req");
        j = rVar;
        StatsManager.a(rVar);
    }

    public b0(String str, String str2, String str3, long j2, long j3, long j4, long j5, long j6) {
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = j6;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.b = str;
        if (str2 != null && str2.length() > 32) {
            str2 = str2.substring(0, 32);
        }
        this.c = str2;
        if (str3 == null || str3.length() <= 32) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 32);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 16;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_t", str2);
        String str3 = this.d;
        map.put("_v", str3 != null ? str3 : "");
        map.put("_m", String.valueOf(this.e));
        map.put("_c", String.valueOf(this.f));
        map.put("_s", String.valueOf(this.g));
        map.put("_w", String.valueOf(this.h));
        map.put("_e", String.valueOf(this.i));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 16;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("embed_req", g());
    }
}
