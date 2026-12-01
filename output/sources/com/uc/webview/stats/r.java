package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50227d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50229c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("con_s");
        f50227d = rVar;
        StatsManager.a(rVar);
    }

    public r(String str, String str2) {
        if (str != null && str.length() > 1024) {
            str = str.substring(0, 1024);
        }
        this.f50228b = str;
        if (str2 == null || str2.length() <= 4096) {
            this.f50229c = str2;
        } else {
            this.f50229c = str2.substring(0, 4096);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new r(this.f50228b, this.f50229c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50227d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50229c) + h2.a(this.f50228b) + 4;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50228b = null;
        this.f50229c = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50228b;
        if (str == null) {
            str = "";
        }
        map.put("_u", str);
        String str2 = this.f50229c;
        map.put("_c", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 4;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("con_s", g());
    }
}
