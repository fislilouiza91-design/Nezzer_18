package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r d;
    public String b;
    public String c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("con_s");
        d = rVar;
        StatsManager.a(rVar);
    }

    public r(String str, String str2) {
        if (str != null && str.length() > 1024) {
            str = str.substring(0, 1024);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 4096) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 4096);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new r(this.b, this.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.c) + h2.a(this.b) + 4;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_u", str);
        String str2 = this.c;
        map.put("_c", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 4;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("con_s", g());
    }
}
