package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50263f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50267e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("cre_tpmk");
        f50263f = rVar;
        StatsManager.a(rVar);
    }

    public v(String str, String str2, String str3, long j12) {
        this.f50267e = j12;
        if (str != null && str.length() > 1024) {
            str = str.substring(0, 1024);
        }
        this.f50264b = str;
        if (str2 == null || str2.length() <= 1024) {
            this.f50265c = str2;
        } else {
            this.f50265c = str2.substring(0, 1024);
        }
        if (str3 == null || str3.length() <= 1024) {
            this.f50266d = str3;
        } else {
            this.f50266d = str3.substring(0, 1024);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new v(this.f50264b, this.f50265c, this.f50266d, this.f50267e);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50263f;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50267e) + h2.a(this.f50266d) + h2.a(this.f50265c) + h2.a(this.f50264b) + 8;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50264b = null;
        this.f50265c = null;
        this.f50266d = null;
        this.f50267e = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50264b;
        if (str == null) {
            str = "";
        }
        map.put("_n", str);
        String str2 = this.f50265c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_f", str2);
        String str3 = this.f50266d;
        map.put("_d", str3 != null ? str3 : "");
        map.put("_r", String.valueOf(this.f50267e));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 8;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("cre_tpmk", g());
    }
}
