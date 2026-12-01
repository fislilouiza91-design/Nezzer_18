package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0<T> implements uu1.q<T> {
    public final uu1.q<? super T> a;
    public final AtomicReference<io.reactivex.disposables.b> b;

    public b0(uu1.q<? super T> qVar, AtomicReference<io.reactivex.disposables.b> atomicReference) {
        this.a = qVar;
        this.b = atomicReference;
    }

    @Override // uu1.q
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // uu1.q
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // uu1.q
    public final void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.b, bVar);
    }
}
