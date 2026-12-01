package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservablePublish$InnerDisposable<T> extends AtomicReference<Object> implements io.reactivex.disposables.b {
    private static final long serialVersionUID = -1100270633763673112L;
    final uu1.q<? super T> child;

    public ObservablePublish$InnerDisposable(uu1.q<? super T> qVar) {
        this.child = qVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        Object andSet = getAndSet(this);
        if (andSet == null || andSet == this) {
            return;
        }
        throw null;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == this;
    }

    public void setParent(u<T> uVar) {
        if (compareAndSet(null, uVar)) {
            return;
        }
        uVar.getClass();
        throw null;
    }
}
