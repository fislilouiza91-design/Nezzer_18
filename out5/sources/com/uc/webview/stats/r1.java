package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r e;
    public String b;
    public String c;
    public long d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("snapsh_load");
        e = rVar;
        StatsManager.a(rVar);
    }

    public r1(String str, String str2, long j) {
        this.d = j;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 128) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new r1(this.b, this.c, this.d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 15;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_skey", str);
        String str2 = this.c;
        map.put("_surl", str2 != null ? str2 : "");
        map.put("_slre", String.valueOf(this.d));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 15;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("snapsh_load", g());
    }
}
