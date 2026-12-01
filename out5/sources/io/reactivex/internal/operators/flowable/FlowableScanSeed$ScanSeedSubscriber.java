package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableScanSeed$ScanSeedSubscriber<T, R> extends AtomicInteger implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -1776795561228106469L;
    final yu1.c<R, ? super T, R> accumulator;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final oz1.c<? super R> downstream;
    Throwable error;
    final int limit;
    final int prefetch;
    final av1.f<R> queue;
    final AtomicLong requested;
    oz1.d upstream;
    R value;

    public FlowableScanSeed$ScanSeedSubscriber(oz1.c<? super R> cVar, yu1.c<R, ? super T, R> cVar2, R r, int i) {
        this.downstream = cVar;
        this.accumulator = cVar2;
        this.value = r;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i);
        this.queue = spscArrayQueue;
        spscArrayQueue.offer(r);
        this.requested = new AtomicLong();
    }

    @Override // oz1.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() throws Exception {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        oz1.c<? super R> cVar = this.downstream;
        av1.f<R> fVar = this.queue;
        int i = this.limit;
        int i2 = this.consumed;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (j2 != j) {
                if (this.cancelled) {
                    fVar.clear();
                    return;
                }
                boolean z = this.done;
                if (z && (th = this.error) != null) {
                    fVar.clear();
                    cVar.onError(th);
                    return;
                }
                R rPoll = fVar.poll();
                boolean z2 = rPoll == null;
                if (z && z2) {
                    cVar.onComplete();
                    return;
                }
                if (z2) {
                    break;
                }
                cVar.onNext(rPoll);
                j2++;
                i2++;
                if (i2 == i) {
                    this.upstream.request(i);
                    i2 = 0;
                }
            }
            if (j2 == j && this.done) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    fVar.clear();
                    cVar.onError(th2);
                    return;
                } else if (fVar.isEmpty()) {
                    cVar.onComplete();
                    return;
                }
            }
            if (j2 != 0) {
                io.reactivex.internal.util.b.g(this.requested, j2);
            }
            this.consumed = i2;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // oz1.c
    public void onComplete() throws Exception {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) throws Exception {
        if (this.done) {
            bv1.a.b(th);
            return;
        }
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onNext(T t) throws Exception {
        if (this.done) {
            return;
        }
        try {
            R rApply = this.accumulator.apply(this.value, t);
            io.reactivex.internal.functions.a.b(rApply, "The accumulator returned a null value");
            this.value = rApply;
            this.queue.offer(rApply);
            drain();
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
            dVar.request(this.prefetch - 1);
        }
    }

    @Override // oz1.d
    public void request(long j) throws Exception {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            drain();
        }
    }
}
