package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableTakeLastTimed$TakeLastTimedSubscriber<T> extends AtomicInteger implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    volatile boolean done;
    final oz1.c<? super T> downstream;
    Throwable error;
    final io.reactivex.internal.queue.a<Object> queue;
    final AtomicLong requested = new AtomicLong();
    final uu1.r scheduler;
    final long time;
    final TimeUnit unit;
    oz1.d upstream;

    public FlowableTakeLastTimed$TakeLastTimedSubscriber(oz1.c<? super T> cVar, long j, long j2, TimeUnit timeUnit, uu1.r rVar, int i, boolean z) {
        this.downstream = cVar;
        this.count = j;
        this.time = j2;
        this.unit = timeUnit;
        this.scheduler = rVar;
        this.queue = new io.reactivex.internal.queue.a<>(i);
        this.delayError = z;
    }

    @Override // oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean checkTerminated(boolean z, oz1.c<? super T> cVar, boolean z2) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        }
        if (z2) {
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                cVar.onError(th);
            } else {
                cVar.onComplete();
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.clear();
            cVar.onError(th2);
            return true;
        }
        if (!z) {
            return false;
        }
        cVar.onComplete();
        return true;
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        oz1.c<? super T> cVar = this.downstream;
        io.reactivex.internal.queue.a<Object> aVar = this.queue;
        boolean z = this.delayError;
        int iAddAndGet = 1;
        do {
            if (this.done) {
                if (checkTerminated(aVar.isEmpty(), cVar, z)) {
                    return;
                }
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (checkTerminated(aVar.peek() == null, cVar, z)) {
                        return;
                    }
                    if (j == j2) {
                        if (j2 == 0) {
                            break;
                        }
                        io.reactivex.internal.util.b.g(this.requested, j2);
                        break;
                    } else {
                        aVar.poll();
                        cVar.onNext(aVar.poll());
                        j2++;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // oz1.c
    public void onComplete() {
        trim(this.scheduler.b(this.unit), this.queue);
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (this.delayError) {
            trim(this.scheduler.b(this.unit), this.queue);
        }
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onNext(T t) {
        io.reactivex.internal.queue.a<Object> aVar = this.queue;
        long jB = this.scheduler.b(this.unit);
        aVar.a(Long.valueOf(jB), t);
        trim(jB, aVar);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            drain();
        }
    }

    public void trim(long j, io.reactivex.internal.queue.a<Object> aVar) {
        long j2;
        long j3;
        long j4 = this.time;
        long j5 = this.count;
        boolean z = j5 == Long.MAX_VALUE;
        while (!aVar.isEmpty()) {
            if (((Long) aVar.peek()).longValue() >= j - j4) {
                if (z) {
                    return;
                }
                AtomicLong atomicLong = aVar.h;
                long j6 = atomicLong.get();
                while (true) {
                    j2 = aVar.a.get();
                    j3 = atomicLong.get();
                    if (j6 == j3) {
                        break;
                    } else {
                        j6 = j3;
                    }
                }
                if ((((int) (j2 - j3)) >> 1) <= j5) {
                    return;
                }
            }
            aVar.poll();
            aVar.poll();
        }
    }
}
