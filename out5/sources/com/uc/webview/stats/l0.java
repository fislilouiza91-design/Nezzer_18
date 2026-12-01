package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r d;
    public String b;
    public String c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("keyword_hyperlink_expose");
        d = rVar;
        StatsManager.a(rVar);
    }

    public l0(String str, String str2) {
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.b = str;
        if (str2 == null || str2.length() <= 64) {
            this.c = str2;
        } else {
            this.c = str2.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new l0(this.b, this.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.c) + h2.a(this.b) + 8;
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
        map.put("_url", str);
        String str2 = this.c;
        map.put("_txt", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 8;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("keyword_hyperlink_expose", g());
    }
}
