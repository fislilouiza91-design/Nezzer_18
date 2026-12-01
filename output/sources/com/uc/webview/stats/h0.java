package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49989j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f49994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f49996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f49997i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("jsi");
        f49989j = rVar;
        StatsManager.a(rVar);
    }

    public h0(long j12, long j13, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f49993e = j12;
        this.f49995g = j13;
        if (str == null || str.length() <= 64) {
            this.f49990b = str;
        } else {
            this.f49990b = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.f49991c = str2;
        } else {
            this.f49991c = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 32) {
            this.f49992d = str3;
        } else {
            this.f49992d = str3.substring(0, 32);
        }
        if (str4 == null || str4.length() <= 16) {
            this.f49994f = str4;
        } else {
            this.f49994f = str4.substring(0, 16);
        }
        if (str5 == null || str5.length() <= 24) {
            this.f49996h = str5;
        } else {
            this.f49996h = str5.substring(0, 24);
        }
        if (str6 == null || str6.length() <= 32) {
            this.f49997i = str6;
        } else {
            this.f49997i = str6.substring(0, 32);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        String str = this.f49990b;
        String str2 = this.f49991c;
        String str3 = this.f49992d;
        return new h0(this.f49993e, this.f49995g, str, str2, str3, this.f49994f, this.f49996h, this.f49997i);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49989j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean d() {
        return false;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49997i) + h2.a(this.f49996h) + h2.a(this.f49995g) + h2.a(this.f49994f) + h2.a(this.f49993e) + h2.a(this.f49992d) + h2.a(this.f49991c) + h2.a(this.f49990b) + 35;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49990b = null;
        this.f49991c = null;
        this.f49992d = null;
        this.f49993e = 0L;
        this.f49994f = null;
        this.f49995g = 0L;
        this.f49996h = null;
        this.f49997i = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49990b;
        if (str == null) {
            str = "";
        }
        map.put("_ebd", str);
        String str2 = this.f49991c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_prc", str2);
        String str3 = this.f49992d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_thr", str3);
        map.put("_jpv", String.valueOf(this.f49993e));
        String str4 = this.f49994f;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_jsv", str4);
        map.put("_jsvi", String.valueOf(this.f49995g));
        String str5 = this.f49996h;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_jsid", str5);
        String str6 = this.f49997i;
        map.put("_aver", str6 != null ? str6 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 35;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("jsi", g());
    }
}
