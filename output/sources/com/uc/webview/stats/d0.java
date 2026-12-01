package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49918g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f49922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f49923f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("ext_img");
        f49918g = rVar;
        StatsManager.a(rVar);
    }

    public d0(String str, String str2, String str3, String str4, long j12) {
        this.f49919b = j12;
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.f49920c = str;
        if (str2 == null || str2.length() <= 64) {
            this.f49921d = str2;
        } else {
            this.f49921d = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.f49922e = str3;
        } else {
            this.f49922e = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f49923f = str4;
        } else {
            this.f49923f = str4.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new d0(this.f49920c, this.f49921d, this.f49922e, this.f49923f, this.f49919b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49918g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49923f) + h2.a(this.f49922e) + h2.a(this.f49921d) + h2.a(this.f49920c) + h2.a(this.f49919b) + 21;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49919b = 0L;
        this.f49920c = null;
        this.f49921d = null;
        this.f49922e = null;
        this.f49923f = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_ret", String.valueOf(this.f49919b));
        String str = this.f49920c;
        if (str == null) {
            str = "";
        }
        map.put("_ver", str);
        String str2 = this.f49921d;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_fmt", str2);
        String str3 = this.f49922e;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_ext", str3);
        String str4 = this.f49923f;
        map.put("_mime", str4 != null ? str4 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 21;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("ext_img", g());
    }
}
