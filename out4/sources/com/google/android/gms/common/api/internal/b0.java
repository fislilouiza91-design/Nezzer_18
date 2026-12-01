package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 implements Runnable {
    public final /* synthetic */ c0 a;

    public b0(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.api.a.f fVar = this.a.a.b;
        fVar.a(fVar.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
