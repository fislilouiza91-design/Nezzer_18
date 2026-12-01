package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowablePublishAlt$InnerSubscription<T> extends AtomicLong implements oz1.d {
    private static final long serialVersionUID = 2845000326761540265L;
    final oz1.c<? super T> downstream;
    long emitted;
    final FlowablePublishAlt$PublishConnection<T> parent;

    public FlowablePublishAlt$InnerSubscription(oz1.c<? super T> cVar, FlowablePublishAlt$PublishConnection<T> flowablePublishAlt$PublishConnection) {
        this.downstream = cVar;
        this.parent = flowablePublishAlt$PublishConnection;
    }

    @Override // oz1.d
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.drain();
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    @Override // oz1.d
    public void request(long j12) {
        io.reactivex.internal.util.b.b(this, j12);
        this.parent.drain();
    }
}
