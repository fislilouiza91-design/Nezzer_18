package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class FlowableRange$BaseRangeSubscription extends BasicQueueSubscription<Integer> {
    private static final long serialVersionUID = -2252972430506210021L;
    volatile boolean cancelled;
    final int end;
    int index;

    public FlowableRange$BaseRangeSubscription(int i12, int i13) {
        this.index = i12;
        this.end = i13;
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
    public final Integer poll() {
        int i12 = this.index;
        if (i12 == this.end) {
            return null;
        }
        this.index = i12 + 1;
        return Integer.valueOf(i12);
    }
}
