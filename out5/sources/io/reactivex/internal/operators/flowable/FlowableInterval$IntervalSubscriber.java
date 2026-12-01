package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableInterval$IntervalSubscriber extends AtomicLong implements oz1.d, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final oz1.c<? super Long> downstream;
    final AtomicReference<io.reactivex.disposables.b> resource = new AtomicReference<>();

    public FlowableInterval$IntervalSubscriber(oz1.c<? super Long> cVar) {
        this.downstream = cVar;
    }

    @Override // oz1.d
    public void cancel() {
        DisposableHelper.dispose(this.resource);
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this, j);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.resource.get() != DisposableHelper.DISPOSED) {
            if (get() == 0) {
                this.downstream.onError(new MissingBackpressureException(a50.a.d(new StringBuilder("Can't deliver value "), this.count, " due to lack of requests")));
                DisposableHelper.dispose(this.resource);
                return;
            }
            oz1.c<? super Long> cVar = this.downstream;
            long j = this.count;
            this.count = j + 1;
            cVar.onNext(Long.valueOf(j));
            io.reactivex.internal.util.b.g(this, 1L);
        }
    }

    public void setResource(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.resource, bVar);
    }
}
