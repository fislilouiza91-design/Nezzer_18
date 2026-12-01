package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50272f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f50276e;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("und_s");
        f50272f = rVar;
        StatsManager.a(rVar);
    }

    public v1(String str, String str2, String str3, String str4) {
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f50273b = str;
        if (str2 == null || str2.length() <= 1024) {
            this.f50274c = str2;
        } else {
            this.f50274c = str2.substring(0, 1024);
        }
        if (str3 == null || str3.length() <= 4096) {
            this.f50275d = str3;
        } else {
            this.f50275d = str3.substring(0, 4096);
        }
        if (str4 == null || str4.length() <= 4096) {
            this.f50276e = str4;
        } else {
            this.f50276e = str4.substring(0, 4096);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new v1(this.f50273b, this.f50274c, this.f50275d, this.f50276e);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50272f;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50276e) + h2.a(this.f50275d) + h2.a(this.f50274c) + h2.a(this.f50273b) + 8;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50273b = null;
        this.f50274c = null;
        this.f50275d = null;
        this.f50276e = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50273b;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        String str2 = this.f50274c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_u", str2);
        String str3 = this.f50275d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_r", str3);
        String str4 = this.f50276e;
        map.put("_e", str4 != null ? str4 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 8;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("und_s", g());
    }
}
