package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableRefCount<T> extends uu1.l<T> {

    public static final class RefConnection extends AtomicReference<io.reactivex.disposables.b> implements Runnable, yu1.g<io.reactivex.disposables.b> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final ObservableRefCount<?> parent;
        long subscriberCount;
        io.reactivex.disposables.b timer;

        public RefConnection(ObservableRefCount<?> observableRefCount) {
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

    public static final class RefCountObserver<T> extends AtomicBoolean implements uu1.q<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final uu1.q<? super T> downstream;
        final ObservableRefCount<T> parent;
        io.reactivex.disposables.b upstream;

        public RefCountObserver(uu1.q<? super T> qVar, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = qVar;
            this.connection = refConnection;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // uu1.q
        public void onComplete() {
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // uu1.q
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                throw null;
            }
            bv1.a.b(th);
        }

        @Override // uu1.q
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }
}
