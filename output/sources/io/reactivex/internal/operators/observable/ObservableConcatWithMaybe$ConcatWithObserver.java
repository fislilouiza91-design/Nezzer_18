package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableConcatWithMaybe$ConcatWithObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<T>, uu1.i<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -1953724749712440952L;
    final uu1.q<? super T> downstream;
    boolean inMaybe;
    uu1.j<? extends T> other;

    public ObservableConcatWithMaybe$ConcatWithObserver(uu1.q<? super T> qVar, uu1.j<? extends T> jVar) {
        this.downstream = qVar;
        this.other = jVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.q
    public void onComplete() {
        if (this.inMaybe) {
            this.downstream.onComplete();
            return;
        }
        this.inMaybe = true;
        DisposableHelper.replace(this, null);
        uu1.j<? extends T> jVar = this.other;
        this.other = null;
        jVar.a(this);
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
        if (!DisposableHelper.setOnce(this, bVar) || this.inMaybe) {
            return;
        }
        this.downstream.onSubscribe(this);
    }

    @Override // uu1.i
    public void onSuccess(T t7) {
        this.downstream.onNext(t7);
        this.downstream.onComplete();
    }
}
