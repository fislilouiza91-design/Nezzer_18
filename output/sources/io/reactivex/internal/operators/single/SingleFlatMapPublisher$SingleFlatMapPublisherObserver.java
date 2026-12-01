package io.reactivex.internal.operators.single;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;
import uu1.g;
import uu1.t;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleFlatMapPublisher$SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements t<S>, g<T>, d {
    private static final long serialVersionUID = 7759721921468635667L;
    io.reactivex.disposables.b disposable;
    final oz1.c<? super T> downstream;
    final h<? super S, ? extends oz1.b<? extends T>> mapper;
    final AtomicReference<d> parent = new AtomicReference<>();

    public SingleFlatMapPublisher$SingleFlatMapPublisherObserver(oz1.c<? super T> cVar, h<? super S, ? extends oz1.b<? extends T>> hVar) {
        this.downstream = cVar;
        this.mapper = hVar;
    }

    @Override // oz1.d
    public void cancel() {
        this.disposable.dispose();
        SubscriptionHelper.cancel(this.parent);
    }

    @Override // oz1.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // uu1.t
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // oz1.c
    public void onNext(T t7) {
        this.downstream.onNext(t7);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.disposable = bVar;
        this.downstream.onSubscribe(this);
    }

    @Override // uu1.t
    public void onSuccess(S s12) {
        try {
            oz1.b<? extends T> bVarApply = this.mapper.apply(s12);
            io.reactivex.internal.functions.a.b(bVarApply, "the mapper returned a null Publisher");
            bVarApply.subscribe(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(th2);
        }
    }

    @Override // oz1.d
    public void request(long j12) {
        SubscriptionHelper.deferredRequest(this.parent, this, j12);
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.deferredSetOnce(this.parent, this, dVar);
    }
}
