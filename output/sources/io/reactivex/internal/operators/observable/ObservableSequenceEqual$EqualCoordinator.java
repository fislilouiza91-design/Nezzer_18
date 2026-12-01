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

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    T f56182v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    T f56183v2;

    public ObservableSequenceEqual$EqualCoordinator(uu1.q<? super Boolean> qVar, int i12, uu1.o<? extends T> oVar, uu1.o<? extends T> oVar2, yu1.d<? super T, ? super T> dVar) {
        this.downstream = qVar;
        this.first = oVar;
        this.second = oVar2;
        this.comparer = dVar;
        this.observers = new x[]{new x<>(this, 0, i12), new x<>(this, 1, i12)};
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
            xVarArr[0].f56302b.clear();
            xVarArr[1].f56302b.clear();
        }
    }

    public void drain() {
        Throwable th2;
        Throwable th3;
        if (getAndIncrement() != 0) {
            return;
        }
        x<T>[] xVarArr = this.observers;
        x<T> xVar = xVarArr[0];
        io.reactivex.internal.queue.a<T> aVar = xVar.f56302b;
        x<T> xVar2 = xVarArr[1];
        io.reactivex.internal.queue.a<T> aVar2 = xVar2.f56302b;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z12 = xVar.f56304d;
            if (z12 && (th3 = xVar.f56305e) != null) {
                cancel(aVar, aVar2);
                this.downstream.onError(th3);
                return;
            }
            boolean z13 = xVar2.f56304d;
            if (z13 && (th2 = xVar2.f56305e) != null) {
                cancel(aVar, aVar2);
                this.downstream.onError(th2);
                return;
            }
            if (this.f56182v1 == null) {
                this.f56182v1 = aVar.poll();
            }
            boolean z14 = this.f56182v1 == null;
            if (this.f56183v2 == null) {
                this.f56183v2 = aVar2.poll();
            }
            T t7 = this.f56183v2;
            boolean z15 = t7 == null;
            if (z12 && z13 && z14 && z15) {
                this.downstream.onNext(Boolean.TRUE);
                this.downstream.onComplete();
                return;
            }
            if (z12 && z13 && z14 != z15) {
                cancel(aVar, aVar2);
                this.downstream.onNext(Boolean.FALSE);
                this.downstream.onComplete();
                return;
            }
            if (!z14 && !z15) {
                try {
                    yu1.d<? super T, ? super T> dVar = this.comparer;
                    T t12 = this.f56182v1;
                    ((io.reactivex.internal.functions.a.C0638a) dVar).getClass();
                    if (!io.reactivex.internal.functions.a.a(t12, t7)) {
                        cancel(aVar, aVar2);
                        this.downstream.onNext(Boolean.FALSE);
                        this.downstream.onComplete();
                        return;
                    }
                    this.f56182v1 = null;
                    this.f56183v2 = null;
                } catch (Throwable th4) {
                    io.reactivex.exceptions.a.a(th4);
                    cancel(aVar, aVar2);
                    this.downstream.onError(th4);
                    return;
                }
            }
            if (z14 || z15) {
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

    public boolean setDisposable(io.reactivex.disposables.b bVar, int i12) {
        return this.resources.setResource(i12, bVar);
    }

    public void subscribe() {
        x<T>[] xVarArr = this.observers;
        this.first.subscribe(xVarArr[0]);
        this.second.subscribe(xVarArr[1]);
    }
}
