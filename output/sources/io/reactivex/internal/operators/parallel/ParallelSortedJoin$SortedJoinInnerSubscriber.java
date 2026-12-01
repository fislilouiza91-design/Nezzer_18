package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ParallelSortedJoin$SortedJoinInnerSubscriber<T> extends AtomicReference<d> implements g<List<T>> {
    private static final long serialVersionUID = 6751017204873808094L;
    final int index;
    final ParallelSortedJoin$SortedJoinSubscription<T> parent;

    public ParallelSortedJoin$SortedJoinInnerSubscriber(ParallelSortedJoin$SortedJoinSubscription<T> parallelSortedJoin$SortedJoinSubscription, int i12) {
        this.parent = parallelSortedJoin$SortedJoinSubscription;
        this.index = i12;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // oz1.c
    public void onComplete() {
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.parent.innerError(th2);
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
    }

    @Override // oz1.c
    public void onNext(List<T> list) {
        this.parent.innerNext(list, this.index);
    }
}
