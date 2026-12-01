package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50230g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50235f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("pass_fail");
        f50230g = rVar;
        StatsManager.a(rVar);
    }

    public r0(long j12, long j13, long j14, long j15, String str) {
        this.f50231b = j12;
        this.f50232c = j13;
        this.f50233d = j14;
        this.f50234e = j15;
        if (str == null || str.length() <= 64) {
            this.f50235f = str;
        } else {
            this.f50235f = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new r0(this.f50231b, this.f50232c, this.f50233d, this.f50234e, this.f50235f);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50230g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50235f) + h2.a(this.f50234e) + h2.a(this.f50233d) + h2.a(this.f50232c) + h2.a(this.f50231b) + 10;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50231b = 0L;
        this.f50232c = 0L;
        this.f50233d = 0L;
        this.f50234e = 0L;
        this.f50235f = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_r", String.valueOf(this.f50231b));
        map.put("_o", String.valueOf(this.f50232c));
        map.put("_s", String.valueOf(this.f50233d));
        map.put("_n", String.valueOf(this.f50234e));
        String str = this.f50235f;
        if (str == null) {
            str = "";
        }
        map.put("_m", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 10;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("pass_fail", g());
    }
}
