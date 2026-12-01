package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableGroupJoin$LeftRightEndSubscriber extends AtomicReference<oz1.d> implements uu1.g<Object>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 1883890389173668373L;
    final int index;
    final boolean isLeft;
    final h parent;

    public FlowableGroupJoin$LeftRightEndSubscriber(h hVar, boolean z12, int i12) {
        this.parent = hVar;
        this.isLeft = z12;
        this.index = i12;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // oz1.c
    public void onComplete() {
        this.parent.innerClose(this.isLeft, this);
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.parent.innerCloseError(th2);
    }

    @Override // oz1.c
    public void onNext(Object obj) {
        if (SubscriptionHelper.cancel(this)) {
            this.parent.innerClose(this.isLeft, this);
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
    }
}
