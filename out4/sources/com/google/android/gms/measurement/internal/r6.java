package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r6 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ z6 b;

    public r6(z6 z6Var, AtomicReference atomicReference) {
        this.b = z6Var;
        this.a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        synchronized (this.a) {
            try {
                try {
                    AtomicReference atomicReference = this.a;
                    x4 x4Var = this.b.a;
                    f fVar = x4Var.g;
                    String strK = x4Var.o().k();
                    f3 f3Var = g3.M;
                    if (strK == null) {
                        fVar.getClass();
                        str = (String) f3Var.a(null);
                    } else {
                        str = (String) f3Var.a(fVar.c.e(strK, f3Var.a));
                    }
                    atomicReference.set(str);
                    this.a.notify();
                } catch (Throwable th) {
                    this.a.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
