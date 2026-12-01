package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.j;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeOnErrorNext$OnErrorNextMaybeObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements i<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 2026620218879969836L;
    final boolean allowFatal;
    final i<? super T> downstream;
    final h<? super Throwable, ? extends j<? extends T>> resumeFunction;

    public static final class a<T> implements i<T> {
        public final i<? super T> a;
        public final AtomicReference<io.reactivex.disposables.b> b;

        public a(AtomicReference atomicReference, i iVar) {
            this.a = iVar;
            this.b = atomicReference;
        }

        @Override // uu1.i
        public final void onComplete() {
            this.a.onComplete();
        }

        @Override // uu1.i
        public final void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // uu1.i
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.b, bVar);
        }

        @Override // uu1.i
        public final void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public MaybeOnErrorNext$OnErrorNextMaybeObserver(i<? super T> iVar, h<? super Throwable, ? extends j<? extends T>> hVar, boolean z) {
        this.downstream = iVar;
        this.resumeFunction = hVar;
        this.allowFatal = z;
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
        this.downstream.onComplete();
    }

    @Override // uu1.i
    public void onError(Throwable th) {
        if (!this.allowFatal && !(th instanceof Exception)) {
            this.downstream.onError(th);
            return;
        }
        try {
            j<? extends T> jVarApply = this.resumeFunction.apply(th);
            io.reactivex.internal.functions.a.b(jVarApply, "The resumeFunction returned a null MaybeSource");
            j<? extends T> jVar = jVarApply;
            DisposableHelper.replace(this, null);
            jVar.a(new a(this, this.downstream));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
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
