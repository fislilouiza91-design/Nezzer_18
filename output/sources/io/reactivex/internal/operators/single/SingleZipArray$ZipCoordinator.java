package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicInteger;
import uu1.t;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleZipArray$ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
    private static final long serialVersionUID = -5556924161382950569L;
    final t<? super R> downstream;
    final SingleZipArray$ZipSingleObserver<T>[] observers;
    final Object[] values;
    final h<? super Object[], ? extends R> zipper;

    public SingleZipArray$ZipCoordinator(t<? super R> tVar, int i12, h<? super Object[], ? extends R> hVar) {
        super(i12);
        this.downstream = tVar;
        this.zipper = hVar;
        SingleZipArray$ZipSingleObserver<T>[] singleZipArray$ZipSingleObserverArr = new SingleZipArray$ZipSingleObserver[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            singleZipArray$ZipSingleObserverArr[i13] = new SingleZipArray$ZipSingleObserver<>(this, i13);
        }
        this.observers = singleZipArray$ZipSingleObserverArr;
        this.values = new Object[i12];
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (getAndSet(0) > 0) {
            for (SingleZipArray$ZipSingleObserver<T> singleZipArray$ZipSingleObserver : this.observers) {
                singleZipArray$ZipSingleObserver.dispose();
            }
        }
    }

    public void disposeExcept(int i12) {
        SingleZipArray$ZipSingleObserver<T>[] singleZipArray$ZipSingleObserverArr = this.observers;
        int length = singleZipArray$ZipSingleObserverArr.length;
        for (int i13 = 0; i13 < i12; i13++) {
            singleZipArray$ZipSingleObserverArr[i13].dispose();
        }
        while (true) {
            i12++;
            if (i12 >= length) {
                return;
            } else {
                singleZipArray$ZipSingleObserverArr[i12].dispose();
            }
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
