package com.uc.webview.stats;

import com.google.firebase.messaging.Constants;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f2 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49978h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f49980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49984g;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("wpk_pv");
        f49978h = rVar;
        StatsManager.a(rVar);
    }

    public f2(String str, long j12, long j13, long j14, long j15, long j16) {
        this.f49980c = j12;
        this.f49981d = j13;
        this.f49982e = j14;
        this.f49983f = j15;
        this.f49984g = j16;
        if (str == null || str.length() <= 128) {
            this.f49979b = str;
        } else {
            this.f49979b = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f2(this.f49979b, this.f49980c, this.f49981d, this.f49982e, this.f49983f, this.f49984g);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49978h;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49984g) + h2.a(this.f49983f) + h2.a(this.f49982e) + h2.a(this.f49981d) + h2.a(this.f49980c) + h2.a(this.f49979b) + 21;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49979b = null;
        this.f49980c = 0L;
        this.f49981d = 0L;
        this.f49982e = 0L;
        this.f49983f = 0L;
        this.f49984g = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49979b;
        if (str == null) {
            str = "";
        }
        map.put("_url", str);
        map.put("_src", String.valueOf(this.f49980c));
        map.put("_pt", String.valueOf(this.f49981d));
        map.put(Constants.ScionAnalytics.PARAM_TOPIC, String.valueOf(this.f49982e));
        map.put("_t0", String.valueOf(this.f49983f));
        map.put("_mct", String.valueOf(this.f49984g));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 21;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("wpk_pv", g());
    }
}
