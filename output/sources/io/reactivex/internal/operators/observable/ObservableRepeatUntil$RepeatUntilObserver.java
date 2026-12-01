package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableRepeatUntil$RepeatUntilObserver<T> extends AtomicInteger implements uu1.q<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final uu1.q<? super T> downstream;
    final uu1.o<? extends T> source;
    final yu1.e stop;
    final SequentialDisposable upstream;

    public ObservableRepeatUntil$RepeatUntilObserver(uu1.q<? super T> qVar, yu1.e eVar, SequentialDisposable sequentialDisposable, uu1.o<? extends T> oVar) {
        this.downstream = qVar;
        this.upstream = sequentialDisposable;
        this.source = oVar;
        this.stop = eVar;
    }

    @Override // uu1.q
    public void onComplete() {
        try {
            if (this.stop.getAsBoolean()) {
                this.downstream.onComplete();
            } else {
                subscribeNext();
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(th2);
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
        this.upstream.replace(bVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            do {
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
