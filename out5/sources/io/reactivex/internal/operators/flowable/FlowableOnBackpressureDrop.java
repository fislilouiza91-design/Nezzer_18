package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FlowableOnBackpressureDrop<T> extends a<T, T> implements yu1.g<T> {
    public final FlowableOnBackpressureDrop c;

    public static final class BackpressureDropSubscriber<T> extends AtomicLong implements uu1.g<T>, oz1.d {
        private static final long serialVersionUID = -6246093802440953054L;
        boolean done;
        final oz1.c<? super T> downstream;
        final yu1.g<? super T> onDrop;
        oz1.d upstream;

        public BackpressureDropSubscriber(oz1.c<? super T> cVar, yu1.g<? super T> gVar) {
            this.downstream = cVar;
            this.onDrop = gVar;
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
            if (get() != 0) {
                this.downstream.onNext(t);
                io.reactivex.internal.util.b.g(this, 1L);
                return;
            }
            try {
                this.onDrop.accept(t);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                cancel();
                onError(th);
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

    public FlowableOnBackpressureDrop(f fVar) {
        super(fVar);
        this.c = this;
    }

    @Override // yu1.g
    public final void accept(T t) {
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        this.b.b(new BackpressureDropSubscriber(gVar, this.c));
    }
}
