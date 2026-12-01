package com.aliexpress.android.moduleaisku.viewmodel;

import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AISkuPanelViewModel.j1((androidx.lifecycle.d0) this.b, (com.alibaba.arch.i) obj);
                break;
            case 1:
                PlaceOrderHalfScreenActivity.q((PlaceOrderHalfScreenActivity) this.b, (Boolean) obj);
                break;
            default:
                ShipIShipTrackingEngine.e((ShipIShipTrackingEngine) this.b, (String) obj);
                break;
        }
    }
}
