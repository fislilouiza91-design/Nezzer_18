package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f49971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ boolean f49972h = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49977f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("sdkpv");
        f49971g = rVar;
        StatsManager.a(rVar);
    }

    public f1() {
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean a(com.uc.webview.internal.stats.l lVar) {
        String str;
        if (!f49972h && !(lVar instanceof f1)) {
            throw new AssertionError();
        }
        f1 f1Var = (f1) lVar;
        return this.f49973b == f1Var.f49973b && (str = this.f49974c) != null && str.equals(f1Var.f49974c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f1(this.f49973b, this.f49975d, this.f49976e, this.f49977f, this.f49974c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f49971g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f49977f) + h2.a(this.f49976e) + h2.a(this.f49975d) + h2.a(this.f49974c) + h2.a(this.f49973b) + 20;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f49973b = 0L;
        this.f49974c = null;
        this.f49975d = 0L;
        this.f49976e = 0L;
        this.f49977f = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_pvt", Long.toString(this.f49973b));
        String str = this.f49974c;
        if (str == null) {
            str = "";
        }
        map.put("_pvh", str);
        long j12 = this.f49975d;
        if (0 != j12) {
            map.put("_pvu", Long.toString(j12));
        }
        long j13 = this.f49976e;
        if (0 != j13) {
            map.put("_pvs", Long.toString(j13));
        }
        long j14 = this.f49977f;
        if (0 != j14) {
            map.put("_pvi", Long.toString(j14));
        }
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 20;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("sdkpv", g());
    }

    public f1(long j12, long j13, long j14, long j15, String str) {
        this.f49973b = j12;
        this.f49975d = j13;
        this.f49976e = j14;
        this.f49977f = j15;
        if (str == null || str.length() <= 64) {
            this.f49974c = str;
        } else {
            this.f49974c = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final void b(com.uc.webview.internal.stats.l lVar) {
        if (!f49972h && !(lVar instanceof f1)) {
            throw new AssertionError();
        }
        f1 f1Var = (f1) lVar;
        this.f49975d += f1Var.f49975d;
        this.f49976e += f1Var.f49976e;
        this.f49977f += f1Var.f49977f;
        this.f49845a = 0;
    }
}
