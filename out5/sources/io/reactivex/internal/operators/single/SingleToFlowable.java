package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import uu1.e;
import uu1.g;
import uu1.t;
import uu1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SingleToFlowable<T> extends e<T> {
    public final u<? extends T> b;

    public static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements t<T> {
        private static final long serialVersionUID = 187782011903685568L;
        io.reactivex.disposables.b upstream;

        public SingleToFlowableObserver(oz1.c<? super T> cVar) {
            super(cVar);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // uu1.t
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // uu1.t
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // uu1.t
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public SingleToFlowable(u<? extends T> uVar) {
        this.b = uVar;
    }

    @Override // uu1.e
    public final void c(g gVar) {
        this.b.a(new SingleToFlowableObserver(gVar));
    }
}
