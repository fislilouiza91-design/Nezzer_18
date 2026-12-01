package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T> implements t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<io.reactivex.disposables.b> f56091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t<? super T> f56092b;

    public f(AtomicReference<io.reactivex.disposables.b> atomicReference, t<? super T> tVar) {
        this.f56091a = atomicReference;
        this.f56092b = tVar;
    }

    @Override // uu1.t
    public final void onError(Throwable th2) {
        this.f56092b.onError(th2);
    }

    @Override // uu1.t
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.f56091a, bVar);
    }

    @Override // uu1.t
    public final void onSuccess(T t7) {
        this.f56092b.onSuccess(t7);
    }
}
