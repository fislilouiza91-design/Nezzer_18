package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class ObservableSampleWithObservable$SampleMainObserver<T> extends AtomicReference<T> implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -3517602651313910099L;
    final uu1.q<? super T> downstream;
    final AtomicReference<io.reactivex.disposables.b> other = new AtomicReference<>();
    final uu1.o<?> sampler;
    io.reactivex.disposables.b upstream;

    public ObservableSampleWithObservable$SampleMainObserver(uu1.q<? super T> qVar, uu1.o<?> oVar) {
        this.downstream = qVar;
        this.sampler = oVar;
    }

    public void complete() {
        this.upstream.dispose();
        completion();
    }

    public abstract void completion();

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.other);
        this.upstream.dispose();
    }

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    public void error(Throwable th2) {
        this.upstream.dispose();
        this.downstream.onError(th2);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.other.get() == DisposableHelper.DISPOSED;
    }

    @Override // uu1.q
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        completion();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        DisposableHelper.dispose(this.other);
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
            if (this.other.get() == null) {
                this.sampler.subscribe(new w(this));
            }
        }
    }

    public abstract void run();

    public boolean setOther(io.reactivex.disposables.b bVar) {
        return DisposableHelper.setOnce(this.other, bVar);
    }
}
