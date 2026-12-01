package com.alibaba.global.payment.cards;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13109b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f13108a = i12;
        this.f13109b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13108a) {
            case 0:
                AuthCardPollingResultPageViewModel2.J1((AuthCardPollingResultPageViewModel2) this.f13109b);
                break;
            default:
                com.aliexpress.adc.bridge.systemwebview.net.adapter.b.a((com.aliexpress.adc.bridge.systemwebview.net.adapter.b) this.f13109b);
                break;
        }
    }
}
