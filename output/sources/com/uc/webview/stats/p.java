package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50161j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f50167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f50169i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("capture_stat");
        f50161j = rVar;
        StatsManager.a(rVar);
    }

    public p(long j12, long j13, long j14, long j15, long j16, long j17, long j18, String str) {
        this.f50162b = j12;
        this.f50163c = j13;
        this.f50164d = j14;
        this.f50165e = j15;
        this.f50166f = j16;
        this.f50167g = j17;
        this.f50168h = j18;
        if (str == null || str.length() <= 64) {
            this.f50169i = str;
        } else {
            this.f50169i = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new p(this.f50162b, this.f50163c, this.f50164d, this.f50165e, this.f50166f, this.f50167g, this.f50168h, this.f50169i);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50161j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50169i) + h2.a(this.f50168h) + h2.a(this.f50167g) + h2.a(this.f50166f) + h2.a(this.f50165e) + h2.a(this.f50164d) + h2.a(this.f50163c) + h2.a(this.f50162b) + 26;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50162b = 0L;
        this.f50163c = 0L;
        this.f50164d = 0L;
        this.f50165e = 0L;
        this.f50166f = 0L;
        this.f50167g = 0L;
        this.f50168h = 0L;
        this.f50169i = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_fs", String.valueOf(this.f50162b));
        map.put("_pdf", String.valueOf(this.f50163c));
        map.put("_dom", String.valueOf(this.f50164d));
        map.put("_bf", String.valueOf(this.f50165e));
        map.put("_st", String.valueOf(this.f50166f));
        map.put("_ct", String.valueOf(this.f50167g));
        map.put("_dl", String.valueOf(this.f50168h));
        String str = this.f50169i;
        if (str == null) {
            str = "";
        }
        map.put("_ph", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 26;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("capture_stat", g());
    }
}
