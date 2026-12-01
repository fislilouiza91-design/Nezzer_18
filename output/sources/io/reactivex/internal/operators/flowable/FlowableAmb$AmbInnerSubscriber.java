package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableAmb$AmbInnerSubscriber<T> extends AtomicReference<oz1.d> implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -1185974347409665484L;
    final oz1.c<? super T> downstream;
    final int index;
    final AtomicLong missedRequested = new AtomicLong();
    final b<T> parent;
    boolean won;

    public FlowableAmb$AmbInnerSubscriber(b<T> bVar, int i12, oz1.c<? super T> cVar) {
        this.index = i12;
        this.downstream = cVar;
    }

    @Override // oz1.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // oz1.c
    public void onComplete() {
        if (!this.won) {
            throw null;
        }
        this.downstream.onComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        if (!this.won) {
            throw null;
        }
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        if (!this.won) {
            throw null;
        }
        this.downstream.onNext(t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        SubscriptionHelper.deferredSetOnce(this, this.missedRequested, dVar);
    }

    @Override // oz1.d
    public void request(long j12) {
        SubscriptionHelper.deferredRequest(this, this.missedRequested, j12);
    }
}
