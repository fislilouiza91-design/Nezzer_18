package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j9 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ com.alibaba.android.umbrella.performance.c c;

    public j9(com.alibaba.android.umbrella.performance.c cVar, String str, Bundle bundle) {
        this.c = cVar;
        this.a = str;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        com.alibaba.android.umbrella.performance.c cVar = this.c;
        s9 s9VarQ = ((m9) cVar.a).Q();
        m9 m9Var = (m9) cVar.a;
        ((ei1.c) m9Var.a()).getClass();
        zzau zzauVarN0 = s9VarQ.n0("_err", this.b, "auto", System.currentTimeMillis(), false);
        com.google.android.gms.common.internal.g.i(zzauVarN0);
        m9Var.k(zzauVarN0, this.a);
    }
}
