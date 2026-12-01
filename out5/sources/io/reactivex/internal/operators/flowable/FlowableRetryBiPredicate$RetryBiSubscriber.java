package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableRetryBiPredicate$RetryBiSubscriber<T> extends AtomicInteger implements uu1.g<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final oz1.c<? super T> downstream;
    final yu1.d<? super Integer, ? super Throwable> predicate;
    long produced;
    int retries;
    final SubscriptionArbiter sa;
    final oz1.b<? extends T> source;

    public FlowableRetryBiPredicate$RetryBiSubscriber(oz1.c<? super T> cVar, yu1.d<? super Integer, ? super Throwable> dVar, SubscriptionArbiter subscriptionArbiter, oz1.b<? extends T> bVar) {
        this.downstream = cVar;
        this.sa = subscriptionArbiter;
        this.source = bVar;
        this.predicate = dVar;
    }

    @Override // oz1.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        try {
            yu1.d<? super Integer, ? super Throwable> dVar = this.predicate;
            int i = this.retries + 1;
            this.retries = i;
            Integer numValueOf = Integer.valueOf(i);
            ((io.reactivex.internal.functions.a.C0074a) dVar).getClass();
            if (io.reactivex.internal.functions.a.a(numValueOf, th)) {
                subscribeNext();
            } else {
                this.downstream.onError(th);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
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
