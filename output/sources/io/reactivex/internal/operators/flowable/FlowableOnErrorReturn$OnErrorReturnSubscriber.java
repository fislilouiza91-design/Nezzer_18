package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableOnErrorReturn$OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {
    private static final long serialVersionUID = -3740826063558713822L;
    final yu1.h<? super Throwable, ? extends T> valueSupplier;

    public FlowableOnErrorReturn$OnErrorReturnSubscriber(oz1.c<? super T> cVar, yu1.h<? super Throwable, ? extends T> hVar) {
        super(cVar);
        this.valueSupplier = hVar;
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onError(Throwable th2) {
        try {
            T tApply = this.valueSupplier.apply(th2);
            io.reactivex.internal.functions.a.b(tApply, "The valueSupplier returned a null value");
            complete(tApply);
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.a(th3);
            this.downstream.onError(new CompositeException(th2, th3));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onNext(T t7) {
        this.produced++;
        this.downstream.onNext((Object) t7);
    }
}
