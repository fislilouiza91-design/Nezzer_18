package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableLimit$LimitSubscriber<T> extends AtomicLong implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = 2288246011222124525L;
    final oz1.c<? super T> downstream;
    long remaining;
    oz1.d upstream;

    public FlowableLimit$LimitSubscriber(oz1.c<? super T> cVar, long j) {
        this.downstream = cVar;
        this.remaining = j;
        lazySet(j);
    }

    @Override // oz1.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.remaining > 0) {
            this.remaining = 0L;
            this.downstream.onComplete();
        }
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (this.remaining <= 0) {
            bv1.a.b(th);
        } else {
            this.remaining = 0L;
            this.downstream.onError(th);
        }
    }

    @Override // oz1.c
    public void onNext(T t) {
        long j = this.remaining;
        if (j > 0) {
            long j2 = j - 1;
            this.remaining = j2;
            this.downstream.onNext(t);
            if (j2 == 0) {
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            if (this.remaining == 0) {
                dVar.cancel();
                EmptySubscription.complete(this.downstream);
            } else {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // oz1.d
    public void request(long j) {
        long j2;
        long j3;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if (j2 == 0) {
                    return;
                } else {
                    j3 = j2 <= j ? j2 : j;
                }
            } while (!compareAndSet(j2, j2 - j3));
            this.upstream.request(j3);
        }
    }
}
