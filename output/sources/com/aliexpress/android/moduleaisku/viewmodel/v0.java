package com.aliexpress.android.moduleaisku.viewmodel;

import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class v0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23535b;

    public /* synthetic */ v0(Object obj, int i12) {
        this.f23534a = i12;
        this.f23535b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f23534a) {
            case 0:
                AISkuPanelViewModel.h1((androidx.p004lifecycle.d0) this.f23535b, (String) obj);
                break;
            case 1:
                PlaceOrderHalfScreenActivity.t((PlaceOrderHalfScreenActivity) this.f23535b, (Map) obj);
                break;
            case 2:
                GalaxyPlaceOrderEngine.l((GalaxyPlaceOrderEngine) this.f23535b, (List) obj);
                break;
            default:
                ShipIShipTrackingEngine.g((ShipIShipTrackingEngine) this.f23535b, (f71.a) obj);
                break;
        }
    }
}
