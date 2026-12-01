package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<R> implements t<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<io.reactivex.disposables.b> f56159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t<? super R> f56160b;

    public a(AtomicReference<io.reactivex.disposables.b> atomicReference, t<? super R> tVar) {
        this.f56159a = atomicReference;
        this.f56160b = tVar;
    }

    @Override // uu1.t
    public final void onError(Throwable th2) {
        this.f56160b.onError(th2);
    }

    @Override // uu1.t
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.f56159a, bVar);
    }

    @Override // uu1.t
    public final void onSuccess(R r6) {
        this.f56160b.onSuccess(r6);
    }
}
