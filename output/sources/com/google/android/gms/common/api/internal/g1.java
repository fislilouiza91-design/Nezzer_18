package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LifecycleCallback f43322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f43323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f43324c;

    public g1(h1 h1Var, LifecycleCallback lifecycleCallback, String str) {
        this.f43324c = h1Var;
        this.f43322a = lifecycleCallback;
        this.f43323b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1 h1Var = this.f43324c;
        int i12 = h1Var.f43328b;
        LifecycleCallback lifecycleCallback = this.f43322a;
        if (i12 > 0) {
            Bundle bundle = h1Var.f43329c;
            lifecycleCallback.d(bundle != null ? bundle.getBundle(this.f43323b) : null);
        }
        if (h1Var.f43328b >= 2) {
            lifecycleCallback.g();
        }
        if (h1Var.f43328b >= 3) {
            lifecycleCallback.e();
        }
        if (h1Var.f43328b >= 4) {
            lifecycleCallback.h();
        }
    }
}
