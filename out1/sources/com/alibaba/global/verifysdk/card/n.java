package com.alibaba.global.verifysdk.card;

import com.aliexpress.module.shippingmethod.v2.data.ShipTrackingRepository;
import com.facebook.FacebookException;
import com.facebook.internal.FeatureManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class n implements yu1.g, uu1.n, FeatureManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12583a;

    public /* synthetic */ n(Object obj) {
        this.f12583a = obj;
    }

    public void accept(Object obj) {
        CardViewModel.P0((CardViewModel$handleConfirm$6) this.f12583a, obj);
    }

    public void b(boolean z10) {
        FacebookException.a((String) this.f12583a, z10);
    }

    public void subscribe(uu1.m mVar) {
        ShipTrackingRepository.c((com.aliexpress.module.shippingmethod.v2.data.e) this.f12583a, mVar);
    }
}
