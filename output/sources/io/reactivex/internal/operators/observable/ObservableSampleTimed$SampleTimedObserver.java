package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class ObservableSampleTimed$SampleTimedObserver<T> extends AtomicReference<T> implements uu1.q<T>, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final uu1.q<? super T> downstream;
    final long period;
    final uu1.r scheduler;
    final AtomicReference<io.reactivex.disposables.b> timer = new AtomicReference<>();
    final TimeUnit unit;
    io.reactivex.disposables.b upstream;

    public ObservableSampleTimed$SampleTimedObserver(uu1.q<? super T> qVar, long j12, TimeUnit timeUnit, uu1.r rVar) {
        this.downstream = qVar;
        this.period = j12;
        this.unit = timeUnit;
        this.scheduler = rVar;
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    @Override // io.reactivex.disposables.b
    public void dispose() {
        cancelTimer();
        this.upstream.dispose();
    }

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // uu1.q
    public void onComplete() {
        cancelTimer();
        complete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        cancelTimer();
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        lazySet(t7);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
            uu1.r rVar = this.scheduler;
            long j12 = this.period;
            DisposableHelper.replace(this.timer, rVar.e(this, j12, j12, this.unit));
        }
    }
}
