package com.aliexpress.android.aeaicart.usecase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17213a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17213a) {
            case 0:
                CartCoreService.b();
                break;
            case 1:
                nw.d.c();
                break;
            default:
                sr.n.b();
                break;
        }
    }
}
