package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableRepeat$RepeatObserver<T> extends AtomicInteger implements uu1.q<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final uu1.q<? super T> downstream;
    long remaining;
    final SequentialDisposable sd;
    final uu1.o<? extends T> source;

    public ObservableRepeat$RepeatObserver(uu1.q<? super T> qVar, long j12, SequentialDisposable sequentialDisposable, uu1.o<? extends T> oVar) {
        this.downstream = qVar;
        this.sd = sequentialDisposable;
        this.source = oVar;
        this.remaining = j12;
    }

    @Override // uu1.q
    public void onComplete() {
        long j12 = this.remaining;
        if (j12 != Long.MAX_VALUE) {
            this.remaining = j12 - 1;
        }
        if (j12 != 0) {
            subscribeNext();
        } else {
            this.downstream.onComplete();
        }
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        this.downstream.onNext(t7);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.sd.replace(bVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.sd.isDisposed()) {
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
