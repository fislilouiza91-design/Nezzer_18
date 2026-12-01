package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49967e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49970d;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("fea_s");
        f49967e = rVar;
        StatsManager.a(rVar);
    }

    public f0(String str, String str2, String str3) {
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f49968b = str;
        if (str2 == null || str2.length() <= 1024) {
            this.f49969c = str2;
        } else {
            this.f49969c = str2.substring(0, 1024);
        }
        if (str3 == null || str3.length() <= 4096) {
            this.f49970d = str3;
        } else {
            this.f49970d = str3.substring(0, 4096);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f0(this.f49968b, this.f49969c, this.f49970d);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49967e;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49970d) + h2.a(this.f49969c) + h2.a(this.f49968b) + 6;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49968b = null;
        this.f49969c = null;
        this.f49970d = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49968b;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        String str2 = this.f49969c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_u", str2);
        String str3 = this.f49970d;
        map.put("_r", str3 != null ? str3 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 6;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("fea_s", g());
    }
}
