package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableWindowBoundarySupplier$WindowBoundaryMainObserver<T, B> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b, Runnable {
    static final f0<Object, Object> BOUNDARY_DISPOSED = new f0<>(null);
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 2233020065421370272L;
    final int capacityHint;
    volatile boolean done;
    final uu1.q<? super uu1.l<T>> downstream;
    final Callable<? extends uu1.o<B>> other;
    io.reactivex.disposables.b upstream;
    UnicastSubject<T> window;
    final AtomicReference<f0<T, B>> boundaryObserver = new AtomicReference<>();
    final AtomicInteger windows = new AtomicInteger(1);
    final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicBoolean stopWindows = new AtomicBoolean();

    public ObservableWindowBoundarySupplier$WindowBoundaryMainObserver(uu1.q<? super uu1.l<T>> qVar, int i, Callable<? extends uu1.o<B>> callable) {
        this.downstream = qVar;
        this.capacityHint = i;
        this.other = callable;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.stopWindows.compareAndSet(false, true)) {
            disposeBoundary();
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
    }

    public void disposeBoundary() {
        AtomicReference<f0<T, B>> atomicReference = this.boundaryObserver;
        f0<Object, Object> f0Var = BOUNDARY_DISPOSED;
        f0<T, B> andSet = atomicReference.getAndSet((f0<T, B>) f0Var);
        if (andSet == null || andSet == f0Var) {
            return;
        }
        andSet.dispose();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        uu1.q<? super uu1.l<T>> qVar = this.downstream;
        MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int iAddAndGet = 1;
        while (this.windows.get() != 0) {
            UnicastSubject<T> unicastSubject = this.window;
            boolean z = this.done;
            if (z && atomicThrowable.get() != null) {
                mpscLinkedQueue.clear();
                Throwable thTerminate = atomicThrowable.terminate();
                if (unicastSubject != null) {
                    this.window = null;
                    unicastSubject.onError(thTerminate);
                }
                qVar.onError(thTerminate);
                return;
            }
            Object objPoll = mpscLinkedQueue.poll();
            boolean z2 = objPoll == null;
            if (z && z2) {
                Throwable thTerminate2 = atomicThrowable.terminate();
                if (thTerminate2 == null) {
                    if (unicastSubject != null) {
                        this.window = null;
                        unicastSubject.onComplete();
                    }
                    qVar.onComplete();
                    return;
                }
                if (unicastSubject != null) {
                    this.window = null;
                    unicastSubject.onError(thTerminate2);
                }
                qVar.onError(thTerminate2);
                return;
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (objPoll != NEXT_WINDOW) {
                unicastSubject.onNext((T) objPoll);
            } else {
                if (unicastSubject != null) {
                    this.window = null;
                    unicastSubject.onComplete();
                }
                if (!this.stopWindows.get()) {
                    UnicastSubject<T> unicastSubject2 = new UnicastSubject<>(this.capacityHint, this);
                    this.window = unicastSubject2;
                    this.windows.getAndIncrement();
                    try {
                        uu1.o<B> oVarCall = this.other.call();
                        io.reactivex.internal.functions.a.b(oVarCall, "The other Callable returned a null ObservableSource");
                        uu1.o<B> oVar = oVarCall;
                        f0<T, B> f0Var = new f0<>(this);
                        AtomicReference<f0<T, B>> atomicReference = this.boundaryObserver;
                        do {
                            if (atomicReference.compareAndSet(null, f0Var)) {
                                oVar.subscribe(f0Var);
                                qVar.onNext(unicastSubject2);
                                break;
                            }
                        } while (atomicReference.get() == null);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.a(th);
                        atomicThrowable.addThrowable(th);
                        this.done = true;
                    }
                }
            }
        }
        mpscLinkedQueue.clear();
        this.window = null;
    }

    public void innerComplete() {
        this.upstream.dispose();
        this.done = true;
        drain();
    }

    public void innerError(Throwable th) {
        this.upstream.dispose();
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    public void innerNext(f0<T, B> f0Var) {
        AtomicReference<f0<T, B>> atomicReference = this.boundaryObserver;
        while (!atomicReference.compareAndSet(f0Var, null) && atomicReference.get() == f0Var) {
        }
        this.queue.offer(NEXT_WINDOW);
        drain();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.stopWindows.get();
    }

    @Override // uu1.q
    public void onComplete() {
        disposeBoundary();
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        disposeBoundary();
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // uu1.q
    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
            this.queue.offer(NEXT_WINDOW);
            drain();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.windows.decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }
}
