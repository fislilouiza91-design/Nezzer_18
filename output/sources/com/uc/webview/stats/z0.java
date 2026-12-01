package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50306f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50310e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("prerender_v0");
        f50306f = rVar;
        StatsManager.a(rVar);
    }

    public z0(long j12, long j13, long j14, long j15) {
        this.f50307b = j12;
        this.f50308c = j13;
        this.f50309d = j14;
        this.f50310e = j15;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new z0(this.f50307b, this.f50308c, this.f50309d, this.f50310e);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50306f;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50310e) + h2.a(this.f50309d) + h2.a(this.f50308c) + h2.a(this.f50307b) + 12;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50307b = 0L;
        this.f50308c = 0L;
        this.f50309d = 0L;
        this.f50310e = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ps", String.valueOf(this.f50307b));
        map.put("_pr", String.valueOf(this.f50308c));
        map.put("_rs", String.valueOf(this.f50309d));
        map.put("_pt", String.valueOf(this.f50310e));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 12;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("prerender_v0", g());
    }
}
