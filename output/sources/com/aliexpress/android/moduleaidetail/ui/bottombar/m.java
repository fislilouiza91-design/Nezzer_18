package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.taobao.android.tcrash.core.anr.AnrFileObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21169b;

    public /* synthetic */ m(Object obj, int i12) {
        this.f21168a = i12;
        this.f21169b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21168a) {
            case 0:
                o.b((o) this.f21169b);
                break;
            case 1:
                PlaceOrderActivity.t((PlaceOrderActivity) this.f21169b);
                break;
            case 2:
                ((AnrFileObserver) this.f21169b).lambda$start$0();
                break;
            default:
                ((com.aliexpress.module.navigation.b) this.f21169b).f();
                break;
        }
    }
}
