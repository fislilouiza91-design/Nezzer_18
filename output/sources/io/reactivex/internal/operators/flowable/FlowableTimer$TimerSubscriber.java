package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableTimer$TimerSubscriber extends AtomicReference<io.reactivex.disposables.b> implements oz1.d, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    final oz1.c<? super Long> downstream;
    volatile boolean requested;

    public FlowableTimer$TimerSubscriber(oz1.c<? super Long> cVar) {
        this.downstream = cVar;
    }

    @Override // oz1.d
    public void cancel() {
        DisposableHelper.dispose(this);
    }

    @Override // oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            this.requested = true;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (get() != DisposableHelper.DISPOSED) {
            if (!this.requested) {
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
            } else {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
        }
    }

    public void setResource(io.reactivex.disposables.b bVar) {
        DisposableHelper.trySet(this, bVar);
    }
}
