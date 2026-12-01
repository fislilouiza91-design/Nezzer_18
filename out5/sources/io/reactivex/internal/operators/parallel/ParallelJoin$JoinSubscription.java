package io.reactivex.internal.operators.parallel;

import av1.f;
import bv1.a;
import io.reactivex.exceptions.MissingBackpressureException;
import oz1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ParallelJoin$JoinSubscription<T> extends ParallelJoin$JoinSubscriptionBase<T> {
    private static final long serialVersionUID = 6312374661811000451L;

    public ParallelJoin$JoinSubscription(c<? super T> cVar, int i, int i2) {
        super(cVar, i, i2);
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    public void drainLoop() {
        boolean z;
        long j;
        boolean z2;
        T tPoll;
        ParallelJoin$JoinInnerSubscriber<T>[] parallelJoin$JoinInnerSubscriberArr = this.subscribers;
        int length = parallelJoin$JoinInnerSubscriberArr.length;
        c<? super T> cVar = this.downstream;
        int i = 1;
        while (true) {
            long j2 = this.requested.get();
            long j3 = 0;
            do {
                z = false;
                if (j3 == j2) {
                    j = 0;
                    break;
                }
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                Throwable th = this.errors.get();
                if (th != null) {
                    cleanup();
                    cVar.onError(th);
                    return;
                }
                boolean z3 = this.done.get() == 0;
                z2 = true;
                for (ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber : parallelJoin$JoinInnerSubscriberArr) {
                    j = 0;
                    f<T> fVar = parallelJoin$JoinInnerSubscriber.queue;
                    if (fVar != null && (tPoll = fVar.poll()) != null) {
                        cVar.onNext(tPoll);
                        parallelJoin$JoinInnerSubscriber.requestOne();
                        j3++;
                        if (j3 == j2) {
                            break;
                        } else {
                            z2 = false;
                        }
                    }
                }
                j = 0;
                if (z3 && z2) {
                    cVar.onComplete();
                    return;
                }
            } while (!z2);
            if (j3 == j2) {
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                Throwable th2 = this.errors.get();
                if (th2 != null) {
                    cleanup();
                    cVar.onError(th2);
                    return;
                }
                boolean z4 = this.done.get() == 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = true;
                        break;
                    }
                    f<T> fVar2 = parallelJoin$JoinInnerSubscriberArr[i2].queue;
                    if (fVar2 != null && !fVar2.isEmpty()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z4 && z) {
                    cVar.onComplete();
                    return;
                }
            }
            if (j3 != j && j2 != Long.MAX_VALUE) {
                this.requested.addAndGet(-j3);
            }
            int iAddAndGet = get();
            if (iAddAndGet == i && (iAddAndGet = addAndGet(-i)) == 0) {
                return;
            } else {
                i = iAddAndGet;
            }
        }
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onComplete() {
        this.done.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onError(Throwable th) {
        if (this.errors.compareAndSet(null, th)) {
            cancelAll();
            drain();
        } else if (th != this.errors.get()) {
            a.b(th);
        }
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onNext(ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber, T t) {
        if (get() == 0 && compareAndSet(0, 1)) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(t);
                if (this.requested.get() != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                parallelJoin$JoinInnerSubscriber.request(1L);
            } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t)) {
                cancelAll();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                if (this.errors.compareAndSet(null, missingBackpressureException)) {
                    this.downstream.onError(missingBackpressureException);
                    return;
                } else {
                    a.b(missingBackpressureException);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t)) {
            cancelAll();
            onError(new MissingBackpressureException("Queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
