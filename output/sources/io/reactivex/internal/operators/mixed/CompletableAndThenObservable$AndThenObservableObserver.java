package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.o;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableAndThenObservable$AndThenObservableObserver<R> extends AtomicReference<b> implements q<R>, uu1.b, b {
    private static final long serialVersionUID = -8948264376121066672L;
    final q<? super R> downstream;
    o<? extends R> other;

    public CompletableAndThenObservable$AndThenObservableObserver(q<? super R> qVar, o<? extends R> oVar) {
        this.other = oVar;
        this.downstream = qVar;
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
        o<? extends R> oVar = this.other;
        if (oVar == null) {
            this.downstream.onComplete();
        } else {
            this.other = null;
            oVar.subscribe(this);
        }
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(R r6) {
        this.downstream.onNext(r6);
    }

    @Override // uu1.q
    public void onSubscribe(b bVar) {
        DisposableHelper.replace(this, bVar);
    }
}
