package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t6 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ z6 b;

    public t6(z6 z6Var, AtomicReference atomicReference) {
        this.b = z6Var;
        this.a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            try {
                try {
                    AtomicReference atomicReference = this.a;
                    x4 x4Var = this.b.a;
                    atomicReference.set(Integer.valueOf(x4Var.g.j(x4Var.o().k(), g3.O)));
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
