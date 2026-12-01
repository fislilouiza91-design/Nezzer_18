package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class FlowableRangeLong$BaseRangeSubscription extends BasicQueueSubscription<Long> {
    private static final long serialVersionUID = -2252972430506210021L;
    volatile boolean cancelled;
    final long end;
    long index;

    public FlowableRangeLong$BaseRangeSubscription(long j12, long j13) {
        this.index = j12;
        this.end = j13;
    }

    @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, oz1.d
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, av1.g
    public final void clear() {
        this.index = this.end;
    }

    public abstract void fastPath();

    @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, av1.g
    public final boolean isEmpty() {
        return this.index == this.end;
    }

    @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, oz1.d
    public final void request(long j12) {
        if (SubscriptionHelper.validate(j12) && io.reactivex.internal.util.b.a(this, j12) == 0) {
            if (j12 == Long.MAX_VALUE) {
                fastPath();
            } else {
                slowPath(j12);
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, av1.c
    public final int requestFusion(int i12) {
        return i12 & 1;
    }

    public abstract void slowPath(long j12);

    @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, av1.g
    @Nullable
    public final Long poll() {
        long j12 = this.index;
        if (j12 == this.end) {
            return null;
        }
        this.index = 1 + j12;
        return Long.valueOf(j12);
    }
}
