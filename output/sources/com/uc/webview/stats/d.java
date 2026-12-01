package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49916c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49917b;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("auto_fill");
        f49916c = rVar;
        StatsManager.a(rVar);
    }

    public d(String str) {
        if (str == null || str.length() <= 64) {
            this.f49917b = str;
        } else {
            this.f49917b = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d(this.f49917b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49916c;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49917b) + 5;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49917b = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49917b;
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
