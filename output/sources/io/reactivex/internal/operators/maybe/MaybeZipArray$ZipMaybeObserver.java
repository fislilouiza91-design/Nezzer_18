package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeZipArray$ZipMaybeObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements i<T> {
    private static final long serialVersionUID = 3323743579927613702L;
    final int index;
    final MaybeZipArray$ZipCoordinator<T, ?> parent;

    public MaybeZipArray$ZipMaybeObserver(MaybeZipArray$ZipCoordinator<T, ?> maybeZipArray$ZipCoordinator, int i12) {
        this.parent = maybeZipArray$ZipCoordinator;
        this.index = i12;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // uu1.i
    public void onComplete() {
        this.parent.innerComplete(this.index);
    }

    @Override // uu1.i
    public void onError(Throwable th2) {
        this.parent.innerError(th2, this.index);
    }

    @Override // uu1.i
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // uu1.i
    public void onSuccess(T t7) {
        this.parent.innerSuccess(t7, this.index);
    }
}
