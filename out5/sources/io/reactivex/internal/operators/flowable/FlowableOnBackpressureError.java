package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FlowableOnBackpressureError<T> extends a<T, T> {

    public static final class BackpressureErrorSubscriber<T> extends AtomicLong implements uu1.g<T>, oz1.d {
        private static final long serialVersionUID = -3176480756392482682L;
        boolean done;
        final oz1.c<? super T> downstream;
        oz1.d upstream;

        public BackpressureErrorSubscriber(oz1.c<? super T> cVar) {
            this.downstream = cVar;
        }

        @Override // oz1.d
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // oz1.c
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // oz1.c
        public void onError(Throwable th) {
            if (this.done) {
                bv1.a.b(th);
            } else {
                this.done = true;
                this.downstream.onError(th);
            }
        }

        @Override // oz1.c
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (get() == 0) {
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            } else {
                this.downstream.onNext(t);
                io.reactivex.internal.util.b.g(this, 1L);
            }
        }

        @Override // oz1.c
        public void onSubscribe(oz1.d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // oz1.d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                io.reactivex.internal.util.b.a(this, j);
            }
        }
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        this.b.b(new BackpressureErrorSubscriber(gVar));
    }
}
