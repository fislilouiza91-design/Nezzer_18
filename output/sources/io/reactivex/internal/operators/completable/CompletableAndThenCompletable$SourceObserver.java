package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableAndThenCompletable$SourceObserver extends AtomicReference<io.reactivex.disposables.b> implements uu1.b, io.reactivex.disposables.b {
    private static final long serialVersionUID = -4101678820158072998L;
    final uu1.b actualObserver;
    final c next;

    public CompletableAndThenCompletable$SourceObserver(uu1.b bVar, c cVar) {
        this.actualObserver = bVar;
        this.next = cVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.b
    public void onComplete() {
        this.next.a(new a(this, this.actualObserver));
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        this.actualObserver.onError(th2);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.actualObserver.onSubscribe(this);
        }
    }
}
