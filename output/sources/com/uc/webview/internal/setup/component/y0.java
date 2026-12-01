package com.uc.webview.internal.setup.component;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f49634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f49635b;

    public y0(z0 z0Var, boolean z12) {
        this.f49635b = z0Var;
        this.f49634a = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b1 b1Var = this.f49635b.f49640b;
        boolean z12 = this.f49634a;
        HashMap map = b1.f49457f;
        b1Var.a("U4Pars", z12);
    }
}
