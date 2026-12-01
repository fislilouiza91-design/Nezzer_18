package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41095a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41097c;

    public b1(pl1.n0 n0Var, pl1.d dVar) {
        this.f41097c = n0Var;
        this.f41096b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f41095a) {
            case 0:
                ((f1) this.f41096b).b((String) this.f41097c, null);
                return;
            default:
                synchronized (((pl1.n0) this.f41097c).f65837c) {
                    try {
                        pl1.p0 p0Var = ((pl1.n0) this.f41097c).f65836b;
                        if (p0Var != null) {
                            ((pl1.d) this.f41096b).d();
                            p0Var.f65841a.countDown();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public b1(f1 f1Var, String str) {
        this.f41096b = f1Var;
        this.f41097c = str;
    }
}
