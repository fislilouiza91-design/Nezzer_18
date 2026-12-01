package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableWindowBoundarySupplier$WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements uu1.g<T>, oz1.d, Runnable {
    static final t<Object, Object> BOUNDARY_DISPOSED = new t<>(null);
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 2233020065421370272L;
    final int capacityHint;
    volatile boolean done;
    final oz1.c<? super uu1.e<T>> downstream;
    long emitted;
    final Callable<? extends oz1.b<B>> other;
    oz1.d upstream;
    UnicastProcessor<T> window;
    final AtomicReference<t<T, B>> boundarySubscriber = new AtomicReference<>();
    final AtomicInteger windows = new AtomicInteger(1);
    final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicBoolean stopWindows = new AtomicBoolean();
    final AtomicLong requested = new AtomicLong();

    public FlowableWindowBoundarySupplier$WindowBoundaryMainSubscriber(oz1.c<? super uu1.e<T>> cVar, int i, Callable<? extends oz1.b<B>> callable) {
        this.downstream = cVar;
        this.capacityHint = i;
        this.other = callable;
    }

    @Override // oz1.d
    public void cancel() {
        if (this.stopWindows.compareAndSet(false, true)) {
            disposeBoundary();
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    public void disposeBoundary() {
        AtomicReference<t<T, B>> atomicReference = this.boundarySubscriber;
        t<Object, Object> tVar = BOUNDARY_DISPOSED;
        t<T, B> andSet = atomicReference.getAndSet((t<T, B>) tVar);
        if (andSet == null || andSet == tVar) {
            return;
        }
        andSet.dispose();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        oz1.c<? super uu1.e<T>> cVar = this.downstream;
        MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        long j = this.emitted;
        int iAddAndGet = 1;
        while (this.windows.get() != 0) {
            UnicastProcessor<T> unicastProcessor = this.window;
            boolean z = this.done;
            if (z && atomicThrowable.get() != null) {
                mpscLinkedQueue.clear();
                Throwable thTerminate = atomicThrowable.terminate();
                if (unicastProcessor != null) {
                    this.window = null;
                    unicastProcessor.onError(thTerminate);
                }
                cVar.onError(thTerminate);
                return;
            }
            Object objPoll = mpscLinkedQueue.poll();
            boolean z2 = objPoll == null;
            if (z && z2) {
                Throwable thTerminate2 = atomicThrowable.terminate();
                if (thTerminate2 == null) {
                    if (unicastProcessor != null) {
                        this.window = null;
                        unicastProcessor.onComplete();
                    }
                    cVar.onComplete();
                    return;
                }
                if (unicastProcessor != null) {
                    this.window = null;
                    unicastProcessor.onError(thTerminate2);
                }
                cVar.onError(thTerminate2);
                return;
            }
            if (z2) {
                this.emitted = j;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (objPoll != NEXT_WINDOW) {
                unicastProcessor.onNext((T) objPoll);
            } else {
                if (unicastProcessor != null) {
                    this.window = null;
                    unicastProcessor.onComplete();
                }
                if (!this.stopWindows.get()) {
                    if (j != this.requested.get()) {
                        UnicastProcessor<T> unicastProcessor2 = new UnicastProcessor<>(this.capacityHint, this);
                        this.window = unicastProcessor2;
                        this.windows.getAndIncrement();
                        try {
                            oz1.b<B> bVarCall = this.other.call();
                            io.reactivex.internal.functions.a.b(bVarCall, "The other Callable returned a null Publisher");
                            oz1.b<B> bVar = bVarCall;
                            t<T, B> tVar = new t<>(this);
                            AtomicReference<t<T, B>> atomicReference = this.boundarySubscriber;
                            do {
                                if (atomicReference.compareAndSet(null, tVar)) {
                                    bVar.subscribe(tVar);
                                    j++;
                                    cVar.onNext(unicastProcessor2);
                                    break;
                                }
                            } while (atomicReference.get() == null);
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            atomicThrowable.addThrowable(th);
                            this.done = true;
                        }
                    } else {
                        this.upstream.cancel();
                        disposeBoundary();
                        atomicThrowable.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                        this.done = true;
                    }
                }
            }
        }
        mpscLinkedQueue.clear();
        this.window = null;
    }

    public void innerComplete() {
        this.upstream.cancel();
        this.done = true;
        drain();
    }

    public void innerError(Throwable th) {
        this.upstream.cancel();
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    public void innerNext(t<T, B> tVar) {
        AtomicReference<t<T, B>> atomicReference = this.boundarySubscriber;
        while (!atomicReference.compareAndSet(tVar, null) && atomicReference.get() == tVar) {
        }
        this.queue.offer(NEXT_WINDOW);
        drain();
    }

    @Override // oz1.c
    public void onComplete() {
        disposeBoundary();
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        disposeBoundary();
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // oz1.c
    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            this.queue.offer(NEXT_WINDOW);
            drain();
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        io.reactivex.internal.util.b.a(this.requested, j);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.windows.decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
