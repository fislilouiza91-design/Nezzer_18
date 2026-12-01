package com.aliexpress.module.home.v4.viewholder;

import com.aliexpress.module.global.payment.card.AuthCardPollingResultActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.service.eventcenter.a f31972b;

    public /* synthetic */ e(com.aliexpress.service.eventcenter.a aVar, int i12) {
        this.f31971a = i12;
        this.f31972b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31971a) {
            case 0:
                ANCESVenueWarmUpEntranceViewHolderSimple.k0((ANCESVenueWarmUpEntranceViewHolderSimple) this.f31972b);
                break;
            default:
                AuthCardPollingResultActivity.n((AuthCardPollingResultActivity) this.f31972b);
                break;
        }
    }
}
