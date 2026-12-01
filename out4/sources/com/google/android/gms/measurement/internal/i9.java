package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i9 implements Callable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ m9 b;

    public i9(m9 m9Var, zzq zzqVar) {
        this.b = m9Var;
        this.a = zzqVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        zzq zzqVar = this.a;
        String str = zzqVar.zza;
        com.google.android.gms.common.internal.g.i(str);
        m9 m9Var = this.b;
        u5 u5VarN = m9Var.N(str);
        zzha zzhaVar = zzha.ANALYTICS_STORAGE;
        if (u5VarN.f(zzhaVar) && u5.b(100, zzqVar.zzv).f(zzhaVar)) {
            return m9Var.J(zzqVar).K();
        }
        m9Var.d().n.a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
