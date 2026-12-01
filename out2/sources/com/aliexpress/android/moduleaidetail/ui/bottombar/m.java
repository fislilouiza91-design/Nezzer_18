package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.taobao.android.tcrash.core.anr.AnrFileObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o.b((o) this.b);
                break;
            case 1:
                PlaceOrderActivity.t((PlaceOrderActivity) this.b);
                break;
            case 2:
                AnrFileObserver.a((AnrFileObserver) this.b);
                break;
            default:
                ((com.aliexpress.module.navigation.b) this.b).f();
                break;
        }
    }
}
