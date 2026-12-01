package io.reactivex.internal.operators.parallel;

import av1.f;
import io.reactivex.exceptions.MissingBackpressureException;
import oz1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ParallelJoin$JoinSubscriptionDelayError<T> extends ParallelJoin$JoinSubscriptionBase<T> {
    private static final long serialVersionUID = -5737965195918321883L;

    public ParallelJoin$JoinSubscriptionDelayError(c<? super T> cVar, int i12, int i13) {
        super(cVar, i12, i13);
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    public void drainLoop() {
        boolean z12;
        long j12;
        boolean z13;
        T tPoll;
        ParallelJoin$JoinInnerSubscriber<T>[] parallelJoin$JoinInnerSubscriberArr = this.subscribers;
        int length = parallelJoin$JoinInnerSubscriberArr.length;
        c<? super T> cVar = this.downstream;
        int i12 = 1;
        while (true) {
            long j13 = this.requested.get();
            long j14 = 0;
            do {
                z12 = false;
                if (j14 == j13) {
                    j12 = 0;
                    break;
                }
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                boolean z14 = this.done.get() == 0;
                z13 = true;
                for (ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber : parallelJoin$JoinInnerSubscriberArr) {
                    j12 = 0;
                    f<T> fVar = parallelJoin$JoinInnerSubscriber.queue;
                    if (fVar != null && (tPoll = fVar.poll()) != null) {
                        cVar.onNext(tPoll);
                        parallelJoin$JoinInnerSubscriber.requestOne();
                        j14++;
                        if (j14 == j13) {
                            break;
                        } else {
                            z13 = false;
                        }
                    }
                }
                j12 = 0;
                if (z14 && z13) {
                    if (this.errors.get() != null) {
                        cVar.onError(this.errors.terminate());
                        return;
                    } else {
                        cVar.onComplete();
                        return;
                    }
                }
            } while (!z13);
            if (j14 == j13) {
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                boolean z15 = this.done.get() == 0;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        z12 = true;
                        break;
                    }
                    f<T> fVar2 = parallelJoin$JoinInnerSubscriberArr[i13].queue;
                    if (fVar2 != null && !fVar2.isEmpty()) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (z15 && z12) {
                    if (this.errors.get() != null) {
                        cVar.onError(this.errors.terminate());
                        return;
                    } else {
                        cVar.onComplete();
                        return;
                    }
                }
            }
            if (j14 != j12 && j13 != Long.MAX_VALUE) {
                this.requested.addAndGet(-j14);
            }
            int iAddAndGet = get();
            if (iAddAndGet == i12 && (iAddAndGet = addAndGet(-i12)) == 0) {
                return;
            } else {
                i12 = iAddAndGet;
            }
        }
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onComplete() {
        this.done.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onError(Throwable th2) {
        this.errors.addThrowable(th2);
        this.done.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onNext(ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber, T t7) {
        if (get() == 0 && compareAndSet(0, 1)) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(t7);
                if (this.requested.get() != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                parallelJoin$JoinInnerSubscriber.request(1L);
            } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t7)) {
                parallelJoin$JoinInnerSubscriber.cancel();
                this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
                this.done.decrementAndGet();
                drainLoop();
                return;
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t7) && parallelJoin$JoinInnerSubscriber.cancel()) {
                this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
                this.done.decrementAndGet();
            }
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }
}
