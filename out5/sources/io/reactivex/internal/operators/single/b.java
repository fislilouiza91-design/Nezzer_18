package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<R> implements i<R> {
    public final AtomicReference<io.reactivex.disposables.b> a;
    public final i<? super R> b;

    public b(AtomicReference<io.reactivex.disposables.b> atomicReference, i<? super R> iVar) {
        this.a = atomicReference;
        this.b = iVar;
    }

    @Override // uu1.i
    public final void onComplete() {
        this.b.onComplete();
    }

    @Override // uu1.i
    public final void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // uu1.i
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.a, bVar);
    }

    @Override // uu1.i
    public final void onSuccess(R r) {
        this.b.onSuccess(r);
    }
}
