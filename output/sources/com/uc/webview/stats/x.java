package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50277e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50280d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("cre_use");
        f50277e = rVar;
        StatsManager.a(rVar);
    }

    public x(String str, long j12, long j13) {
        this.f50278b = j12;
        this.f50279c = j13;
        if (str == null || str.length() <= 1024) {
            this.f50280d = str;
        } else {
            this.f50280d = str.substring(0, 1024);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new x(this.f50280d, this.f50278b, this.f50279c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50277e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50280d) + h2.a(this.f50279c) + h2.a(this.f50278b) + 6;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50278b = 0L;
        this.f50279c = 0L;
        this.f50280d = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_t", String.valueOf(this.f50278b));
        map.put("_u", String.valueOf(this.f50279c));
        String str = this.f50280d;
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
        return com.uc.webview.internal.stats.l.a("cre_use", g());
    }
}
