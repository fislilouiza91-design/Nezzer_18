package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 implements Runnable {
    public final /* synthetic */ ConnectionResult a;
    public final /* synthetic */ g0 b;

    public f0(g0 g0Var, ConnectionResult connectionResult) {
        this.b = g0Var;
        this.a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAccountAccessor iAccountAccessor;
        g0 g0Var = this.b;
        d0 d0Var = (d0) g0Var.f.j.get(g0Var.b);
        if (d0Var == null) {
            return;
        }
        ConnectionResult connectionResult = this.a;
        if (!connectionResult.isSuccess()) {
            d0Var.m(connectionResult, null);
            return;
        }
        g0Var.e = true;
        com.google.android.gms.common.api.a.f fVar = g0Var.a;
        if (fVar.e()) {
            if (!g0Var.e || (iAccountAccessor = g0Var.c) == null) {
                return;
            }
            fVar.h(iAccountAccessor, g0Var.d);
            return;
        }
        try {
            fVar.h(null, fVar.g());
        } catch (SecurityException unused) {
            fVar.a("Failed to get service from broker.");
            d0Var.m(new ConnectionResult(10), null);
        }
    }
}
