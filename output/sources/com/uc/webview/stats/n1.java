package com.uc.webview.stats;

import com.taobao.ju.track.constants.Constants;
import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50155g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f50158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50160f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("snapsh_creat");
        f50155g = rVar;
        StatsManager.a(rVar);
    }

    public n1(String str, long j12, long j13, long j14, String str2) {
        this.f50157c = j12;
        this.f50158d = j13;
        this.f50159e = j14;
        if (str != null && str.length() > 128) {
            str = str.substring(0, 128);
        }
        this.f50156b = str;
        if (str2 == null || str2.length() <= 128) {
            this.f50160f = str2;
        } else {
            this.f50160f = str2.substring(0, 128);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new n1(this.f50156b, this.f50157c, this.f50158d, this.f50159e, this.f50160f);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50155g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50160f) + h2.a(this.f50159e) + h2.a(this.f50158d) + h2.a(this.f50157c) + h2.a(this.f50156b) + 25;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50156b = null;
        this.f50157c = 0L;
        this.f50158d = 0L;
        this.f50159e = 0L;
        this.f50160f = null;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50156b;
        if (str == null) {
            str = "";
        }
        map.put(Constants.CSV_PARAM_INTERNAL_KEY, str);
        map.put("_usnap", String.valueOf(this.f50157c));
        map.put("_ccti", String.valueOf(this.f50158d));
        map.put("_ccre", String.valueOf(this.f50159e));
        String str2 = this.f50160f;
        map.put("_surl", str2 != null ? str2 : "");
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 25;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("snapsh_creat", g());
    }
}
