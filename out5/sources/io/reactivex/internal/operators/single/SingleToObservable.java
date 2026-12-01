package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import uu1.l;
import uu1.q;
import uu1.t;
import uu1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SingleToObservable<T> extends l<T> {
    public final u<? extends T> a;

    public static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements t<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        io.reactivex.disposables.b upstream;

        public SingleToObservableObserver(q<? super T> qVar) {
            super(qVar);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        @Override // uu1.t
        public void onError(Throwable th) {
            error(th);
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

    public SingleToObservable(u<? extends T> uVar) {
        this.a = uVar;
    }

    @Override // uu1.l
    public final void j(q<? super T> qVar) {
        this.a.a(new SingleToObservableObserver(qVar));
    }
}
