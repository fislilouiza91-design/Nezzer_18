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
                int i = this.index;
                this.index = i + 1;
                if (i == cVarArr.length) {
                    this.downstream.onComplete();
                    return;
                } else {
                    cVarArr[i].a(this);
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
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.sd.replace(bVar);
    }
}
