package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i0 implements ym.b, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13880a;

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return PaymentRadioItemViewModel.Y0((PaymentRadioItemViewModel) this.f13880a, aVar);
    }

    @Override // yu1.g
    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.X0((GalaxyPlaceOrderMainViewModel.AnonymousClass1) this.f13880a, obj);
    }
}
