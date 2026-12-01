package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicInteger;
import uu1.i;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeZipArray$ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
    private static final long serialVersionUID = -5556924161382950569L;
    final i<? super R> downstream;
    final MaybeZipArray$ZipMaybeObserver<T>[] observers;
    final Object[] values;
    final h<? super Object[], ? extends R> zipper;

    public MaybeZipArray$ZipCoordinator(i<? super R> iVar, int i12, h<? super Object[], ? extends R> hVar) {
        super(i12);
        this.downstream = iVar;
        this.zipper = hVar;
        MaybeZipArray$ZipMaybeObserver<T>[] maybeZipArray$ZipMaybeObserverArr = new MaybeZipArray$ZipMaybeObserver[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            maybeZipArray$ZipMaybeObserverArr[i13] = new MaybeZipArray$ZipMaybeObserver<>(this, i13);
        }
        this.observers = maybeZipArray$ZipMaybeObserverArr;
        this.values = new Object[i12];
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (getAndSet(0) > 0) {
            for (MaybeZipArray$ZipMaybeObserver<T> maybeZipArray$ZipMaybeObserver : this.observers) {
                maybeZipArray$ZipMaybeObserver.dispose();
            }
        }
    }

    public void disposeExcept(int i12) {
        MaybeZipArray$ZipMaybeObserver<T>[] maybeZipArray$ZipMaybeObserverArr = this.observers;
        int length = maybeZipArray$ZipMaybeObserverArr.length;
        for (int i13 = 0; i13 < i12; i13++) {
            maybeZipArray$ZipMaybeObserverArr[i13].dispose();
        }
        while (true) {
            i12++;
            if (i12 >= length) {
                return;
            } else {
                maybeZipArray$ZipMaybeObserverArr[i12].dispose();
            }
        }
    }

    public void innerComplete(int i12) {
        if (getAndSet(0) > 0) {
            disposeExcept(i12);
            this.downstream.onComplete();
        }
    }

    public void innerError(Throwable th2, int i12) {
        if (getAndSet(0) <= 0) {
            bv1.a.b(th2);
        } else {
            disposeExcept(i12);
            this.downstream.onError(th2);
        }
    }

    public void innerSuccess(T t7, int i12) {
        this.values[i12] = t7;
        if (decrementAndGet() == 0) {
            try {
                R rApply = this.zipper.apply(this.values);
                io.reactivex.internal.functions.a.b(rApply, "The zipper returned a null value");
                this.downstream.onSuccess(rApply);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                this.downstream.onError(th2);
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() <= 0;
    }
}
