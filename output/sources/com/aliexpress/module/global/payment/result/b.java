package com.aliexpress.module.global.payment.result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30922b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f30921a = i12;
        this.f30922b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30921a) {
            case 0:
                e.M1((e) this.f30922b);
                break;
            default:
                tw0.a.a((tw0.a) this.f30922b);
                break;
        }
    }
}
