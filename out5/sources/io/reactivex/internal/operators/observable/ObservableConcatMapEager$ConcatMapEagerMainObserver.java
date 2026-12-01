package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableConcatMapEager$ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b, io.reactivex.internal.observers.d<R> {
    private static final long serialVersionUID = 8080567949447303262L;
    int activeCount;
    volatile boolean cancelled;
    InnerQueuedObserver<R> current;
    volatile boolean done;
    final uu1.q<? super R> downstream;
    final ErrorMode errorMode;
    final yu1.h<? super T, ? extends uu1.o<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    av1.g<T> queue;
    int sourceMode;
    io.reactivex.disposables.b upstream;
    final AtomicThrowable error = new AtomicThrowable();
    final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();

    public ObservableConcatMapEager$ConcatMapEagerMainObserver(uu1.q<? super R> qVar, yu1.h<? super T, ? extends uu1.o<? extends R>> hVar, int i, int i2, ErrorMode errorMode) {
        this.downstream = qVar;
        this.mapper = hVar;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        drainAndDispose();
    }

    public void disposeAll() {
        InnerQueuedObserver<R> innerQueuedObserver = this.current;
        if (innerQueuedObserver != null) {
            innerQueuedObserver.dispose();
        }
        while (true) {
            InnerQueuedObserver<R> innerQueuedObserverPoll = this.observers.poll();
            if (innerQueuedObserverPoll == null) {
                return;
            } else {
                innerQueuedObserverPoll.dispose();
            }
        }
    }

    @Override // io.reactivex.internal.observers.d
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        av1.g<T> gVar = this.queue;
        ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
        uu1.q<? super R> qVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        int iAddAndGet = 1;
        while (true) {
            int i = this.activeCount;
            while (i != this.maxConcurrency) {
                if (this.cancelled) {
                    gVar.clear();
                    disposeAll();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE && this.error.get() != null) {
                    gVar.clear();
                    disposeAll();
                    qVar.onError(this.error.terminate());
                    return;
                }
                try {
                    T tPoll = gVar.poll();
                    if (tPoll == null) {
                        break;
                    }
                    uu1.o<? extends R> oVarApply = this.mapper.apply(tPoll);
                    io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                    uu1.o<? extends R> oVar = oVarApply;
                    InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.prefetch);
                    arrayDeque.offer(innerQueuedObserver);
                    oVar.subscribe(innerQueuedObserver);
                    i++;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    this.upstream.dispose();
                    gVar.clear();
                    disposeAll();
                    this.error.addThrowable(th);
                    qVar.onError(this.error.terminate());
                    return;
                }
            }
            this.activeCount = i;
            if (this.cancelled) {
                gVar.clear();
                disposeAll();
                return;
            }
            if (errorMode == ErrorMode.IMMEDIATE && this.error.get() != null) {
                gVar.clear();
                disposeAll();
                qVar.onError(this.error.terminate());
                return;
            }
            InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
            if (innerQueuedObserver2 == null) {
                if (errorMode == ErrorMode.BOUNDARY && this.error.get() != null) {
                    gVar.clear();
                    disposeAll();
                    qVar.onError(this.error.terminate());
                    return;
                }
                boolean z = this.done;
                InnerQueuedObserver<R> innerQueuedObserverPoll = arrayDeque.poll();
                boolean z2 = innerQueuedObserverPoll == null;
                if (z && z2) {
                    if (this.error.get() == null) {
                        qVar.onComplete();
                        return;
                    }
                    gVar.clear();
                    disposeAll();
                    qVar.onError(this.error.terminate());
                    return;
                }
                if (!z2) {
                    this.current = innerQueuedObserverPoll;
                }
                innerQueuedObserver2 = innerQueuedObserverPoll;
            }
            if (innerQueuedObserver2 != null) {
                av1.g<R> gVarQueue = innerQueuedObserver2.queue();
                while (true) {
                    if (this.cancelled) {
                        gVar.clear();
                        disposeAll();
                        return;
                    }
                    boolean zIsDone = innerQueuedObserver2.isDone();
                    if (errorMode == ErrorMode.IMMEDIATE && this.error.get() != null) {
                        gVar.clear();
                        disposeAll();
                        qVar.onError(this.error.terminate());
                        return;
                    }
                    try {
                        R rPoll = gVarQueue.poll();
                        boolean z3 = rPoll == null;
                        if (zIsDone && z3) {
                            this.current = null;
                            this.activeCount--;
                        } else if (!z3) {
                            qVar.onNext(rPoll);
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        this.error.addThrowable(th2);
                        this.current = null;
                        this.activeCount--;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void drainAndDispose() {
        if (getAndIncrement() == 0) {
            do {
                this.queue.clear();
                disposeAll();
            } while (decrementAndGet() != 0);
        }
    }

    @Override // io.reactivex.internal.observers.d
    public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) {
        innerQueuedObserver.setDone();
        drain();
    }

    @Override // io.reactivex.internal.observers.d
    public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
        if (!this.error.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (this.errorMode == ErrorMode.IMMEDIATE) {
            this.upstream.dispose();
        }
        innerQueuedObserver.setDone();
        drain();
    }

    @Override // io.reactivex.internal.observers.d
    public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r) {
        innerQueuedObserver.queue().offer(r);
        drain();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // uu1.q
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        if (!this.error.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // uu1.q
    public void onNext(T t) {
        if (this.sourceMode == 0) {
            this.queue.offer(t);
        }
        drain();
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            if (bVar instanceof av1.b) {
                av1.b bVar2 = (av1.b) bVar;
                int iRequestFusion = bVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = bVar2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = bVar2;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.internal.queue.a(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}
