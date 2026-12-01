package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0 b;

    public a0(d0 d0Var, int i) {
        this.b = d0Var;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f(this.a);
    }
}
