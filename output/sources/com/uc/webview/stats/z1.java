package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50311d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50313c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("v8cachecheck");
        f50311d = rVar;
        StatsManager.a(rVar);
    }

    public z1(String str, long j12) {
        this.f50313c = j12;
        if (str == null || str.length() <= 128) {
            this.f50312b = str;
        } else {
            this.f50312b = str.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new z1(this.f50312b, this.f50313c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50311d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50313c) + h2.a(this.f50312b) + 11;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50312b = null;
        this.f50313c = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50312b;
        if (str == null) {
            str = "";
        }
        map.put("_fname", str);
        map.put("_ssiz", String.valueOf(this.f50313c));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 11;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("v8cachecheck", g());
    }
}
