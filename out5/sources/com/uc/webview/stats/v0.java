package com.uc.webview.stats;

import com.uc.webview.internal.stats.StatsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v0 extends com.uc.webview.internal.stats.l {
    public static final com.uc.webview.internal.stats.r d;
    public static final /* synthetic */ boolean e = true;
    public String b;
    public long c;

    static {
        com.uc.webview.internal.stats.r rVar = new com.uc.webview.internal.stats.r("pinch_zoom");
        d = rVar;
        StatsManager.a(rVar);
    }

    public v0(String str, long j) {
        this.c = j;
        if (str == null || str.length() <= 256) {
            this.b = str;
        } else {
            this.b = str.substring(0, 256);
        }
    }

    @Override // com.uc.webview.internal.stats.l
    public final boolean a(com.uc.webview.internal.stats.l lVar) {
        if (!e && !(lVar instanceof v0)) {
            throw new AssertionError();
        }
        v0 v0Var = (v0) lVar;
        String str = this.b;
        return str != null && str.equals(v0Var.b);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.l b() {
        return new v0(this.b, this.c);
    }

    @Override // com.uc.webview.internal.stats.l
    public final com.uc.webview.internal.stats.r c() {
        return d;
    }

    @Override // com.uc.webview.internal.stats.l
    public final int e() {
        if (this.a == 0) {
            this.a = h2.a(this.c) + h2.a(this.b) + 4;
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.stats.l
    public final void f() {
        this.b = null;
        this.c = 0L;
        this.a = 0;
    }

    @Override // com.uc.webview.internal.stats.l
    public final HashMap g() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        map.put("_u", str);
        map.put("_c", String.valueOf(this.c));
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
        if (!e && !(lVar instanceof v0)) {
            throw new AssertionError();
        }
        this.c += ((v0) lVar).c;
        this.a = 0;
    }
}
