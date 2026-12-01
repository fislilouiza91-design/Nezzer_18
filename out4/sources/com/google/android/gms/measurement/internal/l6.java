package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l6 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ z6 d;

    public l6(z6 z6Var, AtomicReference atomicReference, String str, String str2) {
        this.d = z6Var;
        this.a = atomicReference;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g8 g8VarS = this.d.a.s();
        g8VarS.g();
        g8VarS.h();
        g8VarS.s(new x7(g8VarS, this.a, this.b, this.c, g8VarS.p(false)));
    }
}
