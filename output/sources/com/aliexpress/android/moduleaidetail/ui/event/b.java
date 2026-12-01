package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.shippingmethod.v2.engine.ShipTrackingMainViewModel;
import com.aliexpress.module.shippingmethod.v2.engine.ShipTrackingMainViewModel$_rcmdState$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21371b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f21370a = i12;
        this.f21371b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21370a) {
            case 0:
                d.a((d) this.f21371b, (JSONObject) obj);
                break;
            case 1:
                GalaxyPlaceOrderEngine.m((GalaxyPlaceOrderEngine) this.f21371b, (Boolean) obj);
                break;
            default:
                ShipTrackingMainViewModel.p1((ShipTrackingMainViewModel$_rcmdState$1$1) this.f21371b, obj);
                break;
        }
    }
}
