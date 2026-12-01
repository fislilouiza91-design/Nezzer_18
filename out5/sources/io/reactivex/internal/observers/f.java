package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T> implements t<T> {
    public final AtomicReference<io.reactivex.disposables.b> a;
    public final t<? super T> b;

    public f(AtomicReference<io.reactivex.disposables.b> atomicReference, t<? super T> tVar) {
        this.a = atomicReference;
        this.b = tVar;
    }

    @Override // uu1.t
    public final void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // uu1.t
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.a, bVar);
    }

    @Override // uu1.t
    public final void onSuccess(T t) {
        this.b.onSuccess(t);
    }
}
