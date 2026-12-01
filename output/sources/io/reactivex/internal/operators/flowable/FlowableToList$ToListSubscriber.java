package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableToList$ToListSubscriber<T, U extends Collection<? super T>> extends DeferredScalarSubscription<U> implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -8134157938864266736L;
    oz1.d upstream;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowableToList$ToListSubscriber(oz1.c<? super U> cVar, U u12) {
        super(cVar);
        this.value = u12;
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override // oz1.c
    public void onComplete() {
        complete(this.value);
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.value = null;
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        Collection collection = (Collection) this.value;
        if (collection != null) {
            collection.add(t7);
        }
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
