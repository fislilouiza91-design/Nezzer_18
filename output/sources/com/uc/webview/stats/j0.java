package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50039d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50041c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("keyword_hyperlink_click");
        f50039d = rVar;
        StatsManager.a(rVar);
    }

    public j0(String str, String str2) {
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.f50040b = str;
        if (str2 == null || str2.length() <= 64) {
            this.f50041c = str2;
        } else {
            this.f50041c = str2.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new j0(this.f50040b, this.f50041c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50039d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50041c) + h2.a(this.f50040b) + 8;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50040b = null;
        this.f50041c = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50040b;
        if (str == null) {
            str = "";
        }
        map.put("_url", str);
        String str2 = this.f50041c;
        map.put("_txt", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 8;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("keyword_hyperlink_click", g());
    }
}
