package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableMergeWithCompletable$MergeWithObserver<T> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -4592979584110982903L;
    final uu1.q<? super T> downstream;
    volatile boolean mainDone;
    volatile boolean otherDone;
    final AtomicReference<io.reactivex.disposables.b> mainDisposable = new AtomicReference<>();
    final OtherObserver otherObserver = new OtherObserver(this);
    final AtomicThrowable error = new AtomicThrowable();

    public static final class OtherObserver extends AtomicReference<io.reactivex.disposables.b> implements uu1.b {
        private static final long serialVersionUID = -2935427570954647017L;
        final ObservableMergeWithCompletable$MergeWithObserver<?> parent;

        public OtherObserver(ObservableMergeWithCompletable$MergeWithObserver<?> observableMergeWithCompletable$MergeWithObserver) {
            this.parent = observableMergeWithCompletable$MergeWithObserver;
        }

        @Override // uu1.b
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // uu1.b
        public void onError(Throwable th2) {
            this.parent.otherError(th2);
        }

        @Override // uu1.b
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableMergeWithCompletable$MergeWithObserver(uu1.q<? super T> qVar) {
        this.downstream = qVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    @Override // uu1.q
    public void onComplete() {
        this.mainDone = true;
        if (this.otherDone) {
            io.reactivex.internal.util.d.c(this.downstream, this, this.error);
        }
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        DisposableHelper.dispose(this.mainDisposable);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        io.reactivex.internal.util.d.g(this.downstream, t7, this, this.error);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.mainDisposable, bVar);
    }

    public void otherComplete() {
        this.otherDone = true;
        if (this.mainDone) {
            io.reactivex.internal.util.d.c(this.downstream, this, this.error);
        }
    }

    public void otherError(Throwable th2) {
        DisposableHelper.dispose(this.mainDisposable);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }
}
