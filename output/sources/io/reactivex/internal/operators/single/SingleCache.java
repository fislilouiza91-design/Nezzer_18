package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicBoolean;
import uu1.s;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SingleCache<T> extends s<T> implements t<T> {

    public static final class CacheDisposable<T> extends AtomicBoolean implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 7514387411091976596L;
        final t<? super T> downstream;
        final SingleCache<T> parent;

        public CacheDisposable(t<? super T> tVar, SingleCache<T> singleCache) {
            this.downstream = tVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get();
        }
    }
}
