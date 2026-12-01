package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class FlowableSamplePublisher$SamplePublisherSubscriber<T> extends AtomicReference<T> implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -3517602651313910099L;
    final oz1.c<? super T> downstream;
    final oz1.b<?> sampler;
    oz1.d upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<oz1.d> other = new AtomicReference<>();

    public FlowableSamplePublisher$SamplePublisherSubscriber(oz1.c<? super T> cVar, oz1.b<?> bVar) {
        this.downstream = cVar;
        this.sampler = bVar;
    }

    @Override // oz1.d
    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        this.upstream.cancel();
    }

    public void complete() {
        this.upstream.cancel();
        completion();
    }

    public abstract void completion();

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(andSet);
                io.reactivex.internal.util.b.g(this.requested, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
            }
        }
    }

    public void error(Throwable th2) {
        this.upstream.cancel();
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        completion();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        lazySet(t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            if (this.other.get() == null) {
                this.sampler.subscribe(new m(this));
                dVar.request(Long.MAX_VALUE);
            }
        }
    }

    @Override // oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            io.reactivex.internal.util.b.a(this.requested, j12);
        }
    }

    public abstract void run();

    public void setOther(oz1.d dVar) {
        SubscriptionHelper.setOnce(this.other, dVar, Long.MAX_VALUE);
    }
}
