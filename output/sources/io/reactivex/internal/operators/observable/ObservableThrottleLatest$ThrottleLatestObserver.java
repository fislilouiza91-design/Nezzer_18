package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableThrottleLatest$ThrottleLatestObserver<T> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = -8296689127439125014L;
    volatile boolean cancelled;
    volatile boolean done;
    final uu1.q<? super T> downstream;
    final boolean emitLast;
    Throwable error;
    final AtomicReference<T> latest = new AtomicReference<>();
    final long timeout;
    volatile boolean timerFired;
    boolean timerRunning;
    final TimeUnit unit;
    io.reactivex.disposables.b upstream;
    final uu1.r.c worker;

    public ObservableThrottleLatest$ThrottleLatestObserver(uu1.q<? super T> qVar, long j12, TimeUnit timeUnit, uu1.r.c cVar, boolean z12) {
        this.downstream = qVar;
        this.timeout = j12;
        this.unit = timeUnit;
        this.worker = cVar;
        this.emitLast = z12;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.worker.dispose();
        if (getAndIncrement() == 0) {
            this.latest.lazySet(null);
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference<T> atomicReference = this.latest;
        uu1.q<? super T> qVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z12 = this.done;
            if (z12 && this.error != null) {
                atomicReference.lazySet(null);
                qVar.onError(this.error);
                this.worker.dispose();
                return;
            }
            boolean z13 = atomicReference.get() == null;
            if (z12) {
                T andSet = atomicReference.getAndSet(null);
                if (!z13 && this.emitLast) {
                    qVar.onNext(andSet);
                }
                qVar.onComplete();
                this.worker.dispose();
                return;
            }
            if (z13) {
                if (this.timerFired) {
                    this.timerRunning = false;
                    this.timerFired = false;
                }
            } else if (!this.timerRunning || this.timerFired) {
                qVar.onNext(atomicReference.getAndSet(null));
                this.timerFired = false;
                this.timerRunning = true;
                this.worker.b(this, this.timeout, this.unit);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        atomicReference.lazySet(null);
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
    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onNext(T t7) {
        this.latest.set(t7);
        drain();
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.timerFired = true;
        drain();
    }
}
