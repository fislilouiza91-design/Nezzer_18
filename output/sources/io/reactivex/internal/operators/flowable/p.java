package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p<T> implements uu1.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oz1.c<? super T> f56140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SubscriptionArbiter f56141b;

    public p(oz1.c<? super T> cVar, SubscriptionArbiter subscriptionArbiter) {
        this.f56140a = cVar;
        this.f56141b = subscriptionArbiter;
    }

    @Override // oz1.c
    public final void onComplete() {
        this.f56140a.onComplete();
    }

    @Override // oz1.c
    public final void onError(Throwable th2) {
        this.f56140a.onError(th2);
    }

    @Override // oz1.c
    public final void onNext(T t7) {
        this.f56140a.onNext(t7);
    }

    @Override // oz1.c
    public final void onSubscribe(oz1.d dVar) {
        this.f56141b.setSubscription(dVar);
    }
}
