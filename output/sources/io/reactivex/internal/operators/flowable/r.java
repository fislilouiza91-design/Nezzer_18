package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Number f56142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56143b;

    /* JADX WARN: Multi-variable type inference failed */
    public r(long j12, q qVar) {
        this.f56143b = j12;
        this.f56142a = (Number) qVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.reactivex.internal.operators.flowable.q, java.lang.Number] */
    @Override // java.lang.Runnable
    public final void run() {
        this.f56142a.onTimeout(this.f56143b);
    }
}
