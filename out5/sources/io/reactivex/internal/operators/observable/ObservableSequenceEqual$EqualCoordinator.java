package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableSequenceEqual$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.disposables.b {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final yu1.d<? super T, ? super T> comparer;
    final uu1.q<? super Boolean> downstream;
    final uu1.o<? extends T> first;
    final x<T>[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final uu1.o<? extends T> second;
    T v1;
    T v2;

    public ObservableSequenceEqual$EqualCoordinator(uu1.q<? super Boolean> qVar, int i, uu1.o<? extends T> oVar, uu1.o<? extends T> oVar2, yu1.d<? super T, ? super T> dVar) {
        this.downstream = qVar;
        this.first = oVar;
        this.second = oVar2;
        this.comparer = dVar;
        this.observers = new x[]{new x<>(this, 0, i), new x<>(this, 1, i)};
    }

    public void cancel(io.reactivex.internal.queue.a<T> aVar, io.reactivex.internal.queue.a<T> aVar2) {
        this.cancelled = true;
        aVar.clear();
        aVar2.clear();
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.resources.dispose();
        if (getAndIncrement() == 0) {
            x<T>[] xVarArr = this.observers;
            xVarArr[0].b.clear();
            xVarArr[1].b.clear();
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() != 0) {
            return;
        }
        x<T>[] xVarArr = this.observers;
        x<T> xVar = xVarArr[0];
        io.reactivex.internal.queue.a<T> aVar = xVar.b;
        x<T> xVar2 = xVarArr[1];
        io.reactivex.internal.queue.a<T> aVar2 = xVar2.b;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z = xVar.d;
            if (z && (th2 = xVar.e) != null) {
                cancel(aVar, aVar2);
                this.downstream.onError(th2);
                return;
            }
            boolean z2 = xVar2.d;
            if (z2 && (th = xVar2.e) != null) {
                cancel(aVar, aVar2);
                this.downstream.onError(th);
                return;
            }
            if (this.v1 == null) {
                this.v1 = aVar.poll();
            }
            boolean z3 = this.v1 == null;
            if (this.v2 == null) {
                this.v2 = aVar2.poll();
            }
            T t = this.v2;
            boolean z4 = t == null;
            if (z && z2 && z3 && z4) {
                this.downstream.onNext(Boolean.TRUE);
                this.downstream.onComplete();
                return;
            }
            if (z && z2 && z3 != z4) {
                cancel(aVar, aVar2);
                this.downstream.onNext(Boolean.FALSE);
                this.downstream.onComplete();
                return;
            }
            if (!z3 && !z4) {
                try {
                    yu1.d<? super T, ? super T> dVar = this.comparer;
                    T t2 = this.v1;
                    ((io.reactivex.internal.functions.a.C0074a) dVar).getClass();
                    if (!io.reactivex.internal.functions.a.a(t2, t)) {
                        cancel(aVar, aVar2);
                        this.downstream.onNext(Boolean.FALSE);
                        this.downstream.onComplete();
                        return;
                    }
                    this.v1 = null;
                    this.v2 = null;
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.a(th3);
                    cancel(aVar, aVar2);
                    this.downstream.onError(th3);
                    return;
                }
            }
            if (z3 || z4) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        aVar.clear();
        aVar2.clear();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean setDisposable(io.reactivex.disposables.b bVar, int i) {
        return this.resources.setResource(i, bVar);
    }

    public void subscribe() {
        x<T>[] xVarArr = this.observers;
        this.first.subscribe(xVarArr[0]);
        this.second.subscribe(xVarArr[1]);
    }
}
