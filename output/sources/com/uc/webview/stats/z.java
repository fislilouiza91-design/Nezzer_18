package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50302e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50305d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("css_s");
        f50302e = rVar;
        StatsManager.a(rVar);
    }

    public z(String str, String str2, String str3) {
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f50303b = str;
        if (str2 == null || str2.length() <= 1024) {
            this.f50304c = str2;
        } else {
            this.f50304c = str2.substring(0, 1024);
        }
        if (str3 == null || str3.length() <= 4096) {
            this.f50305d = str3;
        } else {
            this.f50305d = str3.substring(0, 4096);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new z(this.f50303b, this.f50304c, this.f50305d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50302e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50305d) + h2.a(this.f50304c) + h2.a(this.f50303b) + 6;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50303b = null;
        this.f50304c = null;
        this.f50305d = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50303b;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        String str2 = this.f50304c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_u", str2);
        String str3 = this.f50305d;
        map.put("_r", str3 != null ? str3 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 6;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("css_s", g());
    }
}
