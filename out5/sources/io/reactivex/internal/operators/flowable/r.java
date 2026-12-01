package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements Runnable {
    public final Number a;
    public final long b;

    /* JADX WARN: Multi-variable type inference failed */
    public r(long j, q qVar) {
        this.b = j;
        this.a = (Number) qVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.reactivex.internal.operators.flowable.q, java.lang.Number] */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.onTimeout(this.b);
    }
}
