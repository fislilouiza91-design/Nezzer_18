package com.uc.webview.internal.setup.component;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ z0 b;

    public y0(z0 z0Var, boolean z) {
        this.b = z0Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b1 b1Var = this.b.b;
        boolean z = this.a;
        HashMap map = b1.f;
        b1Var.a("U4Pars", z);
    }
}
