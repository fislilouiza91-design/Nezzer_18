package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49880j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f49887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f49888i;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("embed_req");
        f49880j = rVar;
        StatsManager.a(rVar);
    }

    public b0(String str, String str2, String str3, long j12, long j13, long j14, long j15, long j16) {
        this.f49884e = j12;
        this.f49885f = j13;
        this.f49886g = j14;
        this.f49887h = j15;
        this.f49888i = j16;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f49881b = str;
        if (str2 != null && str2.length() > 32) {
            str2 = str2.substring(0, 32);
        }
        this.f49882c = str2;
        if (str3 == null || str3.length() <= 32) {
            this.f49883d = str3;
        } else {
            this.f49883d = str3.substring(0, 32);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new b0(this.f49881b, this.f49882c, this.f49883d, this.f49884e, this.f49885f, this.f49886g, this.f49887h, this.f49888i);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49880j;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49888i) + h2.a(this.f49887h) + h2.a(this.f49886g) + h2.a(this.f49885f) + h2.a(this.f49884e) + h2.a(this.f49883d) + h2.a(this.f49882c) + h2.a(this.f49881b) + 16;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49881b = null;
        this.f49882c = null;
        this.f49883d = null;
        this.f49884e = 0L;
        this.f49885f = 0L;
        this.f49886g = 0L;
        this.f49887h = 0L;
        this.f49888i = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f49881b;
        if (str == null) {
            str = "";
        }
        map.put("_h", str);
        String str2 = this.f49882c;
        if (str2 == null) {
            str2 = "";
        }
        map.put("_t", str2);
        String str3 = this.f49883d;
        map.put("_v", str3 != null ? str3 : "");
        map.put("_m", String.valueOf(this.f49884e));
        map.put("_c", String.valueOf(this.f49885f));
        map.put("_s", String.valueOf(this.f49886g));
        map.put("_w", String.valueOf(this.f49887h));
        map.put("_e", String.valueOf(this.f49888i));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 16;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("embed_req", g());
    }
}
