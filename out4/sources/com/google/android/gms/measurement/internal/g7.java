package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g7 implements Runnable {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ f7 b;
    public final /* synthetic */ f7 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ l7 e;

    public g7(l7 l7Var, Bundle bundle, f7 f7Var, f7 f7Var2, long j) {
        this.e = l7Var;
        this.a = bundle;
        this.b = f7Var;
        this.c = f7Var2;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.a;
        bundle.remove(FirebaseAnalytics.Param.SCREEN_NAME);
        bundle.remove(FirebaseAnalytics.Param.SCREEN_CLASS);
        l7 l7Var = this.e;
        s9 s9Var = l7Var.a.l;
        x4.i(s9Var);
        l7Var.k(this.b, this.c, this.d, true, s9Var.m0(FirebaseAnalytics.Event.SCREEN_VIEW, bundle, null, false));
    }
}
