package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i6 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ z6 b;

    public i6(z6 z6Var, long j) {
        this.b = z6Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.a;
        z6 z6Var = this.b;
        z6Var.q(j, true);
        z6Var.a.s().w(new AtomicReference());
    }
}
