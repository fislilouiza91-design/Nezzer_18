package com.uc.webview.stats;

import com.taobao.ju.track.constants.Constants;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50221g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50226f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("snapsh_init");
        f50221g = rVar;
        StatsManager.a(rVar);
    }

    public p1(long j12, long j13, long j14, long j15, String str) {
        this.f50223c = j12;
        this.f50224d = j13;
        this.f50225e = j14;
        this.f50226f = j15;
        if (str == null || str.length() <= 128) {
            this.f50222b = str;
        } else {
            this.f50222b = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new p1(this.f50223c, this.f50224d, this.f50225e, this.f50226f, this.f50222b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50221g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50226f) + h2.a(this.f50225e) + h2.a(this.f50224d) + h2.a(this.f50223c) + h2.a(this.f50222b) + 24;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50222b = null;
        this.f50223c = 0L;
        this.f50224d = 0L;
        this.f50225e = 0L;
        this.f50226f = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50222b;
        if (str == null) {
            str = "";
        }
        map.put(Constants.CSV_PARAM_INTERNAL_KEY, str);
        map.put("_ssiz", String.valueOf(this.f50223c));
        map.put("_siti", String.valueOf(this.f50224d));
        map.put("_sire", String.valueOf(this.f50225e));
        map.put("_sibd", String.valueOf(this.f50226f));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 24;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("snapsh_init", g());
    }
}
