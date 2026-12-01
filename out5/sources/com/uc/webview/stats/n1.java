package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r g;
    public String b;
    public long c;
    public long d;
    public long e;
    public String f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("snapsh_creat");
        g = rVar;
        StatsManager.a(rVar);
    }

    public n1(String str, long j, long j2, long j3, String str2) {
        this.c = j;
        this.d = j2;
        this.e = j3;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 128) {
            this.f = str2;
        } else {
            this.f = str2.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new n1(this.b, this.c, this.d, this.e, this.f);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 25;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = null;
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
        map.put("_usnap", String.valueOf(this.c));
        map.put("_ccti", String.valueOf(this.d));
        map.put("_ccre", String.valueOf(this.e));
        String str2 = this.f;
        map.put("_surl", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 25;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("snapsh_creat", g());
    }
}
