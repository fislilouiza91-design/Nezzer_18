package io.reactivex.internal.operators.observable;

import android.R;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableMergeWithMaybe$MergeWithObserver<T> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    private static final long serialVersionUID = -4592979584110982903L;
    volatile boolean disposed;
    final uu1.q<? super T> downstream;
    volatile boolean mainDone;
    volatile int otherState;
    volatile av1.f<T> queue;
    T singleItem;
    final AtomicReference<io.reactivex.disposables.b> mainDisposable = new AtomicReference<>();
    final OtherObserver<T> otherObserver = new OtherObserver<>(this);
    final AtomicThrowable error = new AtomicThrowable();

    public static final class OtherObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements uu1.i<T> {
        private static final long serialVersionUID = -2935427570954647017L;
        final ObservableMergeWithMaybe$MergeWithObserver<T> parent;

        public OtherObserver(ObservableMergeWithMaybe$MergeWithObserver<T> observableMergeWithMaybe$MergeWithObserver) {
            this.parent = observableMergeWithMaybe$MergeWithObserver;
        }

        @Override // uu1.i
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // uu1.i
        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        @Override // uu1.i
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // uu1.i
        public void onSuccess(T t) {
            this.parent.otherSuccess(t);
        }
    }

    public ObservableMergeWithMaybe$MergeWithObserver(uu1.q<? super T> qVar) {
        this.downstream = qVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.disposed = true;
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
        if (getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        uu1.q<? super T> qVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.disposed) {
            if (this.error.get() != null) {
                this.singleItem = null;
                this.queue = null;
                qVar.onError(this.error.terminate());
                return;
            }
            int i = this.otherState;
            if (i == 1) {
                T t = this.singleItem;
                this.singleItem = null;
                this.otherState = 2;
                qVar.onNext(t);
                i = 2;
            }
            boolean z = this.mainDone;
            av1.f<T> fVar = this.queue;
            R.color colorVarPoll = fVar != null ? fVar.poll() : null;
            boolean z2 = colorVarPoll == null;
            if (z && z2 && i == 2) {
                this.queue = null;
                qVar.onComplete();
                return;
            } else if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                qVar.onNext(colorVarPoll);
            }
        }
        this.singleItem = null;
        this.queue = null;
    }

    public av1.f<T> getOrCreateQueue() {
        av1.f<T> fVar = this.queue;
        if (fVar != null) {
            return fVar;
        }
        io.reactivex.internal.queue.a aVar = new io.reactivex.internal.queue.a(uu1.e.a);
        this.queue = aVar;
        return aVar;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    @Override // uu1.q
    public void onComplete() {
        this.mainDone = true;
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        if (!this.error.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            DisposableHelper.dispose(this.mainDisposable);
            drain();
        }
    }

    @Override // uu1.q
    public void onNext(T t) {
        if (compareAndSet(0, 1)) {
            this.downstream.onNext(t);
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            getOrCreateQueue().offer(t);
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.mainDisposable, bVar);
    }

    public void otherComplete() {
        this.otherState = 2;
        drain();
    }

    public void otherError(Throwable th) {
        if (!this.error.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            DisposableHelper.dispose(this.mainDisposable);
            drain();
        }
    }

    public void otherSuccess(T t) {
        if (compareAndSet(0, 1)) {
            this.downstream.onNext(t);
            this.otherState = 2;
        } else {
            this.singleItem = t;
            this.otherState = 1;
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }
}
