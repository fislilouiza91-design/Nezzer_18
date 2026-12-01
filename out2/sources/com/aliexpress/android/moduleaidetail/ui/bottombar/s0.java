package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.anc.sticky.StickyHeaderHandler;
import com.aliexpress.module.home.v4.source.HomeSourceV4;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t0.a((t0) this.b);
                break;
            case 1:
                HomeSourceV4.G((HomeSourceV4) this.b);
                break;
            case 2:
                com.aliexpress.sky.user.manager.r.n((m61.j) this.b);
                break;
            default:
                StickyHeaderHandler.a((StickyHeaderHandler) this.b);
                break;
        }
    }
}
