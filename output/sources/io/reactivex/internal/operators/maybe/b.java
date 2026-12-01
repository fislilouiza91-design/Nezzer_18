package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<R> implements t<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<io.reactivex.disposables.b> f56161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<? super R> f56162b;

    public b(AtomicReference<io.reactivex.disposables.b> atomicReference, i<? super R> iVar) {
        this.f56161a = atomicReference;
        this.f56162b = iVar;
    }

    @Override // uu1.t
    public final void onError(Throwable th2) {
        this.f56162b.onError(th2);
    }

    @Override // uu1.t
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.f56161a, bVar);
    }

    @Override // uu1.t
    public final void onSuccess(R r6) {
        this.f56162b.onSuccess(r6);
    }
}
