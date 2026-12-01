package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s4 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ v4 b;

    public s4(v4 v4Var, String str) {
        this.b = v4Var;
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        p3 p3Var = this.b.a.i;
        x4.k(p3Var);
        p3Var.f.b(th, this.a);
    }
}
