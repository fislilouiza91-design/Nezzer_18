package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableSkipLast$SkipLastSubscriber<T> extends ArrayDeque<T> implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -3807491841935125653L;
    final oz1.c<? super T> downstream;
    final int skip;
    oz1.d upstream;

    public FlowableSkipLast$SkipLastSubscriber(oz1.c<? super T> cVar, int i12) {
        super(i12);
        this.downstream = cVar;
        this.skip = i12;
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
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
        } else {
            this.upstream.request(1L);
        }
        offer(t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // oz1.d
    public void request(long j12) {
        this.upstream.request(j12);
    }
}
