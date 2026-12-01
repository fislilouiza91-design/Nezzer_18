package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableConcatWithSingle$ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements uu1.t<T> {
    private static final long serialVersionUID = -7346385463600070225L;
    u<? extends T> other;
    final AtomicReference<io.reactivex.disposables.b> otherDisposable;

    public FlowableConcatWithSingle$ConcatWithSubscriber(oz1.c<? super T> cVar, u<? extends T> uVar) {
        super(cVar);
        this.other = uVar;
        this.otherDisposable = new AtomicReference<>();
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.d
    public void cancel() {
        super.cancel();
        DisposableHelper.dispose(this.otherDisposable);
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onComplete() {
        this.upstream = SubscriptionHelper.CANCELLED;
        u<? extends T> uVar = this.other;
        this.other = null;
        uVar.a(this);
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext((Object) t);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.otherDisposable, bVar);
    }

    @Override // uu1.t
    public void onSuccess(T t) {
        complete(t);
    }
}
