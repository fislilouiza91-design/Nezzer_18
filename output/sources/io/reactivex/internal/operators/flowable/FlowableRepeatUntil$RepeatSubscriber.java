package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableRepeatUntil$RepeatSubscriber<T> extends AtomicInteger implements uu1.g<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final oz1.c<? super T> downstream;
    long produced;

    /* JADX INFO: renamed from: sa, reason: collision with root package name */
    final SubscriptionArbiter f56111sa;
    final oz1.b<? extends T> source;
    final yu1.e stop;

    public FlowableRepeatUntil$RepeatSubscriber(oz1.c<? super T> cVar, yu1.e eVar, SubscriptionArbiter subscriptionArbiter, oz1.b<? extends T> bVar) {
        this.downstream = cVar;
        this.f56111sa = subscriptionArbiter;
        this.source = bVar;
        this.stop = eVar;
    }

    @Override // oz1.c
    public void onComplete() {
        try {
            if (this.stop.getAsBoolean()) {
                this.downstream.onComplete();
            } else {
                subscribeNext();
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(th2);
        }
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        this.produced++;
        this.downstream.onNext(t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        this.f56111sa.setSubscription(dVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f56111sa.isCancelled()) {
                long j12 = this.produced;
                if (j12 != 0) {
                    this.produced = 0L;
                    this.f56111sa.produced(j12);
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
