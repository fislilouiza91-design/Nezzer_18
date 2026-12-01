package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50116j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f50120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f50122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f50124i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("block_subres");
        f50116j = rVar;
        StatsManager.a(rVar);
    }

    public l(long j12, long j13, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f50123h = j12;
        this.f50124i = j13;
        if (str == null || str.length() <= 64) {
            this.f50117b = str;
        } else {
            this.f50117b = str.substring(0, 64);
        }
        if (str2 == null || str2.length() <= 64) {
            this.f50118c = str2;
        } else {
            this.f50118c = str2.substring(0, 64);
        }
        if (str3 == null || str3.length() <= 64) {
            this.f50119d = str3;
        } else {
            this.f50119d = str3.substring(0, 64);
        }
        if (str4 == null || str4.length() <= 64) {
            this.f50120e = str4;
        } else {
            this.f50120e = str4.substring(0, 64);
        }
        if (str5 == null || str5.length() <= 64) {
            this.f50121f = str5;
        } else {
            this.f50121f = str5.substring(0, 64);
        }
        if (str6 == null || str6.length() <= 64) {
            this.f50122g = str6;
        } else {
            this.f50122g = str6.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new l(this.f50123h, this.f50124i, this.f50117b, this.f50118c, this.f50119d, this.f50120e, this.f50121f, this.f50122g);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50116j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50124i) + h2.a(this.f50123h) + h2.a(this.f50122g) + h2.a(this.f50121f) + h2.a(this.f50120e) + h2.a(this.f50119d) + h2.a(this.f50118c) + h2.a(this.f50117b) + 28;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50117b = null;
        this.f50118c = null;
        this.f50119d = null;
        this.f50120e = null;
        this.f50121f = null;
        this.f50122g = null;
        this.f50123h = 0L;
        this.f50124i = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50117b;
        if (str == null) {
            str = "";
        }
        map.put("_rule", str);
        String str2 = this.f50118c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_url", str2);
        String str3 = this.f50119d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("_suf", str3);
        String str4 = this.f50120e;
        if (str4 == null) {
            str4 = "";
        }
        map.put("_mt", str4);
        String str5 = this.f50121f;
        if (str5 == null) {
            str5 = "";
        }
        map.put("_rf", str5);
        String str6 = this.f50122g;
        map.put("_dt", str6 != null ? str6 : "");
        map.put("_sz", String.valueOf(this.f50123h));
        map.put("_am", String.valueOf(this.f50124i));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 28;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("block_subres", g());
    }
}
