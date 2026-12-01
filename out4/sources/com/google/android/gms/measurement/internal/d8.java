package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d8 implements Runnable {
    public final /* synthetic */ f8 a;

    public d8(f8 f8Var) {
        this.a = f8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f8 f8Var = this.a;
        g8 g8Var = f8Var.c;
        Context context = g8Var.a.a;
        f8Var.c.a.getClass();
        g8.t(g8Var, new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
