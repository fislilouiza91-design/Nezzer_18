package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements Runnable {
    public final Object a;
    public final long b;

    public d0(long j, c0 c0Var) {
        this.b = j;
        this.a = c0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.reactivex.internal.operators.observable.c0, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.onTimeout(this.b);
    }
}
