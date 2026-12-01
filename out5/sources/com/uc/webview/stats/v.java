package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r f;
    public String b;
    public String c;
    public String d;
    public long e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("cre_tpmk");
        f = rVar;
        StatsManager.a(rVar);
    }

    public v(String str, String str2, String str3, long j) {
        this.e = j;
        if (str != null && str.length() > 1024) {
            str = str.substring(0, 1024);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 1024) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 1024);
        }
        if (str3 == null || str3.length() <= 1024) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 1024);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new v(this.b, this.c, this.d, this.e);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 8;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_n", str);
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_f", str2);
        String str3 = this.d;
        map.put("_d", str3 != null ? str3 : "");
        map.put("_r", String.valueOf(this.e));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 8;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("cre_tpmk", g());
    }
}
