package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ a3 c;

    public /* synthetic */ y0(a3 a3Var, long j, int i) {
        this.a = i;
        this.c = a3Var;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((z1) this.c).m(this.b);
                break;
            default:
                l7 l7Var = (l7) this.c;
                l7Var.a.m().j(this.b);
                l7Var.e = null;
                break;
        }
    }
}
