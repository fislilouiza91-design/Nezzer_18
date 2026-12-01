package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50128e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50131d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("shader_cache");
        f50128e = rVar;
        StatsManager.a(rVar);
    }

    public l1(long j12, long j13, long j14) {
        this.f50129b = j12;
        this.f50130c = j13;
        this.f50131d = j14;
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new l1(this.f50129b, this.f50130c, this.f50131d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50128e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50131d) + h2.a(this.f50130c) + h2.a(this.f50129b) + 13;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50129b = 0L;
        this.f50130c = 0L;
        this.f50131d = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_hit", String.valueOf(this.f50129b));
        map.put("_use", String.valueOf(this.f50130c));
        map.put("_time", String.valueOf(this.f50131d));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 13;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("shader_cache", g());
    }

    public l1(long j12, long j13, long j14, int i12) {
        this.f50129b = j12;
        this.f50130c = j13;
        this.f50131d = j14;
    }
}
