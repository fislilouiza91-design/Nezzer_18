package io.reactivex.internal.observers;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CallbackCompletableObserver extends AtomicReference<io.reactivex.disposables.b> implements uu1.b, io.reactivex.disposables.b, g<Throwable> {
    private static final long serialVersionUID = -4361286194466301354L;
    final yu1.a onComplete;
    final g<? super Throwable> onError;

    public CallbackCompletableObserver(yu1.a aVar) {
        this.onError = this;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // uu1.b
    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            bv1.a.b(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.a(th3);
            bv1.a.b(th3);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // yu1.g
    public void accept(Throwable th2) {
        bv1.a.b(new OnErrorNotImplementedException(th2));
    }

    public CallbackCompletableObserver(g<? super Throwable> gVar, yu1.a aVar) {
        this.onError = gVar;
        this.onComplete = aVar;
    }
}
