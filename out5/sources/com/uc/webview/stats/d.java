package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r c;
    public String b;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("auto_fill");
        c = rVar;
        StatsManager.a(rVar);
    }

    public d(String str) {
        if (str == null || str.length() <= 64) {
            this.b = str;
        } else {
            this.b = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d(this.b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return c;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.b) + 5;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_host", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 5;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("auto_fill", g());
    }
}
