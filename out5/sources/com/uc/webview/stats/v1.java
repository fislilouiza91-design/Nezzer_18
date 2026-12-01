package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r f;
    public String b;
    public String c;
    public String d;
    public String e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("und_s");
        f = rVar;
        StatsManager.a(rVar);
    }

    public v1(String str, String str2, String str3, String str4) {
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 1024) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 1024);
        }
        if (str3 == null || str3.length() <= 4096) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 4096);
        }
        if (str4 == null || str4.length() <= 4096) {
            this.e = str4;
        } else {
            this.e = str4.substring(0, 4096);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new v1(this.b, this.c, this.d, this.e);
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
        this.e = null;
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
        map.put("_u", str2);
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_r", str3);
        String str4 = this.e;
        map.put("_e", str4 != null ? str4 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 8;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("und_s", g());
    }
}
