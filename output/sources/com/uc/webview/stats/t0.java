package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50258d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50260c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("pass_fill");
        f50258d = rVar;
        StatsManager.a(rVar);
    }

    public t0(String str, String str2) {
        if (str != null && str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.f50259b = str;
        if (str2 == null || str2.length() <= 128) {
            this.f50260c = str2;
        } else {
            this.f50260c = str2.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new t0(this.f50259b, this.f50260c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50258d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50260c) + h2.a(this.f50259b) + 4;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50259b = null;
        this.f50260c = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50259b;
        if (str == null) {
            str = "";
        }
        map.put("_t", str);
        String str2 = this.f50260c;
        map.put("_h", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 4;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("pass_fill", g());
    }
}
