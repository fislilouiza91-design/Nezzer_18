package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import uu1.e;
import uu1.g;
import uu1.i;
import uu1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class MaybeToFlowable<T> extends e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j<T> f56157b;

    public static final class MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements i<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        io.reactivex.disposables.b upstream;

        public MaybeToFlowableSubscriber(oz1.c<? super T> cVar) {
            super(cVar);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // uu1.i
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // uu1.i
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // uu1.i
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // uu1.i
        public void onSuccess(T t7) {
            complete(t7);
        }
    }

    public MaybeToFlowable(j<T> jVar) {
        this.f56157b = jVar;
    }

    @Override // uu1.e
    public final void c(g gVar) {
        this.f56157b.a(new MaybeToFlowableSubscriber(gVar));
    }
}
