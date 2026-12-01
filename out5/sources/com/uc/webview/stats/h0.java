package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r j;
    public String b;
    public String c;
    public String d;
    public long e;
    public String f;
    public long g;
    public String h;
    public String i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("jsi");
        j = rVar;
        StatsManager.a(rVar);
    }

    public h0(long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6) {
        this.e = j2;
        this.g = j3;
        if (str == null || str.length() <= 64) {
            this.b = str;
        } else {
            this.b = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 32) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 32);
        }
        if (str4 == null || str4.length() <= 16) {
            this.f = str4;
        } else {
            this.f = str4.substring(0, 16);
        }
        if (str5 == null || str5.length() <= 24) {
            this.h = str5;
        } else {
            this.h = str5.substring(0, 24);
        }
        if (str6 == null || str6.length() <= 32) {
            this.i = str6;
        } else {
            this.i = str6.substring(0, 32);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        return new h0(this.e, this.g, str, str2, str3, this.f, this.h, this.i);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 35;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = 0L;
        this.f = null;
        this.g = 0L;
        this.h = null;
        this.i = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_ebd", str);
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_prc", str2);
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_thr", str3);
        map.put("_jpv", String.valueOf(this.e));
        String str4 = this.f;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_jsv", str4);
        map.put("_jsvi", String.valueOf(this.g));
        String str5 = this.h;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_jsid", str5);
        String str6 = this.i;
        map.put("_aver", str6 != null ? str6 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 35;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("jsi", g());
    }
}
