package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.f;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;
import uu1.u;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleResumeNext$ResumeMainSingleObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements t<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -5314538511045349925L;
    final t<? super T> downstream;
    final h<? super Throwable, ? extends u<? extends T>> nextFunction;

    public SingleResumeNext$ResumeMainSingleObserver(t<? super T> tVar, h<? super Throwable, ? extends u<? extends T>> hVar) {
        this.downstream = tVar;
        this.nextFunction = hVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.t
    public void onError(Throwable th2) {
        try {
            u<? extends T> uVarApply = this.nextFunction.apply(th2);
            io.reactivex.internal.functions.a.b(uVarApply, "The nextFunction returned a null SingleSource.");
            uVarApply.a(new f(this, this.downstream));
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.a(th3);
            this.downstream.onError(new CompositeException(th2, th3));
        }
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        this.downstream.onSuccess(t7);
    }
}
