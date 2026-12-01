package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableCount$CountSubscriber extends DeferredScalarSubscription<Long> implements uu1.g<Object> {
    private static final long serialVersionUID = 4973004223787171406L;
    long count;
    oz1.d upstream;

    public FlowableCount$CountSubscriber(oz1.c<? super Long> cVar) {
        super(cVar);
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override // oz1.c
    public void onComplete() {
        complete(Long.valueOf(this.count));
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(Object obj) {
        this.count++;
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }
}
