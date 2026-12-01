package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableWithLatestFromMany$WithLatestFromSubscriber<T, R> extends AtomicInteger implements av1.a<T>, oz1.d {
    private static final long serialVersionUID = 1577321883966341961L;
    final yu1.h<? super Object[], R> combiner;
    volatile boolean done;
    final oz1.c<? super R> downstream;
    final AtomicThrowable error;
    final AtomicLong requested;
    final FlowableWithLatestFromMany$WithLatestInnerSubscriber[] subscribers;
    final AtomicReference<oz1.d> upstream;
    final AtomicReferenceArray<Object> values;

    public FlowableWithLatestFromMany$WithLatestFromSubscriber(oz1.c<? super R> cVar, yu1.h<? super Object[], R> hVar, int i12) {
        this.downstream = cVar;
        this.combiner = hVar;
        FlowableWithLatestFromMany$WithLatestInnerSubscriber[] flowableWithLatestFromMany$WithLatestInnerSubscriberArr = new FlowableWithLatestFromMany$WithLatestInnerSubscriber[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            flowableWithLatestFromMany$WithLatestInnerSubscriberArr[i13] = new FlowableWithLatestFromMany$WithLatestInnerSubscriber(this, i13);
        }
        this.subscribers = flowableWithLatestFromMany$WithLatestInnerSubscriberArr;
        this.values = new AtomicReferenceArray<>(i12);
        this.upstream = new AtomicReference<>();
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
    }

    @Override // oz1.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        for (FlowableWithLatestFromMany$WithLatestInnerSubscriber flowableWithLatestFromMany$WithLatestInnerSubscriber : this.subscribers) {
            flowableWithLatestFromMany$WithLatestInnerSubscriber.dispose();
        }
    }

    public void cancelAllBut(int i12) {
        FlowableWithLatestFromMany$WithLatestInnerSubscriber[] flowableWithLatestFromMany$WithLatestInnerSubscriberArr = this.subscribers;
        for (int i13 = 0; i13 < flowableWithLatestFromMany$WithLatestInnerSubscriberArr.length; i13++) {
            if (i13 != i12) {
                flowableWithLatestFromMany$WithLatestInnerSubscriberArr[i13].dispose();
            }
        }
    }

    public void innerComplete(int i12, boolean z12) {
        if (z12) {
            return;
        }
        this.done = true;
        SubscriptionHelper.cancel(this.upstream);
        cancelAllBut(i12);
        io.reactivex.internal.util.d.b(this.downstream, this, this.error);
    }

    public void innerError(int i12, Throwable th2) {
        this.done = true;
        SubscriptionHelper.cancel(this.upstream);
        cancelAllBut(i12);
        io.reactivex.internal.util.d.d(this.downstream, th2, this, this.error);
    }

    public void innerNext(int i12, Object obj) {
        this.values.set(i12, obj);
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        io.reactivex.internal.util.d.b(this.downstream, this, this.error);
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        if (this.done) {
            bv1.a.b(th2);
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        io.reactivex.internal.util.d.d(this.downstream, th2, this, this.error);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        if (tryOnNext(t7) || this.done) {
            return;
        }
        this.upstream.get().request(1L);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
    }

    @Override // oz1.d
    public void request(long j12) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j12);
    }

    public void subscribe(oz1.b<?>[] bVarArr, int i12) {
        FlowableWithLatestFromMany$WithLatestInnerSubscriber[] flowableWithLatestFromMany$WithLatestInnerSubscriberArr = this.subscribers;
        AtomicReference<oz1.d> atomicReference = this.upstream;
        for (int i13 = 0; i13 < i12 && atomicReference.get() != SubscriptionHelper.CANCELLED; i13++) {
            bVarArr[i13].subscribe(flowableWithLatestFromMany$WithLatestInnerSubscriberArr[i13]);
        }
    }

    @Override // av1.a
    public boolean tryOnNext(T t7) {
        if (!this.done) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.values;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t7;
            int i12 = 0;
            while (i12 < length) {
                Object obj = atomicReferenceArray.get(i12);
                if (obj != null) {
                    i12++;
                    objArr[i12] = obj;
                }
            }
            try {
                R rApply = this.combiner.apply(objArr);
                io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                io.reactivex.internal.util.d.f(this.downstream, rApply, this, this.error);
                return true;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                cancel();
                onError(th2);
                return false;
            }
        }
        return false;
    }
}
