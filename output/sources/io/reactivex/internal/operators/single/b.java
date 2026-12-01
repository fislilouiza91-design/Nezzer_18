package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<R> implements i<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<io.reactivex.disposables.b> f56337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<? super R> f56338b;

    public b(AtomicReference<io.reactivex.disposables.b> atomicReference, i<? super R> iVar) {
        this.f56337a = atomicReference;
        this.f56338b = iVar;
    }

    @Override // uu1.i
    public final void onComplete() {
        this.f56338b.onComplete();
    }

    @Override // uu1.i
    public final void onError(Throwable th2) {
        this.f56338b.onError(th2);
    }

    @Override // uu1.i
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.f56337a, bVar);
    }

    @Override // uu1.i
    public final void onSuccess(R r6) {
        this.f56338b.onSuccess(r6);
    }
}
