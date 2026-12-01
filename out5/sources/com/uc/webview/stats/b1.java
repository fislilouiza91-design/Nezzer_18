package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r c;
    public String b;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("proc_stats2");
        c = rVar;
        StatsManager.a(rVar);
    }

    public b1(String str) {
        if (str == null || str.length() <= 256) {
            this.b = str;
        } else {
            this.b = str.substring(0, 256);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b1(this.b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return c;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.b) + 6;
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
        map.put("_procs", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 6;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("proc_stats2", g());
    }
}
