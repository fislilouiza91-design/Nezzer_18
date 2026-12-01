package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableRetryPredicate$RepeatObserver<T> extends AtomicInteger implements uu1.q<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final uu1.q<? super T> downstream;
    final yu1.i<? super Throwable> predicate;
    long remaining;
    final uu1.o<? extends T> source;
    final SequentialDisposable upstream;

    public ObservableRetryPredicate$RepeatObserver(uu1.q<? super T> qVar, long j, yu1.i<? super Throwable> iVar, SequentialDisposable sequentialDisposable, uu1.o<? extends T> oVar) {
        this.downstream = qVar;
        this.upstream = sequentialDisposable;
        this.source = oVar;
        this.predicate = iVar;
        this.remaining = j;
    }

    @Override // uu1.q
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j == 0) {
            this.downstream.onError(th);
            return;
        }
        try {
            if (this.predicate.test(th)) {
                subscribeNext();
            } else {
                this.downstream.onError(th);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // uu1.q
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.upstream.replace(bVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.upstream.isDisposed()) {
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
