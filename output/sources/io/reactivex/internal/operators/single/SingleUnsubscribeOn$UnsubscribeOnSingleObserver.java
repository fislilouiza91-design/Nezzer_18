package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.r;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleUnsubscribeOn$UnsubscribeOnSingleObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements t<T>, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = 3256698449646456986L;
    final t<? super T> downstream;

    /* JADX INFO: renamed from: ds, reason: collision with root package name */
    io.reactivex.disposables.b f56325ds;
    final r scheduler;

    public SingleUnsubscribeOn$UnsubscribeOnSingleObserver(t<? super T> tVar, r rVar) {
        this.downstream = tVar;
        this.scheduler = rVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        io.reactivex.disposables.b andSet = getAndSet(disposableHelper);
        if (andSet != disposableHelper) {
            this.f56325ds = andSet;
            this.scheduler.c(this);
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.t
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        this.downstream.onSuccess(t7);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f56325ds.dispose();
    }
}
