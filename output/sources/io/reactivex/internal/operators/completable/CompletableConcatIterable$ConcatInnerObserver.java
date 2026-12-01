package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import uu1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableConcatIterable$ConcatInnerObserver extends AtomicInteger implements uu1.b {
    private static final long serialVersionUID = -7965400327305809232L;
    final uu1.b downstream;
    final SequentialDisposable sd = new SequentialDisposable();
    final Iterator<? extends c> sources;

    public CompletableConcatIterable$ConcatInnerObserver(uu1.b bVar, Iterator<? extends c> it) {
        this.downstream = bVar;
        this.sources = it;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            Iterator<? extends c> it = this.sources;
            while (!this.sd.isDisposed()) {
                try {
                    if (!it.hasNext()) {
                        this.downstream.onComplete();
                        return;
                    }
                    try {
                        c next = it.next();
                        io.reactivex.internal.functions.a.b(next, "The CompletableSource returned is null");
                        next.a(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        this.downstream.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.a(th3);
                    this.downstream.onError(th3);
                    return;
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
