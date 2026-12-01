package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FlowableCache<T> extends io.reactivex.internal.operators.flowable.a<T, T> implements uu1.g<T> {

    public static final class CacheSubscription<T> extends AtomicInteger implements oz1.d {
        private static final long serialVersionUID = 6770240836423125754L;
        final oz1.c<? super T> downstream;
        long index;
        a<T> node;
        int offset;
        final FlowableCache<T> parent;
        final AtomicLong requested;

        public CacheSubscription(oz1.c<? super T> cVar, FlowableCache<T> flowableCache) {
            this.downstream = cVar;
            throw null;
        }

        @Override // oz1.d
        public void cancel() {
            if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                throw null;
            }
        }

        @Override // oz1.d
        public void request(long j12) {
            if (SubscriptionHelper.validate(j12)) {
                io.reactivex.internal.util.b.b(this.requested, j12);
                throw null;
            }
        }
    }

    public static final class a<T> {
    }
}
