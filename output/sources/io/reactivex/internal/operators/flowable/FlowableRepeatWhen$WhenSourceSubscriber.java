package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.processors.UnicastProcessor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements uu1.g<T> {
    private static final long serialVersionUID = -5604623027276966720L;
    protected final oz1.c<? super T> downstream;
    protected final io.reactivex.processors.a<U> processor;
    private long produced;
    protected final oz1.d receiver;

    public FlowableRepeatWhen$WhenSourceSubscriber(oz1.c<? super T> cVar, io.reactivex.processors.a<U> aVar, oz1.d dVar) {
        super(false);
        this.downstream = cVar;
        this.processor = aVar;
        this.receiver = dVar;
    }

    public final void again(U u12) {
        setSubscription(EmptySubscription.INSTANCE);
        long j12 = this.produced;
        if (j12 != 0) {
            this.produced = 0L;
            produced(j12);
        }
        this.receiver.request(1L);
        ((UnicastProcessor) this.processor).onNext(u12);
    }

    @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, oz1.d
    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    public abstract /* synthetic */ void onComplete();

    public abstract /* synthetic */ void onError(Throwable th2);

    @Override // oz1.c
    public final void onNext(T t7) {
        this.produced++;
        this.downstream.onNext(t7);
    }

    @Override // oz1.c
    public final void onSubscribe(oz1.d dVar) {
        setSubscription(dVar);
    }
}
