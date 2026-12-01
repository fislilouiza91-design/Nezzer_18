package com.aliexpress.android.aeaicart.repo.requestqueue;

import com.aliexpress.module.coinsdk.service.account.CoinGrantCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16482b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f16481a = i12;
        this.f16482b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoinGrantCallback coinGrantCallback;
        switch (this.f16481a) {
            case 0:
                CartRequestQueueManager.a((CartRequestQueueManager) this.f16482b);
                break;
            case 1:
                hs0.d.a((hs0.d.c) this.f16482b);
                break;
            default:
                qm0.d dVar = (qm0.d) this.f16482b;
                if (dVar.f66634c.compareAndSet(0, 1) && (coinGrantCallback = dVar.f66632a) != null) {
                    coinGrantCallback.onComplete(dVar.f66633b);
                    break;
                }
                break;
        }
    }
}
