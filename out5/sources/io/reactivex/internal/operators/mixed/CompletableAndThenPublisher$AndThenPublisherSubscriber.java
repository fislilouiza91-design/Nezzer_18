package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oz1.c;
import oz1.d;
import uu1.b;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableAndThenPublisher$AndThenPublisherSubscriber<R> extends AtomicReference<d> implements g<R>, b, d {
    private static final long serialVersionUID = -8948264376121066672L;
    final c<? super R> downstream;
    oz1.b<? extends R> other;
    final AtomicLong requested = new AtomicLong();
    io.reactivex.disposables.b upstream;

    public CompletableAndThenPublisher$AndThenPublisherSubscriber(c<? super R> cVar, oz1.b<? extends R> bVar) {
        this.downstream = cVar;
        this.other = bVar;
    }

    @Override // oz1.d
    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    @Override // oz1.c
    public void onComplete() {
        oz1.b<? extends R> bVar = this.other;
        if (bVar == null) {
            this.downstream.onComplete();
        } else {
            this.other = null;
            bVar.subscribe(this);
        }
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // oz1.c
    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.requested, j);
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, dVar);
    }
}
