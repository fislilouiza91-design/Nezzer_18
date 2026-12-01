package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.anc.sticky.StickyHeaderHandler;
import com.aliexpress.module.home.v4.source.HomeSourceV4;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21200b;

    public /* synthetic */ s0(Object obj, int i12) {
        this.f21199a = i12;
        this.f21200b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21199a) {
            case 0:
                t0.a((t0) this.f21200b);
                break;
            case 1:
                HomeSourceV4.G((HomeSourceV4) this.f21200b);
                break;
            case 2:
                com.aliexpress.sky.user.manager.r.n((m61.j) this.f21200b);
                break;
            default:
                StickyHeaderHandler.a((StickyHeaderHandler) this.f21200b);
                break;
        }
    }
}
