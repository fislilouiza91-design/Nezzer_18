package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableWithLatestFrom$WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements av1.a<T>, oz1.d {
    private static final long serialVersionUID = -312246233408980075L;
    final yu1.c<? super T, ? super U, ? extends R> combiner;
    final oz1.c<? super R> downstream;
    final AtomicReference<oz1.d> upstream = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<oz1.d> other = new AtomicReference<>();

    public FlowableWithLatestFrom$WithLatestFromSubscriber(oz1.c<? super R> cVar, yu1.c<? super T, ? super U, ? extends R> cVar2) {
        this.downstream = cVar;
        this.combiner = cVar2;
    }

    @Override // oz1.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override // oz1.c
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onComplete();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        if (tryOnNext(t7)) {
            return;
        }
        this.upstream.get().request(1L);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
    }

    public void otherError(Throwable th2) {
        SubscriptionHelper.cancel(this.upstream);
        this.downstream.onError(th2);
    }

    @Override // oz1.d
    public void request(long j12) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j12);
    }

    public boolean setOther(oz1.d dVar) {
        return SubscriptionHelper.setOnce(this.other, dVar);
    }

    @Override // av1.a
    public boolean tryOnNext(T t7) {
        U u12 = get();
        if (u12 != null) {
            try {
                R rApply = this.combiner.apply(t7, u12);
                io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                this.downstream.onNext(rApply);
                return true;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                cancel();
                this.downstream.onError(th2);
            }
        }
        return false;
    }
}
