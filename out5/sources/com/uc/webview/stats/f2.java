package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f2 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r h;
    public String b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("wpk_pv");
        h = rVar;
        StatsManager.a(rVar);
    }

    public f2(String str, long j, long j2, long j3, long j4, long j5) {
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        if (str == null || str.length() <= 128) {
            this.b = str;
        } else {
            this.b = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f2(this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return h;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 21;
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
        this.g = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_url", str);
        map.put("_src", String.valueOf(this.c));
        map.put("_pt", String.valueOf(this.d));
        map.put("_nt", String.valueOf(this.e));
        map.put("_t0", String.valueOf(this.f));
        map.put("_mct", String.valueOf(this.g));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 21;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("wpk_pv", g());
    }
}
