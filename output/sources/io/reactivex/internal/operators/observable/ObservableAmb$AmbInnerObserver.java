package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableAmb$AmbInnerObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<T> {
    private static final long serialVersionUID = -1185974347409665484L;
    final uu1.q<? super T> downstream;
    final int index;
    final b<T> parent;
    boolean won;

    public ObservableAmb$AmbInnerObserver(b<T> bVar, int i12, uu1.q<? super T> qVar) {
        this.index = i12;
        this.downstream = qVar;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // uu1.q
    public void onComplete() {
        if (!this.won) {
            throw null;
        }
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        if (!this.won) {
            throw null;
        }
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        if (!this.won) {
            throw null;
        }
        this.downstream.onNext(t7);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
