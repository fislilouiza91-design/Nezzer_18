package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableConcatMap$ConcatMapInner<R> extends SubscriptionArbiter implements uu1.g<R> {
    private static final long serialVersionUID = 897683679971470653L;
    final c<R> parent;
    long produced;

    public FlowableConcatMap$ConcatMapInner(c<R> cVar) {
        super(false);
        this.parent = cVar;
    }

    @Override // oz1.c
    public void onComplete() {
        long j12 = this.produced;
        if (j12 != 0) {
            this.produced = 0L;
            produced(j12);
        }
        this.parent.innerComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        long j12 = this.produced;
        if (j12 != 0) {
            this.produced = 0L;
            produced(j12);
        }
        this.parent.innerError(th2);
    }

    @Override // oz1.c
    public void onNext(R r6) {
        this.produced++;
        this.parent.innerNext(r6);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        setSubscription(dVar);
    }
}
