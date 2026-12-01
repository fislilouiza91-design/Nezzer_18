package com.aliexpress.module.launcher.biz.task;

import android.app.Application;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements d61.f.a, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f32170a;

    public /* synthetic */ c(Object obj) {
        this.f32170a = obj;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.P0((GalaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3) this.f32170a, obj);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return InitCookieManager.m89onExcute$lambda0((Application) this.f32170a, (d61.f.e) bVar);
    }
}
