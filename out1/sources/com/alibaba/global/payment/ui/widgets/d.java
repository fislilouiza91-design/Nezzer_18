package com.alibaba.global.payment.ui.widgets;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements CardDateLayout.e, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12329a;

    public /* synthetic */ d(Object obj) {
        this.f12329a = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.CardDateLayout.e
    public void a(String str) {
        AddCardView.j((AddCardView) this.f12329a, str);
    }

    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.checkout.5.b((GalaxyPlaceOrderMainViewModel.checkout.5.2) this.f12329a, obj);
    }
}
