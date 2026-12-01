package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleFlatMapCompletable$FlatMapCompletableObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements t<T>, uu1.b, io.reactivex.disposables.b {
    private static final long serialVersionUID = -2177128922851101253L;
    final uu1.b downstream;
    final h<? super T, ? extends uu1.c> mapper;

    public SingleFlatMapCompletable$FlatMapCompletableObserver(uu1.b bVar, h<? super T, ? extends uu1.c> hVar) {
        this.downstream = bVar;
        this.mapper = hVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.b
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // uu1.t
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this, bVar);
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        try {
            uu1.c cVarApply = this.mapper.apply(t7);
            io.reactivex.internal.functions.a.b(cVarApply, "The mapper returned a null CompletableSource");
            uu1.c cVar = cVarApply;
            if (isDisposed()) {
                return;
            }
            cVar.a(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            onError(th2);
        }
    }
}
