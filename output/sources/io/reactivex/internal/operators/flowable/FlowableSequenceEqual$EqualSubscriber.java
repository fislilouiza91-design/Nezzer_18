package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableSequenceEqual$EqualSubscriber<T> extends AtomicReference<oz1.d> implements uu1.g<T> {
    private static final long serialVersionUID = 4804128302091633067L;
    volatile boolean done;
    final int limit;
    final n parent;
    final int prefetch;
    long produced;
    volatile av1.g<T> queue;
    int sourceMode;

    public FlowableSequenceEqual$EqualSubscriber(n nVar, int i12) {
        this.parent = nVar;
        this.limit = i12 - (i12 >> 2);
        this.prefetch = i12;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void clear() {
        av1.g<T> gVar = this.queue;
        if (gVar != null) {
            gVar.clear();
        }
    }

    @Override // oz1.c
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.parent.innerError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        if (this.sourceMode != 0 || this.queue.offer(t7)) {
            this.parent.drain();
        } else {
            onError(new MissingBackpressureException());
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            if (dVar instanceof av1.d) {
                av1.d dVar2 = (av1.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    dVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            dVar.request(this.prefetch);
        }
    }

    public void request() {
        if (this.sourceMode != 1) {
            long j12 = this.produced + 1;
            if (j12 < this.limit) {
                this.produced = j12;
            } else {
                this.produced = 0L;
                get().request(j12);
            }
        }
    }
}
