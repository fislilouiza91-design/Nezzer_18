package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f56239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56240b;

    public d0(long j12, c0 c0Var) {
        this.f56240b = j12;
        this.f56239a = c0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.reactivex.internal.operators.observable.c0, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        this.f56239a.onTimeout(this.f56240b);
    }
}
