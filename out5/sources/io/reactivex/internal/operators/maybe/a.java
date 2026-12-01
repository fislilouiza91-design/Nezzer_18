package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<R> implements t<R> {
    public final AtomicReference<io.reactivex.disposables.b> a;
    public final t<? super R> b;

    public a(AtomicReference<io.reactivex.disposables.b> atomicReference, t<? super R> tVar) {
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
    public final void onSuccess(R r) {
        this.b.onSuccess(r);
    }
}
