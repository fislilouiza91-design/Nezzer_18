package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableReplay$InnerSubscription<T> extends AtomicLong implements oz1.d, io.reactivex.disposables.b {
    static final long CANCELLED = Long.MIN_VALUE;
    private static final long serialVersionUID = -4453897557930727610L;
    final oz1.c<? super T> child;
    boolean emitting;
    Object index;
    boolean missed;
    final FlowableReplay$ReplaySubscriber<T> parent;
    final AtomicLong totalRequested = new AtomicLong();

    public FlowableReplay$InnerSubscription(FlowableReplay$ReplaySubscriber<T> flowableReplay$ReplaySubscriber, oz1.c<? super T> cVar) {
        this.parent = flowableReplay$ReplaySubscriber;
        this.child = cVar;
    }

    @Override // oz1.d
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (getAndSet(CANCELLED) != CANCELLED) {
            this.parent.remove(this);
            this.parent.manageRequests();
            this.index = null;
        }
    }

    public <U> U index() {
        return (U) this.index;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == CANCELLED;
    }

    public long produced(long j12) {
        return io.reactivex.internal.util.b.h(this, j12);
    }

    @Override // oz1.d
    public void request(long j12) {
        if (!SubscriptionHelper.validate(j12) || io.reactivex.internal.util.b.b(this, j12) == CANCELLED) {
            return;
        }
        io.reactivex.internal.util.b.a(this.totalRequested, j12);
        this.parent.manageRequests();
        this.parent.buffer.replay(this);
    }
}
