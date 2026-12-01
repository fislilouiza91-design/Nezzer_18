package com.alibaba.global.payment.ui.widgets;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$checkout$5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements CardDateLayout.e, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f14446a;

    public /* synthetic */ d(Object obj) {
        this.f14446a = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.CardDateLayout.e
    public void a(String str) {
        AddCardView.j((AddCardView) this.f14446a, str);
    }

    @Override // yu1.g
    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel$checkout$5.invoke$lambda$1((GalaxyPlaceOrderMainViewModel$checkout$5.AnonymousClass2) this.f14446a, obj);
    }
}
