package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements uu1.g<T>, oz1.d, io.reactivex.internal.subscribers.c<R> {
    private static final long serialVersionUID = -4255299542215038287L;
    volatile boolean cancelled;
    volatile InnerQueuedSubscriber<R> current;
    volatile boolean done;
    final oz1.c<? super R> downstream;
    final ErrorMode errorMode;
    final yu1.h<? super T, ? extends oz1.b<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    final io.reactivex.internal.queue.a<InnerQueuedSubscriber<R>> subscribers;
    oz1.d upstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();

    public FlowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber(oz1.c<? super R> cVar, yu1.h<? super T, ? extends oz1.b<? extends R>> hVar, int i, int i2, ErrorMode errorMode) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
        this.subscribers = new io.reactivex.internal.queue.a<>(Math.min(i2, i));
    }

    @Override // oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        drainAndCancel();
    }

    public void cancelAll() {
        InnerQueuedSubscriber<R> innerQueuedSubscriber = this.current;
        this.current = null;
        if (innerQueuedSubscriber != null) {
            innerQueuedSubscriber.cancel();
        }
        while (true) {
            InnerQueuedSubscriber<R> innerQueuedSubscriberPoll = this.subscribers.poll();
            if (innerQueuedSubscriberPoll == null) {
                return;
            } else {
                innerQueuedSubscriberPoll.cancel();
            }
        }
    }

    @Override // io.reactivex.internal.subscribers.c
    public void drain() {
        InnerQueuedSubscriber<R> innerQueuedSubscriberPoll;
        long j;
        long j2;
        boolean z;
        av1.g<R> gVarQueue;
        if (getAndIncrement() != 0) {
            return;
        }
        InnerQueuedSubscriber<R> innerQueuedSubscriber = this.current;
        oz1.c<? super R> cVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        int iAddAndGet = 1;
        while (true) {
            long j3 = this.requested.get();
            if (innerQueuedSubscriber != null) {
                innerQueuedSubscriberPoll = innerQueuedSubscriber;
            } else {
                if (errorMode != ErrorMode.END && this.errors.get() != null) {
                    cancelAll();
                    cVar.onError(this.errors.terminate());
                    return;
                }
                boolean z2 = this.done;
                innerQueuedSubscriberPoll = this.subscribers.poll();
                if (z2 && innerQueuedSubscriberPoll == null) {
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate != null) {
                        cVar.onError(thTerminate);
                        return;
                    } else {
                        cVar.onComplete();
                        return;
                    }
                }
                if (innerQueuedSubscriberPoll != null) {
                    this.current = innerQueuedSubscriberPoll;
                }
            }
            if (innerQueuedSubscriberPoll == null || (gVarQueue = innerQueuedSubscriberPoll.queue()) == null) {
                j = 0;
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                while (true) {
                    if (j2 == j3) {
                        j = 0;
                    } else {
                        if (this.cancelled) {
                            cancelAll();
                            return;
                        }
                        if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                            this.current = null;
                            innerQueuedSubscriberPoll.cancel();
                            cancelAll();
                            cVar.onError(this.errors.terminate());
                            return;
                        }
                        boolean zIsDone = innerQueuedSubscriberPoll.isDone();
                        j = 0;
                        try {
                            R rPoll = gVarQueue.poll();
                            boolean z3 = rPoll == null;
                            if (zIsDone && z3) {
                                this.current = null;
                                this.upstream.request(1L);
                                innerQueuedSubscriberPoll = null;
                                z = true;
                                break;
                            }
                            if (!z3) {
                                cVar.onNext(rPoll);
                                j2++;
                                innerQueuedSubscriberPoll.requestOne();
                            }
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            this.current = null;
                            innerQueuedSubscriberPoll.cancel();
                            cancelAll();
                            cVar.onError(th);
                            return;
                        }
                    }
                    z = false;
                    break;
                }
                if (j2 == j3) {
                    if (this.cancelled) {
                        cancelAll();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                        this.current = null;
                        innerQueuedSubscriberPoll.cancel();
                        cancelAll();
                        cVar.onError(this.errors.terminate());
                        return;
                    }
                    boolean zIsDone2 = innerQueuedSubscriberPoll.isDone();
                    boolean zIsEmpty = gVarQueue.isEmpty();
                    if (zIsDone2 && zIsEmpty) {
                        this.current = null;
                        this.upstream.request(1L);
                        innerQueuedSubscriberPoll = null;
                        z = true;
                    }
                }
            }
            if (j2 != j && j3 != Long.MAX_VALUE) {
                this.requested.addAndGet(-j2);
            }
            if (!z && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                return;
            } else {
                innerQueuedSubscriber = innerQueuedSubscriberPoll;
            }
        }
    }

    public void drainAndCancel() {
        if (getAndIncrement() == 0) {
            do {
                cancelAll();
            } while (decrementAndGet() != 0);
        }
    }

    @Override // io.reactivex.internal.subscribers.c
    public void innerComplete(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
        innerQueuedSubscriber.setDone();
        drain();
    }

    @Override // io.reactivex.internal.subscribers.c
    public void innerError(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) {
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        innerQueuedSubscriber.setDone();
        if (this.errorMode != ErrorMode.END) {
            this.upstream.cancel();
        }
        drain();
    }

    @Override // io.reactivex.internal.subscribers.c
    public void innerNext(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) {
        if (innerQueuedSubscriber.queue().offer(r)) {
            drain();
        } else {
            innerQueuedSubscriber.cancel();
            innerError(innerQueuedSubscriber, new MissingBackpressureException());
        }
    }

    @Override // oz1.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // oz1.c
    public void onNext(T t) {
        try {
            oz1.b<? extends R> bVarApply = this.mapper.apply(t);
            io.reactivex.internal.functions.a.b(bVarApply, "The mapper returned a null Publisher");
            oz1.b<? extends R> bVar = bVarApply;
            InnerQueuedSubscriber<R> innerQueuedSubscriber = new InnerQueuedSubscriber<>(this, this.prefetch);
            if (this.cancelled) {
                return;
            }
            this.subscribers.offer(innerQueuedSubscriber);
            bVar.subscribe(innerQueuedSubscriber);
            if (this.cancelled) {
                innerQueuedSubscriber.cancel();
                drainAndCancel();
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            int i = this.maxConcurrency;
            dVar.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            drain();
        }
    }
}
