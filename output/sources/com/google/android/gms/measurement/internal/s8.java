package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f44478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8 f44479c;

    public s8(t8 t8Var, long j12, long j13) {
        this.f44479c = t8Var;
        this.f44477a = j12;
        this.f44478b = j13;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var = this.f44479c.f44533b.f44415a.f44631j;
        x4.k(v4Var);
        v4Var.o(new r8(this, 0));
    }
}
