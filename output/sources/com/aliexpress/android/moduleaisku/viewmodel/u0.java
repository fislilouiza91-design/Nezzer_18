package com.aliexpress.android.moduleaisku.viewmodel;

import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23531b;

    public /* synthetic */ u0(Object obj, int i12) {
        this.f23530a = i12;
        this.f23531b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f23530a) {
            case 0:
                AISkuPanelViewModel.j1((androidx.p004lifecycle.d0) this.f23531b, (com.alibaba.arch.i) obj);
                break;
            case 1:
                PlaceOrderHalfScreenActivity.q((PlaceOrderHalfScreenActivity) this.f23531b, (Boolean) obj);
                break;
            default:
                ShipIShipTrackingEngine.e((ShipIShipTrackingEngine) this.f23531b, (String) obj);
                break;
        }
    }
}
