package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableRepeat$RepeatSubscriber<T> extends AtomicInteger implements uu1.g<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final oz1.c<? super T> downstream;
    long produced;
    long remaining;
    final SubscriptionArbiter sa;
    final oz1.b<? extends T> source;

    public FlowableRepeat$RepeatSubscriber(oz1.c<? super T> cVar, long j, SubscriptionArbiter subscriptionArbiter, oz1.b<? extends T> bVar) {
        this.downstream = cVar;
        this.sa = subscriptionArbiter;
        this.source = bVar;
        this.remaining = j;
    }

    @Override // oz1.c
    public void onComplete() {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j != 0) {
            subscribeNext();
        } else {
            this.downstream.onComplete();
        }
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // oz1.c
    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        this.sa.setSubscription(dVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.sa.isCancelled()) {
                long j = this.produced;
                if (j != 0) {
                    this.produced = 0L;
                    this.sa.produced(j);
                }
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
