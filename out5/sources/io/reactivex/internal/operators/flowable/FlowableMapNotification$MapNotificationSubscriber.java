package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableMapNotification$MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
    private static final long serialVersionUID = 2757120512858778108L;
    final Callable<? extends R> onCompleteSupplier;
    final yu1.h<? super Throwable, ? extends R> onErrorMapper;
    final yu1.h<? super T, ? extends R> onNextMapper;

    public FlowableMapNotification$MapNotificationSubscriber(oz1.c<? super R> cVar, yu1.h<? super T, ? extends R> hVar, yu1.h<? super Throwable, ? extends R> hVar2, Callable<? extends R> callable) {
        super(cVar);
        this.onNextMapper = hVar;
        this.onErrorMapper = hVar2;
        this.onCompleteSupplier = callable;
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onComplete() {
        try {
            R rCall = this.onCompleteSupplier.call();
            io.reactivex.internal.functions.a.b(rCall, "The onComplete publisher returned is null");
            complete(rCall);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            this.downstream.onError(th);
        }
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onError(Throwable th) {
        try {
            R rApply = this.onErrorMapper.apply(th);
            io.reactivex.internal.functions.a.b(rApply, "The onError publisher returned is null");
            complete(rApply);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onNext(T t) {
        try {
            R rApply = this.onNextMapper.apply(t);
            io.reactivex.internal.functions.a.b(rApply, "The onNext publisher returned is null");
            this.produced++;
            this.downstream.onNext(rApply);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            this.downstream.onError(th);
        }
    }
}
