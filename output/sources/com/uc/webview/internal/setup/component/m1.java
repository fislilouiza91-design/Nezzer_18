package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f49555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f49556b;

    public m1(q1 q1Var, boolean z12) {
        this.f49556b = q1Var;
        this.f49555a = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q1 q1Var = this.f49556b;
        q1Var.f49584b.a(this.f49555a, q1Var.f49585c);
    }
}
