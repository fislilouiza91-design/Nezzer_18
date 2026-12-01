package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k5 implements Callable {
    public final /* synthetic */ zzgv a;

    public k5(zzgv zzgvVar, zzau zzauVar, String str) {
        this.a = zzgvVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        zzgv zzgvVar = this.a;
        zzgvVar.a.e();
        e7 e7Var = zzgvVar.a.h;
        m9.I(e7Var);
        e7Var.g();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
