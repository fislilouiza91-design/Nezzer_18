package io.reactivex.internal.operators.observable;

import android.R;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableSwitchMap$SwitchMapObserver<T, R> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    static final ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final uu1.q<? super R> downstream;
    final yu1.h<? super T, ? extends uu1.o<? extends R>> mapper;
    volatile long unique;
    io.reactivex.disposables.b upstream;
    final AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
    final AtomicThrowable errors = new AtomicThrowable();

    static {
        ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> observableSwitchMap$SwitchMapInnerObserver = new ObservableSwitchMap$SwitchMapInnerObserver<>(null, -1L, 1);
        CANCELLED = observableSwitchMap$SwitchMapInnerObserver;
        observableSwitchMap$SwitchMapInnerObserver.cancel();
    }

    public ObservableSwitchMap$SwitchMapObserver(uu1.q<? super R> qVar, yu1.h<? super T, ? extends uu1.o<? extends R>> hVar, int i, boolean z) {
        this.downstream = qVar;
        this.mapper = hVar;
        this.bufferSize = i;
        this.delayErrors = z;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        disposeInner();
    }

    public void disposeInner() {
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> andSet;
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver = this.active.get();
        ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> observableSwitchMap$SwitchMapInnerObserver2 = CANCELLED;
        if (observableSwitchMap$SwitchMapInnerObserver == observableSwitchMap$SwitchMapInnerObserver2 || (andSet = this.active.getAndSet((ObservableSwitchMap$SwitchMapInnerObserver<T, R>) observableSwitchMap$SwitchMapInnerObserver2)) == observableSwitchMap$SwitchMapInnerObserver2 || andSet == null) {
            return;
        }
        andSet.cancel();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0010 A[SYNTHETIC] */
    public void drain() {
        av1.g<R> gVar;
        R.color colorVarPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        uu1.q<? super R> qVar = this.downstream;
        AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> atomicReference = this.active;
        boolean z = this.delayErrors;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.done) {
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    if (z2) {
                        Throwable th = this.errors.get();
                        if (th != null) {
                            qVar.onError(th);
                            return;
                        } else {
                            qVar.onComplete();
                            return;
                        }
                    }
                } else if (this.errors.get() != null) {
                    qVar.onError(this.errors.terminate());
                    return;
                } else if (z2) {
                    qVar.onComplete();
                    return;
                }
            }
            ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver = atomicReference.get();
            if (observableSwitchMap$SwitchMapInnerObserver != null && (gVar = observableSwitchMap$SwitchMapInnerObserver.queue) != null) {
                if (observableSwitchMap$SwitchMapInnerObserver.done) {
                    boolean zIsEmpty = gVar.isEmpty();
                    if (z) {
                        if (zIsEmpty) {
                            while (!atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver, null) && atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver) {
                            }
                        }
                    } else if (this.errors.get() != null) {
                        qVar.onError(this.errors.terminate());
                        return;
                    } else if (zIsEmpty) {
                        while (!atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver, null) && atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver) {
                        }
                    }
                }
                boolean z3 = false;
                while (!this.cancelled) {
                    if (observableSwitchMap$SwitchMapInnerObserver == atomicReference.get()) {
                        if (!z && this.errors.get() != null) {
                            qVar.onError(this.errors.terminate());
                            return;
                        }
                        boolean z4 = observableSwitchMap$SwitchMapInnerObserver.done;
                        try {
                            colorVarPoll = gVar.poll();
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.a(th2);
                            this.errors.addThrowable(th2);
                            while (!atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver, null) && atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver) {
                            }
                            if (z) {
                                observableSwitchMap$SwitchMapInnerObserver.cancel();
                            } else {
                                disposeInner();
                                this.upstream.dispose();
                                this.done = true;
                            }
                            colorVarPoll = null;
                            z3 = true;
                        }
                        boolean z5 = colorVarPoll == null;
                        if (z4 && z5) {
                            while (!atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver, null) && atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver) {
                            }
                        } else if (!z5) {
                            qVar.onNext(colorVarPoll);
                        }
                        if (z3) {
                            continue;
                        }
                    }
                    z3 = true;
                    if (z3) {
                        continue;
                    }
                }
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void innerError(ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver, Throwable th) {
        if (observableSwitchMap$SwitchMapInnerObserver.index != this.unique || !this.errors.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (!this.delayErrors) {
            this.upstream.dispose();
        }
        observableSwitchMap$SwitchMapInnerObserver.done = true;
        drain();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // uu1.q
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        if (this.done || !this.errors.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (!this.delayErrors) {
            disposeInner();
        }
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onNext(T t) {
        long j = this.unique + 1;
        this.unique = j;
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver = this.active.get();
        if (observableSwitchMap$SwitchMapInnerObserver != null) {
            observableSwitchMap$SwitchMapInnerObserver.cancel();
        }
        try {
            uu1.o<? extends R> oVarApply = this.mapper.apply(t);
            io.reactivex.internal.functions.a.b(oVarApply, "The ObservableSource returned is null");
            uu1.o<? extends R> oVar = oVarApply;
            ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver2 = new ObservableSwitchMap$SwitchMapInnerObserver<>(this, j, this.bufferSize);
            while (true) {
                ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver3 = this.active.get();
                if (observableSwitchMap$SwitchMapInnerObserver3 == CANCELLED) {
                    return;
                }
                AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> atomicReference = this.active;
                do {
                    if (atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver3, observableSwitchMap$SwitchMapInnerObserver2)) {
                        oVar.subscribe(observableSwitchMap$SwitchMapInnerObserver2);
                        return;
                    }
                } while (atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver3);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            this.upstream.dispose();
            onError(th);
        }
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
