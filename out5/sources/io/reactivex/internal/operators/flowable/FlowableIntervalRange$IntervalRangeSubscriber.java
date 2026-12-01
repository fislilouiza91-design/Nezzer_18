package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableIntervalRange$IntervalRangeSubscriber extends AtomicLong implements oz1.d, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final oz1.c<? super Long> downstream;
    final long end;
    final AtomicReference<io.reactivex.disposables.b> resource = new AtomicReference<>();

    public FlowableIntervalRange$IntervalRangeSubscriber(oz1.c<? super Long> cVar, long j, long j2) {
        this.downstream = cVar;
        this.count = j;
        this.end = j2;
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
        io.reactivex.disposables.b bVar = this.resource.get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            long j = get();
            if (j == 0) {
                this.downstream.onError(new MissingBackpressureException(a50.a.d(new StringBuilder("Can't deliver value "), this.count, " due to lack of requests")));
                DisposableHelper.dispose(this.resource);
                return;
            }
            long j2 = this.count;
            this.downstream.onNext(Long.valueOf(j2));
            if (j2 == this.end) {
                if (this.resource.get() != disposableHelper) {
                    this.downstream.onComplete();
                }
                DisposableHelper.dispose(this.resource);
            } else {
                this.count = j2 + 1;
                if (j != Long.MAX_VALUE) {
                    decrementAndGet();
                }
            }
        }
    }

    public void setResource(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.resource, bVar);
    }
}
