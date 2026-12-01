package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import java.util.concurrent.atomic.AtomicReference;
import uu1.o;
import uu1.q;
import uu1.t;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleFlatMapObservable$FlatMapObserver<T, R> extends AtomicReference<b> implements q<R>, t<T>, b {
    private static final long serialVersionUID = -8948264376121066672L;
    final q<? super R> downstream;
    final h<? super T, ? extends o<? extends R>> mapper;

    public SingleFlatMapObservable$FlatMapObserver(q<? super R> qVar, h<? super T, ? extends o<? extends R>> hVar) {
        this.downstream = qVar;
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

    @Override // uu1.q
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(R r6) {
        this.downstream.onNext(r6);
    }

    @Override // uu1.q
    public void onSubscribe(b bVar) {
        DisposableHelper.replace(this, bVar);
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        try {
            o<? extends R> oVarApply = this.mapper.apply(t7);
            a.b(oVarApply, "The mapper returned a null Publisher");
            oVarApply.subscribe(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(th2);
        }
    }
}
