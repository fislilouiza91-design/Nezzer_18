package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50132f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50136e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("canvas_stats");
        f50132f = rVar;
        StatsManager.a(rVar);
    }

    public n(long j12, String str, long j13, long j14) {
        this.f50133b = j12;
        this.f50135d = j13;
        this.f50136e = j14;
        if (str == null || str.length() <= 64) {
            this.f50134c = str;
        } else {
            this.f50134c = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new n(this.f50133b, this.f50134c, this.f50135d, this.f50136e);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50132f;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50136e) + h2.a(this.f50135d) + h2.a(this.f50134c) + h2.a(this.f50133b) + 12;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50133b = 0L;
        this.f50134c = null;
        this.f50135d = 0L;
        this.f50136e = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ac", String.valueOf(this.f50133b));
        String str = this.f50134c;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        map.put("_sm", String.valueOf(this.f50135d));
        map.put("_pc", String.valueOf(this.f50136e));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 12;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("canvas_stats", g());
    }
}
