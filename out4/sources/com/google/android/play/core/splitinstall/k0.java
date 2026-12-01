package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0 implements Runnable {
    public final /* synthetic */ f a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ l0 d;

    public k0(l0 l0Var, f fVar, int i, int i2) {
        this.d = l0Var;
        this.a = fVar;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.a;
        this.d.e(new f(fVar.a, this.b, this.c, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, fVar.i));
    }
}
