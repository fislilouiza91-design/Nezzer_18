package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableWithLatestFrom$WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -312246233408980075L;
    final yu1.c<? super T, ? super U, ? extends R> combiner;
    final uu1.q<? super R> downstream;
    final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();
    final AtomicReference<io.reactivex.disposables.b> other = new AtomicReference<>();

    public ObservableWithLatestFrom$WithLatestFromObserver(uu1.q<? super R> qVar, yu1.c<? super T, ? super U, ? extends R> cVar) {
        this.downstream = qVar;
        this.combiner = cVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.other);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    @Override // uu1.q
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        DisposableHelper.dispose(this.other);
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        U u12 = get();
        if (u12 != null) {
            try {
                R rApply = this.combiner.apply(t7, u12);
                io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                this.downstream.onNext(rApply);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                dispose();
                this.downstream.onError(th2);
            }
        }
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.upstream, bVar);
    }

    public void otherError(Throwable th2) {
        DisposableHelper.dispose(this.upstream);
        this.downstream.onError(th2);
    }

    public boolean setOther(io.reactivex.disposables.b bVar) {
        return DisposableHelper.setOnce(this.other, bVar);
    }
}
