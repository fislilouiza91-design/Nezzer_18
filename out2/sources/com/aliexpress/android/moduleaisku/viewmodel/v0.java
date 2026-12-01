package com.aliexpress.android.moduleaisku.viewmodel;

import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class v0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AISkuPanelViewModel.h1((androidx.lifecycle.d0) this.b, (String) obj);
                break;
            case 1:
                PlaceOrderHalfScreenActivity.t((PlaceOrderHalfScreenActivity) this.b, (Map) obj);
                break;
            case 2:
                GalaxyPlaceOrderEngine.l((GalaxyPlaceOrderEngine) this.b, (List) obj);
                break;
            default:
                ShipIShipTrackingEngine.g((ShipIShipTrackingEngine) this.b, (f71.a) obj);
                break;
        }
    }
}
