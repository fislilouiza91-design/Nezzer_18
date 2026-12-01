package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FlowableRefCount<T> extends uu1.e<T> {

    public static final class RefConnection extends AtomicReference<io.reactivex.disposables.b> implements Runnable, yu1.g<io.reactivex.disposables.b> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final FlowableRefCount<?> parent;
        long subscriberCount;
        io.reactivex.disposables.b timer;

        public RefConnection(FlowableRefCount<?> flowableRefCount) {
        }

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }

        @Override // yu1.g
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
            throw null;
        }
    }

    public static final class RefCountSubscriber<T> extends AtomicBoolean implements uu1.g<T>, oz1.d {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final oz1.c<? super T> downstream;
        final FlowableRefCount<T> parent;
        oz1.d upstream;

        public RefCountSubscriber(oz1.c<? super T> cVar, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.downstream = cVar;
            this.connection = refConnection;
        }

        @Override // oz1.d
        public void cancel() {
            this.upstream.cancel();
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // oz1.c
        public void onComplete() {
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // oz1.c
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                throw null;
            }
            bv1.a.b(th);
        }

        @Override // oz1.c
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // oz1.c
        public void onSubscribe(oz1.d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // oz1.d
        public void request(long j) {
            this.upstream.request(j);
        }
    }
}
