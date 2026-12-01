package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableWithLatestFromMany$WithLatestFromObserver<T, R> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 1577321883966341961L;
    final yu1.h<? super Object[], R> combiner;
    volatile boolean done;
    final uu1.q<? super R> downstream;
    final AtomicThrowable error;
    final ObservableWithLatestFromMany$WithLatestInnerObserver[] observers;
    final AtomicReference<io.reactivex.disposables.b> upstream;
    final AtomicReferenceArray<Object> values;

    public ObservableWithLatestFromMany$WithLatestFromObserver(uu1.q<? super R> qVar, yu1.h<? super Object[], R> hVar, int i12) {
        this.downstream = qVar;
        this.combiner = hVar;
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = new ObservableWithLatestFromMany$WithLatestInnerObserver[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            observableWithLatestFromMany$WithLatestInnerObserverArr[i13] = new ObservableWithLatestFromMany$WithLatestInnerObserver(this, i13);
        }
        this.observers = observableWithLatestFromMany$WithLatestInnerObserverArr;
        this.values = new AtomicReferenceArray<>(i12);
        this.upstream = new AtomicReference<>();
        this.error = new AtomicThrowable();
    }

    public void cancelAllBut(int i12) {
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = this.observers;
        for (int i13 = 0; i13 < observableWithLatestFromMany$WithLatestInnerObserverArr.length; i13++) {
            if (i13 != i12) {
                observableWithLatestFromMany$WithLatestInnerObserverArr[i13].dispose();
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        for (ObservableWithLatestFromMany$WithLatestInnerObserver observableWithLatestFromMany$WithLatestInnerObserver : this.observers) {
            observableWithLatestFromMany$WithLatestInnerObserver.dispose();
        }
    }

    public void innerComplete(int i12, boolean z12) {
        if (z12) {
            return;
        }
        this.done = true;
        cancelAllBut(i12);
        io.reactivex.internal.util.d.c(this.downstream, this, this.error);
    }

    public void innerError(int i12, Throwable th2) {
        this.done = true;
        DisposableHelper.dispose(this.upstream);
        cancelAllBut(i12);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }

    public void innerNext(int i12, Object obj) {
        this.values.set(i12, obj);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    @Override // uu1.q
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        io.reactivex.internal.util.d.c(this.downstream, this, this.error);
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        if (this.done) {
            bv1.a.b(th2);
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        if (this.done) {
            return;
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.values;
        int length = atomicReferenceArray.length();
        Object[] objArr = new Object[length + 1];
        int i12 = 0;
        objArr[0] = t7;
        while (i12 < length) {
            Object obj = atomicReferenceArray.get(i12);
            if (obj == null) {
                return;
            }
            i12++;
            objArr[i12] = obj;
        }
        try {
            R rApply = this.combiner.apply(objArr);
            io.reactivex.internal.functions.a.b(rApply, "combiner returned a null value");
            io.reactivex.internal.util.d.g(this.downstream, rApply, this, this.error);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            dispose();
            onError(th2);
        }
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.upstream, bVar);
    }

    public void subscribe(uu1.o<?>[] oVarArr, int i12) {
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = this.observers;
        AtomicReference<io.reactivex.disposables.b> atomicReference = this.upstream;
        for (int i13 = 0; i13 < i12 && !DisposableHelper.isDisposed(atomicReference.get()) && !this.done; i13++) {
            oVarArr[i13].subscribe(observableWithLatestFromMany$WithLatestInnerObserverArr[i13]);
        }
    }
}
