package com.alibaba.global.verifysdk.password;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14717b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f14716a = i12;
        this.f14717b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f14716a) {
            case 0:
                f.R2((f) this.f14717b, (com.alibaba.global.verifysdk.base.e.a) obj);
                break;
            case 1:
                PlaceOrderHalfScreenActivity.s((PlaceOrderHalfScreenActivity) this.f14717b, (DialogData) obj);
                break;
            default:
                ShipIShipTrackingEngine.d((ShipIShipTrackingEngine) this.f14717b, (List) obj);
                break;
        }
    }
}
