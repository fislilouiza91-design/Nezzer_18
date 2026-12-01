package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import uu1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableConcatArray$ConcatInnerObserver extends AtomicInteger implements uu1.b {
    private static final long serialVersionUID = -7965400327305809232L;
    final uu1.b downstream;
    int index;
    final SequentialDisposable sd = new SequentialDisposable();
    final c[] sources;

    public CompletableConcatArray$ConcatInnerObserver(uu1.b bVar, c[] cVarArr) {
        this.downstream = bVar;
        this.sources = cVarArr;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            c[] cVarArr = this.sources;
            while (!this.sd.isDisposed()) {
                int i12 = this.index;
                this.index = i12 + 1;
                if (i12 == cVarArr.length) {
                    this.downstream.onComplete();
                    return;
                } else {
                    cVarArr[i12].a(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // uu1.b
    public void onComplete() {
        next();
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.sd.replace(bVar);
    }
}
