package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r g;
    public static final /* synthetic */ boolean h = true;
    public long b;
    public String c;
    public long d;
    public long e;
    public long f;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("sdkpv");
        g = rVar;
        StatsManager.a(rVar);
    }

    public f1() {
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean a(com.uc.webview.internal.stats.l lVar) {
        String str;
        if (!h && !(lVar instanceof f1)) {
            throw new AssertionError();
        }
        f1 f1Var = (f1) lVar;
        return this.b == f1Var.b && (str = this.c) != null && str.equals(f1Var.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new f1(this.b, this.d, this.e, this.f, this.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return g;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.f) + h2.a(this.e) + h2.a(this.d) + h2.a(this.c) + h2.a(this.b) + 20;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = 0L;
        this.c = null;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        map.put("_pvt", Long.toString(this.b));
        String str = this.c;
        if (str == null) {
            str = "";
        }
        map.put("_pvh", str);
        long j = this.d;
        if (0 != j) {
            map.put("_pvu", Long.toString(j));
        }
        long j2 = this.e;
        if (0 != j2) {
            map.put("_pvs", Long.toString(j2));
        }
        long j3 = this.f;
        if (0 != j3) {
            map.put("_pvi", Long.toString(j3));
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

    public f1(long j, long j2, long j3, long j4, String str) {
        this.b = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        if (str == null || str.length() <= 64) {
            this.c = str;
        } else {
            this.c = str.substring(0, 64);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final void b(com.uc.webview.internal.stats.l lVar) {
        if (!h && !(lVar instanceof f1)) {
            throw new AssertionError();
        }
        f1 f1Var = (f1) lVar;
        this.d += f1Var.d;
        this.e += f1Var.e;
        this.f += f1Var.f;
        this.a = 0;
    }
}
