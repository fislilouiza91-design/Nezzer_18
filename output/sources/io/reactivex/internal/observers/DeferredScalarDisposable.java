package io.reactivex.internal.observers;

import io.reactivex.annotations.Nullable;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final q<? super T> downstream;
    protected T value;

    public DeferredScalarDisposable(q<? super T> qVar) {
        this.downstream = qVar;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(T t7) {
        int i12 = get();
        if ((i12 & 54) != 0) {
            return;
        }
        q<? super T> qVar = this.downstream;
        if (i12 == 8) {
            this.value = t7;
            lazySet(16);
            qVar.onNext(null);
        } else {
            lazySet(2);
            qVar.onNext(t7);
        }
        if (get() != 4) {
            qVar.onComplete();
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th2) {
        if ((get() & 54) != 0) {
            bv1.a.b(th2);
        } else {
            lazySet(2);
            this.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    @Nullable
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t7 = this.value;
        this.value = null;
        lazySet(32);
        return t7;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.c
    public final int requestFusion(int i12) {
        if ((i12 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
