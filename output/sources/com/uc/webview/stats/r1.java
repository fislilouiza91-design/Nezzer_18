package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50236e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50239d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("snapsh_load");
        f50236e = rVar;
        StatsManager.a(rVar);
    }

    public r1(String str, String str2, long j12) {
        this.f50239d = j12;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f50237b = str;
        if (str2 == null || str2.length() <= 128) {
            this.f50238c = str2;
        } else {
            this.f50238c = str2.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new r1(this.f50237b, this.f50238c, this.f50239d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50236e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50239d) + h2.a(this.f50238c) + h2.a(this.f50237b) + 15;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50237b = null;
        this.f50238c = null;
        this.f50239d = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50237b;
        if (str == null) {
            str = "";
        }
        map.put("_skey", str);
        String str2 = this.f50238c;
        map.put("_surl", str2 != null ? str2 : "");
        map.put("_slre", String.valueOf(this.f50239d));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 15;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("snapsh_load", g());
    }
}
