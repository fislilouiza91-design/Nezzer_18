package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowablePublishMulticast$MulticastSubscription<T> extends AtomicLong implements oz1.d {
    private static final long serialVersionUID = 8664815189257569791L;
    final oz1.c<? super T> downstream;
    long emitted;
    final k<T> parent;

    public FlowablePublishMulticast$MulticastSubscription(oz1.c<? super T> cVar, k<T> kVar) {
        this.downstream = cVar;
    }

    @Override // oz1.d
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    @Override // oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            io.reactivex.internal.util.b.b(this, j12);
            throw null;
        }
    }
}
