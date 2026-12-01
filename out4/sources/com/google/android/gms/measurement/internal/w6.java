package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w6 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ z6 b;

    public w6(z6 z6Var, boolean z) {
        this.b = z6Var;
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zG = this.b.a.g();
        x4 x4Var = this.b.a;
        boolean z = false;
        boolean z2 = x4Var.A != null && x4Var.A.booleanValue();
        this.b.a.A = Boolean.valueOf(this.a);
        if (z2 == this.a) {
            p3 p3Var = this.b.a.i;
            x4.k(p3Var);
            p3Var.n.b(Boolean.valueOf(this.a), "Default data collection state already set to");
        }
        if (this.b.a.g() != zG) {
            boolean zG2 = this.b.a.g();
            x4 x4Var2 = this.b.a;
            if (x4Var2.A != null && x4Var2.A.booleanValue()) {
                z = true;
            }
            if (zG2 != z) {
                p3 p3Var2 = this.b.a.i;
                x4.k(p3Var2);
                p3Var2.k.c(Boolean.valueOf(this.a), Boolean.valueOf(zG), "Default data collection is different than actual status");
            }
        } else {
            p3 p3Var3 = this.b.a.i;
            x4.k(p3Var3);
            p3Var3.k.c(Boolean.valueOf(this.a), Boolean.valueOf(zG), "Default data collection is different than actual status");
        }
        this.b.y();
    }
}
