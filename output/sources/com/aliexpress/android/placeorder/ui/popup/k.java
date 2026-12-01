package com.aliexpress.android.placeorder.ui.popup;

import com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24682b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f24681a = i12;
        this.f24682b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24681a) {
            case 0:
                m.a((PlaceOrderActivity$showBenefitDialog$6) this.f24682b);
                break;
            case 1:
                ((com.facebook.internal.n.a) this.f24682b).onCompleted();
                break;
            default:
                zl0.e.e((zl0.e) this.f24682b);
                break;
        }
    }
}
