package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p<T> implements uu1.g<T> {
    public final oz1.c<? super T> a;
    public final SubscriptionArbiter b;

    public p(oz1.c<? super T> cVar, SubscriptionArbiter subscriptionArbiter) {
        this.a = cVar;
        this.b = subscriptionArbiter;
    }

    @Override // oz1.c
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // oz1.c
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // oz1.c
    public final void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // oz1.c
    public final void onSubscribe(oz1.d dVar) {
        this.b.setSubscription(dVar);
    }
}
