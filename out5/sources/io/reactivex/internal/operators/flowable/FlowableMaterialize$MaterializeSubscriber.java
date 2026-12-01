package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableMaterialize$MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, uu1.k<T>> {
    private static final long serialVersionUID = -3740826063558713822L;

    public FlowableMaterialize$MaterializeSubscriber(oz1.c<? super uu1.k<T>> cVar) {
        super(cVar);
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onComplete() {
        complete(uu1.k.b);
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onError(Throwable th) {
        io.reactivex.internal.functions.a.b(th, "error is null");
        complete(new uu1.k(NotificationLite.error(th)));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, oz1.c
    public void onNext(T t) {
        this.produced++;
        oz1.c<? super R> cVar = this.downstream;
        io.reactivex.internal.functions.a.b(t, "value is null");
        cVar.onNext(new uu1.k(t));
    }

    @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onDrop(uu1.k<T> kVar) {
        if (NotificationLite.isError(kVar.a)) {
            Object obj = kVar.a;
            bv1.a.b(NotificationLite.isError(obj) ? NotificationLite.getError(obj) : null);
        }
    }
}
