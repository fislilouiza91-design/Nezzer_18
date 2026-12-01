package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0<T> implements uu1.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uu1.q<? super T> f56203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<io.reactivex.disposables.b> f56204b;

    public b0(uu1.q<? super T> qVar, AtomicReference<io.reactivex.disposables.b> atomicReference) {
        this.f56203a = qVar;
        this.f56204b = atomicReference;
    }

    @Override // uu1.q
    public final void onComplete() {
        this.f56203a.onComplete();
    }

    @Override // uu1.q
    public final void onError(Throwable th2) {
        this.f56203a.onError(th2);
    }

    @Override // uu1.q
    public final void onNext(T t7) {
        this.f56203a.onNext(t7);
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.f56204b, bVar);
    }
}
