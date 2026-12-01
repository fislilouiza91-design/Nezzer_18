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

    /* JADX INFO: renamed from: sa, reason: collision with root package name */
    final SubscriptionArbiter f56112sa;
    final oz1.b<? extends T> source;

    public FlowableRetryBiPredicate$RetryBiSubscriber(oz1.c<? super T> cVar, yu1.d<? super Integer, ? super Throwable> dVar, SubscriptionArbiter subscriptionArbiter, oz1.b<? extends T> bVar) {
        this.downstream = cVar;
        this.f56112sa = subscriptionArbiter;
        this.source = bVar;
        this.predicate = dVar;
    }

    @Override // oz1.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        try {
            yu1.d<? super Integer, ? super Throwable> dVar = this.predicate;
            int i12 = this.retries + 1;
            this.retries = i12;
            Integer numValueOf = Integer.valueOf(i12);
            ((io.reactivex.internal.functions.a.C0638a) dVar).getClass();
            if (io.reactivex.internal.functions.a.a(numValueOf, th2)) {
                subscribeNext();
            } else {
                this.downstream.onError(th2);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.a(th3);
            this.downstream.onError(new CompositeException(th2, th3));
        }
    }

    @Override // oz1.c
    public void onNext(T t7) {
        this.produced++;
        this.downstream.onNext(t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        this.f56112sa.setSubscription(dVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f56112sa.isCancelled()) {
                long j12 = this.produced;
                if (j12 != 0) {
                    this.produced = 0L;
                    this.f56112sa.produced(j12);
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
