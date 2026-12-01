package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class FlowableSampleTimed$SampleTimedSubscriber<T> extends AtomicReference<T> implements uu1.g<T>, oz1.d, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final oz1.c<? super T> downstream;
    final long period;
    final uu1.r scheduler;
    final TimeUnit unit;
    oz1.d upstream;
    final AtomicLong requested = new AtomicLong();
    final SequentialDisposable timer = new SequentialDisposable();

    public FlowableSampleTimed$SampleTimedSubscriber(oz1.c<? super T> cVar, long j12, TimeUnit timeUnit, uu1.r rVar) {
        this.downstream = cVar;
        this.period = j12;
        this.unit = timeUnit;
        this.scheduler = rVar;
    }

    @Override // oz1.d
    public void cancel() {
        cancelTimer();
        this.upstream.cancel();
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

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

    @Override // oz1.c
    public void onComplete() {
        cancelTimer();
        complete();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        cancelTimer();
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
            SequentialDisposable sequentialDisposable = this.timer;
            uu1.r rVar = this.scheduler;
            long j12 = this.period;
            sequentialDisposable.replace(rVar.e(this, j12, j12, this.unit));
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            io.reactivex.internal.util.b.a(this.requested, j12);
        }
    }
}
