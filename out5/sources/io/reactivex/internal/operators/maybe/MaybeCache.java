package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;
import uu1.h;
import uu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class MaybeCache<T> extends h<T> implements i<T> {
    public T a;

    public static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements io.reactivex.disposables.b {
        private static final long serialVersionUID = -5791853038359966195L;
        final i<? super T> downstream;

        public CacheDisposable(i<? super T> iVar, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.downstream = iVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (getAndSet(null) != null) {
                throw null;
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @Override // uu1.h
    public final void b(i<? super T> iVar) {
        iVar.onSubscribe(new CacheDisposable(iVar, this));
        throw null;
    }

    @Override // uu1.i
    public final void onComplete() {
        throw null;
    }

    @Override // uu1.i
    public final void onError(Throwable th) {
        throw null;
    }

    @Override // uu1.i
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
    }

    @Override // uu1.i
    public final void onSuccess(T t) {
        this.a = t;
        throw null;
    }
}
