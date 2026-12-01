package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50281d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50283c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("pr_stats");
        f50281d = rVar;
        StatsManager.a(rVar);
    }

    public x0(long j12, long j13) {
        this.f50282b = j12;
        this.f50283c = j13;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new x0(this.f50282b, this.f50283c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50281d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50283c) + h2.a(this.f50282b) + 6;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50282b = 0L;
        this.f50283c = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_at", String.valueOf(this.f50282b));
        map.put("_tl", String.valueOf(this.f50283c));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 6;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("pr_stats", g());
    }

    public x0(long j12, long j13, int i12) {
        this.f50282b = j12;
        this.f50283c = j13;
    }
}
