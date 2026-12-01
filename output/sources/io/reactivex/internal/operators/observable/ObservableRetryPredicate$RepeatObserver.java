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

    public ObservableRetryPredicate$RepeatObserver(uu1.q<? super T> qVar, long j12, yu1.i<? super Throwable> iVar, SequentialDisposable sequentialDisposable, uu1.o<? extends T> oVar) {
        this.downstream = qVar;
        this.upstream = sequentialDisposable;
        this.source = oVar;
        this.predicate = iVar;
        this.remaining = j12;
    }

    @Override // uu1.q
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        long j12 = this.remaining;
        if (j12 != Long.MAX_VALUE) {
            this.remaining = j12 - 1;
        }
        if (j12 == 0) {
            this.downstream.onError(th2);
            return;
        }
        try {
            if (this.predicate.test(th2)) {
                subscribeNext();
            } else {
                this.downstream.onError(th2);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.a(th3);
            this.downstream.onError(new CompositeException(th2, th3));
        }
    }

    @Override // uu1.q
    public void onNext(T t7) {
        this.downstream.onNext(t7);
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
