package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableDoFinally$DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements av1.a<T> {
    private static final long serialVersionUID = 4109457741734051389L;
    final av1.a<? super T> downstream;
    final yu1.a onFinally;
    av1.d<T> qs;
    boolean syncFused;
    oz1.d upstream;

    public FlowableDoFinally$DoFinallyConditionalSubscriber(av1.a<? super T> aVar, yu1.a aVar2) {
        this.downstream = aVar;
        this.onFinally = aVar2;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void cancel() {
        this.upstream.cancel();
        runFinally();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public void clear() {
        this.qs.clear();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public boolean isEmpty() {
        return this.qs.isEmpty();
    }

    @Override // oz1.c
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    @Override // oz1.c
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            if (dVar instanceof av1.d) {
                this.qs = (av1.d) dVar;
            }
            this.downstream.onSubscribe(this);
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    @Nullable
    public T poll() throws Exception {
        T tPoll = this.qs.poll();
        if (tPoll == null && this.syncFused) {
            runFinally();
        }
        return tPoll;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void request(long j) {
        this.upstream.request(j);
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.c
    public int requestFusion(int i) {
        av1.d<T> dVar = this.qs;
        if (dVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = dVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.syncFused = iRequestFusion == 1;
        }
        return iRequestFusion;
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                bv1.a.b(th);
            }
        }
    }

    @Override // av1.a
    public boolean tryOnNext(T t) {
        return this.downstream.tryOnNext(t);
    }
}
