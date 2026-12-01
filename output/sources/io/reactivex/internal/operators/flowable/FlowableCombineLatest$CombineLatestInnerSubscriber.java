package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableCombineLatest$CombineLatestInnerSubscriber<T> extends AtomicReference<oz1.d> implements uu1.g<T> {
    private static final long serialVersionUID = -8730235182291002949L;
    final int index;
    final int limit;
    final FlowableCombineLatest$CombineLatestCoordinator<T, ?> parent;
    final int prefetch;
    int produced;

    public FlowableCombineLatest$CombineLatestInnerSubscriber(FlowableCombineLatest$CombineLatestCoordinator<T, ?> flowableCombineLatest$CombineLatestCoordinator, int i12, int i13) {
        this.parent = flowableCombineLatest$CombineLatestCoordinator;
        this.index = i12;
        this.prefetch = i13;
        this.limit = i13 - (i13 >> 2);
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // oz1.c
    public void onComplete() {
        this.parent.innerComplete(this.index);
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.parent.innerError(this.index, th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        this.parent.innerValue(this.index, t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        SubscriptionHelper.setOnce(this, dVar, this.prefetch);
    }

    public void requestOne() {
        int i12 = this.produced + 1;
        if (i12 != this.limit) {
            this.produced = i12;
        } else {
            this.produced = 0;
            get().request(i12);
        }
    }
}
