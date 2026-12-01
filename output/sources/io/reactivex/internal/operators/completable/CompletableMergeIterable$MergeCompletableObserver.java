package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableMergeIterable$MergeCompletableObserver extends AtomicBoolean implements uu1.b {
    private static final long serialVersionUID = -7730517613164279224L;
    final uu1.b downstream;
    final io.reactivex.disposables.a set;
    final AtomicInteger wip;

    public CompletableMergeIterable$MergeCompletableObserver(uu1.b bVar, io.reactivex.disposables.a aVar, AtomicInteger atomicInteger) {
        this.downstream = bVar;
        this.set = aVar;
        this.wip = atomicInteger;
    }

    @Override // uu1.b
    public void onComplete() {
        if (this.wip.decrementAndGet() == 0 && compareAndSet(false, true)) {
            this.downstream.onComplete();
        }
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        this.set.dispose();
        if (compareAndSet(false, true)) {
            this.downstream.onError(th2);
        } else {
            bv1.a.b(th2);
        }
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.set.b(bVar);
    }
}
