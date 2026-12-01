package com.alibaba.sky.util;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements xi1.c, g {
    public final /* synthetic */ Object a;

    public void a(xi1.g gVar) {
        if (gVar.o()) {
            ((FirebaseAnalytics) this.a).setUserProperty("c_id", (String) gVar.k());
        }
    }

    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.T0((GalaxyPlaceOrderMainViewModel.handleEvent.2) this.a, obj);
    }
}
