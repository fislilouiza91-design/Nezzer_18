package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50261c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50262b;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("u4cpns");
        f50261c = rVar;
        StatsManager.a(rVar);
    }

    public t1() {
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new t1(this.f50262b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50261c;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50262b) + 5;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50262b = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50262b;
        if (str == null) {
            str = "";
        }
        map.put("_cpns", str);
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 5;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("u4cpns", g());
    }

    public t1(String str) {
        if (str == null || str.length() <= 354) {
            this.f50262b = str;
        } else {
            this.f50262b = str.substring(0, 354);
        }
    }
}
