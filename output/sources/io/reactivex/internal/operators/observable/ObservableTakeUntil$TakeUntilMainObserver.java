package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableTakeUntil$TakeUntilMainObserver<T, U> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 1418547743690811973L;
    final uu1.q<? super T> downstream;
    final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();
    final ObservableTakeUntil$TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
    final AtomicThrowable error = new AtomicThrowable();

    public final class OtherObserver extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<U> {
        private static final long serialVersionUID = -8693423678067375039L;

        public OtherObserver() {
        }

        @Override // uu1.q
        public void onComplete() {
            ObservableTakeUntil$TakeUntilMainObserver.this.otherComplete();
        }

        @Override // uu1.q
        public void onError(Throwable th2) {
            ObservableTakeUntil$TakeUntilMainObserver.this.otherError(th2);
        }

        @Override // uu1.q
        public void onNext(U u12) {
            DisposableHelper.dispose(this);
            ObservableTakeUntil$TakeUntilMainObserver.this.otherComplete();
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableTakeUntil$TakeUntilMainObserver(uu1.q<? super T> qVar) {
        this.downstream = qVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.otherObserver);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    @Override // uu1.q
    public void onComplete() {
        DisposableHelper.dispose(this.otherObserver);
        io.reactivex.internal.util.d.c(this.downstream, this, this.error);
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        DisposableHelper.dispose(this.otherObserver);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        io.reactivex.internal.util.d.g(this.downstream, t7, this, this.error);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.upstream, bVar);
    }

    public void otherComplete() {
        DisposableHelper.dispose(this.upstream);
        io.reactivex.internal.util.d.c(this.downstream, this, this.error);
    }

    public void otherError(Throwable th2) {
        DisposableHelper.dispose(this.upstream);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }
}
