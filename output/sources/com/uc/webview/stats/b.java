package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49876e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49879d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("ac_stats");
        f49876e = rVar;
        StatsManager.a(rVar);
    }

    public b(String str, long j12, long j13) {
        this.f49877b = j12;
        this.f49879d = j13;
        if (str == null || str.length() <= 64) {
            this.f49878c = str;
        } else {
            this.f49878c = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b(this.f49878c, this.f49877b, this.f49879d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49876e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49879d) + h2.a(this.f49878c) + h2.a(this.f49877b) + 9;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49877b = 0L;
        this.f49878c = null;
        this.f49879d = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ac", String.valueOf(this.f49877b));
        String str = this.f49878c;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        map.put("_dc", String.valueOf(this.f49879d));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 9;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("ac_stats", g());
    }
}
