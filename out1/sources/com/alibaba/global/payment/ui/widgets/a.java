package com.alibaba.global.payment.ui.widgets;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import com.aliexpress.module.share.service.FinishListener;
import com.aliexpress.module.share.ui.AEShareV2Activity;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements CardHolderNameLayout.b, yu1.g, d61.f.a, FinishListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12309a;

    public /* synthetic */ a(Object obj) {
        this.f12309a = obj;
    }

    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.c1((GalaxyPlaceOrderMainViewModel.streamRefresh.1) this.f12309a, obj);
    }

    public void onFinishDialog() {
        ((AEShareV2Activity) this.f12309a).finish();
    }

    public Object run(d61.f.b bVar) {
        return SkySetPasswordActivity.m((SkySetPasswordActivity) this.f12309a, (d61.f.e) bVar);
    }
}
