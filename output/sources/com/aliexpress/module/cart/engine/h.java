package com.aliexpress.module.cart.engine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29352b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f29351a = i12;
        this.f29352b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29351a) {
            case 0:
                CartPersistenceService.f((CartPersistenceService) this.f29352b);
                break;
            case 1:
                nt.g.b.a((nt.g.b) this.f29352b);
                break;
            default:
                xk0.a.H2((xk0.a) this.f29352b);
                break;
        }
    }
}
