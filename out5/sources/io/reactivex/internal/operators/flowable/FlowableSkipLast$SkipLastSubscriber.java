package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableSkipLast$SkipLastSubscriber<T> extends ArrayDeque<T> implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -3807491841935125653L;
    final oz1.c<? super T> downstream;
    final int skip;
    oz1.d upstream;

    public FlowableSkipLast$SkipLastSubscriber(oz1.c<? super T> cVar, int i) {
        super(i);
        this.downstream = cVar;
        this.skip = i;
    }

    @Override // oz1.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // oz1.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
        } else {
            this.upstream.request(1L);
        }
        offer(t);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        this.upstream.request(j);
    }
}
