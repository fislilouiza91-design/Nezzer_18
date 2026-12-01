package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g1 implements Runnable {
    public final /* synthetic */ LifecycleCallback a;
    public final /* synthetic */ String b;
    public final /* synthetic */ h1 c;

    public g1(h1 h1Var, LifecycleCallback lifecycleCallback, String str) {
        this.c = h1Var;
        this.a = lifecycleCallback;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1 h1Var = this.c;
        int i = h1Var.b;
        LifecycleCallback lifecycleCallback = this.a;
        if (i > 0) {
            Bundle bundle = h1Var.c;
            lifecycleCallback.d(bundle != null ? bundle.getBundle(this.b) : null);
        }
        if (h1Var.b >= 2) {
            lifecycleCallback.g();
        }
        if (h1Var.b >= 3) {
            lifecycleCallback.e();
        }
        if (h1Var.b >= 4) {
            lifecycleCallback.h();
        }
    }
}
