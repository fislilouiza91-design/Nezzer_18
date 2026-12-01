package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r j;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public long h;
    public long i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("block_subres");
        j = rVar;
        StatsManager.a(rVar);
    }

    public l(long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6) {
        this.h = j2;
        this.i = j3;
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
        if (str3 == null || str3.length() <= 64) {
            this.d = str3;
        } else {
            this.d = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.e = str4;
        } else {
            this.e = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.f = str5;
        } else {
            this.f = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.g = str6;
        } else {
            this.g = str6.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new l(this.h, this.i, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.i) + h2.a(this.h) + h2.a(this.g) + h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 28;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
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
        map.put("_rule", str);
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_url", str2);
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_suf", str3);
        String str4 = this.e;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_mt", str4);
        String str5 = this.f;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_rf", str5);
        String str6 = this.g;
        map.put("_dt", str6 != null ? str6 : "");
        map.put("_sz", String.valueOf(this.h));
        map.put("_am", String.valueOf(this.i));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 28;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("block_subres", g());
    }
}
