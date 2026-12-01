package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b1 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public b1(pl1.n0 n0Var, pl1.d dVar) {
        this.c = n0Var;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((f1) this.b).b((String) this.c, null);
                return;
            default:
                synchronized (((pl1.n0) this.c).c) {
                    try {
                        pl1.p0 p0Var = ((pl1.n0) this.c).b;
                        if (p0Var != null) {
                            ((pl1.d) this.b).d();
                            p0Var.a.countDown();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    public b1(f1 f1Var, String str) {
        this.b = f1Var;
        this.c = str;
    }
}
