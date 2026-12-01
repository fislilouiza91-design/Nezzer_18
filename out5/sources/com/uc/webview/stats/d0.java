package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r g;
    public long b;
    public String c;
    public String d;
    public String e;
    public String f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("ext_img");
        g = rVar;
        StatsManager.a(rVar);
    }

    public d0(String str, String str2, String str3, String str4, long j) {
        this.b = j;
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.c = str;
        if (str2 == null || str2.length() <= 64) {
            this.d = str2;
        } else {
            this.d = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.e = str3;
        } else {
            this.e = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f = str4;
        } else {
            this.f = str4.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d0(this.c, this.d, this.e, this.f, this.b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 21;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ret", String.valueOf(this.b));
        String str = this.c;
        if (str == null) {
            str = "";
        }
        map.put("_ver", str);
        String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_fmt", str2);
        String str3 = this.e;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_ext", str3);
        String str4 = this.f;
        map.put("_mime", str4 != null ? str4 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 21;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("ext_img", g());
    }
}
