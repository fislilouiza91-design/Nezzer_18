package com.aliexpress.android.moduleaisku.util;

import com.aliexpress.anc.sticky.StickyHeaderHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h0.a((DetailLayoutStateTracker) this.b);
                break;
            case 1:
                com.aliexpress.module.home.debug.d.b((String) this.b);
                break;
            case 2:
                com.aliexpress.sky.user.manager.r.t((m61.j) this.b);
                break;
            default:
                StickyHeaderHandler.c((StickyHeaderHandler) this.b);
                break;
        }
    }
}
