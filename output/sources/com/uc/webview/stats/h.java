package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49985e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f49987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49988d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("bfcache_w");
        f49985e = rVar;
        StatsManager.a(rVar);
    }

    public h(String str, long j12, long j13) {
        this.f49986b = j12;
        this.f49987c = j13;
        if (str == null || str.length() <= 128) {
            this.f49988d = str;
        } else {
            this.f49988d = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new h(this.f49988d, this.f49986b, this.f49987c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49985e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49988d) + h2.a(this.f49987c) + h2.a(this.f49986b) + 6;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49986b = 0L;
        this.f49987c = 0L;
        this.f49988d = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_c", String.valueOf(this.f49986b));
        map.put("_m", String.valueOf(this.f49987c));
        String str = this.f49988d;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 6;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("bfcache_w", g());
    }
}
