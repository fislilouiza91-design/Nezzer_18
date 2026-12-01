package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v0 extends com.uc.webview.internal.stats.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.uc.webview.internal.stats.r f50268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ boolean f50269e = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50271c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("pinch_zoom");
        f50268d = rVar;
        StatsManager.a(rVar);
    }

    public v0(String str, long j12) {
        this.f50271c = j12;
        if (str == null || str.length() <= 256) {
            this.f50270b = str;
        } else {
            this.f50270b = str.substring(0, 256);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean a(com.uc.webview.internal.stats.l lVar) {
        if (!f50269e && !(lVar instanceof v0)) {
            throw new AssertionError();
        }
        v0 v0Var = (v0) lVar;
        String str = this.f50270b;
        return str != null && str.equals(v0Var.f50270b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new v0(this.f50270b, this.f50271c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return f50268d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.f49845a == 0) {
            this.f49845a = h2.a(this.f50271c) + h2.a(this.f50270b) + 4;
        }
        return this.f49845a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.f50270b = null;
        this.f50271c = 0L;
        this.f49845a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.f50270b;
        if (str == null) {
            str = "";
        }
        map.put("_u", str);
        map.put("_c", String.valueOf(this.f50271c));
        return map;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int h() {
        return 4;
    }

    public final String toString() {
        return com.uc.webview.internal.stats.l.a("pinch_zoom", g());
    }

    @Override // com.uc.webview.internal.stats.l
    public final void b(com.uc.webview.internal.stats.l lVar) {
        if (!f50269e && !(lVar instanceof v0)) {
            throw new AssertionError();
        }
        this.f50271c += ((v0) lVar).f50271c;
        this.f49845a = 0;
    }
}
