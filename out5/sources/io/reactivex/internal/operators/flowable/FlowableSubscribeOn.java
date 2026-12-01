package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FlowableSubscribeOn<T> extends a<T, T> {
    public final uu1.r c;
    public final boolean d;

    public static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements uu1.g<T>, oz1.d, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final oz1.c<? super T> downstream;
        final boolean nonScheduledRequests;
        oz1.b<T> source;
        final uu1.r.c worker;
        final AtomicReference<oz1.d> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        public static final class a implements Runnable {
            public final oz1.d a;
            public final long b;

            public a(long j, oz1.d dVar) {
                this.a = dVar;
                this.b = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.request(this.b);
            }
        }

        public SubscribeOnSubscriber(oz1.c<? super T> cVar, uu1.r.c cVar2, oz1.b<T> bVar, boolean z) {
            this.downstream = cVar;
            this.worker = cVar2;
            this.source = bVar;
            this.nonScheduledRequests = !z;
        }

        @Override // oz1.d
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // oz1.c
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // oz1.c
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // oz1.c
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // oz1.c
        public void onSubscribe(oz1.d dVar) {
            if (SubscriptionHelper.setOnce(this.upstream, dVar)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, dVar);
                }
            }
        }

        @Override // oz1.d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                oz1.d dVar = this.upstream.get();
                if (dVar != null) {
                    requestUpstream(j, dVar);
                    return;
                }
                io.reactivex.internal.util.b.a(this.requested, j);
                oz1.d dVar2 = this.upstream.get();
                if (dVar2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, dVar2);
                    }
                }
            }
        }

        public void requestUpstream(long j, oz1.d dVar) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                dVar.request(j);
            } else {
                this.worker.a(new a(j, dVar));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            oz1.b<T> bVar = this.source;
            this.source = null;
            bVar.subscribe(this);
        }
    }

    public FlowableSubscribeOn(uu1.e eVar, uu1.r rVar) {
        super(eVar);
        this.c = rVar;
        this.d = true;
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        uu1.r.c cVarA = this.c.a();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(gVar, cVarA, this.b, this.d);
        gVar.onSubscribe(subscribeOnSubscriber);
        cVarA.a(subscribeOnSubscriber);
    }
}
