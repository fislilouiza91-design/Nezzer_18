package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c.b, yu1.g {
    public final /* synthetic */ Object a;

    public /* synthetic */ i(Object obj) {
        this.a = obj;
    }

    @Override // com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c.b
    public void a(hz.c cVar) {
        RcmdTabPageViewModel$refresh$1.m459invokeSuspend$lambda0((RcmdTabPageViewModel) this.a, cVar);
    }

    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.O0((GalaxyPlaceOrderMainViewModel.loadFillCardPage.1) this.a, obj);
    }
}
