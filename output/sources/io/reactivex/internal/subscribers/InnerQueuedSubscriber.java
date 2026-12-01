package io.reactivex.internal.subscribers;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<d> implements g<T>, d {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final c<T> parent;
    final int prefetch;
    long produced;
    volatile av1.g<T> queue;

    public InnerQueuedSubscriber(c<T> cVar, int i12) {
        this.parent = cVar;
        this.prefetch = i12;
        this.limit = i12 - (i12 >> 2);
    }

    @Override // oz1.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // oz1.c
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        this.parent.innerError(this, th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t7);
        } else {
            this.parent.drain();
        }
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            if (dVar instanceof av1.d) {
                av1.d dVar2 = (av1.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    int i12 = this.prefetch;
                    dVar.request(i12 >= 0 ? i12 : Long.MAX_VALUE);
                    return;
                }
            }
            int i13 = this.prefetch;
            this.queue = i13 < 0 ? new io.reactivex.internal.queue.a<>(-i13) : new SpscArrayQueue<>(i13);
            int i14 = this.prefetch;
            dVar.request(i14 >= 0 ? i14 : Long.MAX_VALUE);
        }
    }

    public av1.g<T> queue() {
        return this.queue;
    }

    @Override // oz1.d
    public void request(long j12) {
        if (this.fusionMode != 1) {
            long j13 = this.produced + j12;
            if (j13 < this.limit) {
                this.produced = j13;
            } else {
                this.produced = 0L;
                get().request(j13);
            }
        }
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j12 = this.produced + 1;
            if (j12 != this.limit) {
                this.produced = j12;
            } else {
                this.produced = 0L;
                get().request(j12);
            }
        }
    }

    public void setDone() {
        this.done = true;
    }
}
