package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.t;
import uu1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements i<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 4603919676453758899L;
    final t<? super T> downstream;
    final u<? extends T> other;

    public static final class a<T> implements t<T> {
        public final t<? super T> a;
        public final AtomicReference<io.reactivex.disposables.b> b;

        public a(AtomicReference atomicReference, t tVar) {
            this.a = tVar;
            this.b = atomicReference;
        }

        @Override // uu1.t
        public final void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // uu1.t
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.b, bVar);
        }

        @Override // uu1.t
        public final void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver(t<? super T> tVar, u<? extends T> uVar) {
        this.downstream = tVar;
        this.other = uVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.i
    public void onComplete() {
        io.reactivex.disposables.b bVar = get();
        if (bVar == DisposableHelper.DISPOSED || !compareAndSet(bVar, null)) {
            return;
        }
        this.other.a(new a(this, this.downstream));
    }

    @Override // uu1.i
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // uu1.i
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.i
    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
