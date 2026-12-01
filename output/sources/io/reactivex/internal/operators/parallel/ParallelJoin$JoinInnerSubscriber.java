package io.reactivex.internal.operators.parallel;

import av1.f;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ParallelJoin$JoinInnerSubscriber<T> extends AtomicReference<d> implements g<T> {
    private static final long serialVersionUID = 8410034718427740355L;
    final int limit;
    final ParallelJoin$JoinSubscriptionBase<T> parent;
    final int prefetch;
    long produced;
    volatile f<T> queue;

    public ParallelJoin$JoinInnerSubscriber(ParallelJoin$JoinSubscriptionBase<T> parallelJoin$JoinSubscriptionBase, int i12) {
        this.parent = parallelJoin$JoinSubscriptionBase;
        this.prefetch = i12;
        this.limit = i12 - (i12 >> 2);
    }

    public boolean cancel() {
        return SubscriptionHelper.cancel(this);
    }

    public f<T> getQueue() {
        f<T> fVar = this.queue;
        if (fVar != null) {
            return fVar;
        }
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.prefetch);
        this.queue = spscArrayQueue;
        return spscArrayQueue;
    }

    @Override // oz1.c
    public void onComplete() {
        this.parent.onComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.parent.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        this.parent.onNext(this, t7);
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.setOnce(this, dVar, this.prefetch);
    }

    public void request(long j12) {
        long j13 = this.produced + j12;
        if (j13 < this.limit) {
            this.produced = j13;
        } else {
            this.produced = 0L;
            get().request(j13);
        }
    }

    public void requestOne() {
        long j12 = this.produced + 1;
        if (j12 != this.limit) {
            this.produced = j12;
        } else {
            this.produced = 0L;
            get().request(j12);
        }
    }
}
