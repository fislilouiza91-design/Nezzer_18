package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49889c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49890b;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("proc_stats2");
        f49889c = rVar;
        StatsManager.a(rVar);
    }

    public b1(String str) {
        if (str == null || str.length() <= 256) {
            this.f49890b = str;
        } else {
            this.f49890b = str.substring(0, 256);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b1(this.f49890b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49889c;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49890b) + 6;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49890b = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49890b;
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
