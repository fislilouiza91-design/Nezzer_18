package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableTakeLast$TakeLastSubscriber<T> extends ArrayDeque<T> implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    volatile boolean done;
    final oz1.c<? super T> downstream;
    oz1.d upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger wip = new AtomicInteger();

    public FlowableTakeLast$TakeLastSubscriber(oz1.c<? super T> cVar, int i) {
        this.downstream = cVar;
        this.count = i;
    }

    @Override // oz1.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    public void drain() {
        if (this.wip.getAndIncrement() == 0) {
            oz1.c<? super T> cVar = this.downstream;
            long jAddAndGet = this.requested.get();
            while (!this.cancelled) {
                if (this.done) {
                    long j = 0;
                    while (j != jAddAndGet) {
                        if (this.cancelled) {
                            return;
                        }
                        T tPoll = poll();
                        if (tPoll == null) {
                            cVar.onComplete();
                            return;
                        } else {
                            cVar.onNext(tPoll);
                            j++;
                        }
                    }
                    if (j != 0 && jAddAndGet != Long.MAX_VALUE) {
                        jAddAndGet = this.requested.addAndGet(-j);
                    }
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // oz1.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.count == size()) {
            poll();
        }
        offer(t);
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
}
