package com.google.android.gms.measurement.internal;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u8 extends m {
    public final /* synthetic */ v8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(v8 v8Var, r5 r5Var) {
        super(r5Var);
        this.e = v8Var;
    }

    @Override // com.google.android.gms.measurement.internal.m
    @WorkerThread
    public final void b() {
        v8 v8Var = this.e;
        v8Var.d.g();
        x8 x8Var = v8Var.d;
        x8Var.a.n.getClass();
        v8Var.a(SystemClock.elapsedRealtime(), false, false);
        x4 x4Var = x8Var.a;
        z1 z1VarM = x4Var.m();
        x4Var.n.getClass();
        z1VarM.j(SystemClock.elapsedRealtime());
    }
}
