package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.j;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeFlatten$FlatMapMaybeObserver<T, R> extends AtomicReference<io.reactivex.disposables.b> implements i<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 4375739915521278546L;
    final i<? super R> downstream;
    final h<? super T, ? extends j<? extends R>> mapper;
    io.reactivex.disposables.b upstream;

    public final class a implements i<R> {
        public a() {
        }

        @Override // uu1.i
        public final void onComplete() {
            MaybeFlatten$FlatMapMaybeObserver.this.downstream.onComplete();
        }

        @Override // uu1.i
        public final void onError(Throwable th2) {
            MaybeFlatten$FlatMapMaybeObserver.this.downstream.onError(th2);
        }

        @Override // uu1.i
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(MaybeFlatten$FlatMapMaybeObserver.this, bVar);
        }

        @Override // uu1.i
        public final void onSuccess(R r6) {
            MaybeFlatten$FlatMapMaybeObserver.this.downstream.onSuccess(r6);
        }
    }

    public MaybeFlatten$FlatMapMaybeObserver(i<? super R> iVar, h<? super T, ? extends j<? extends R>> hVar) {
        this.downstream = iVar;
        this.mapper = hVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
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
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.i
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.i
    public void onSuccess(T t7) {
        try {
            j<? extends R> jVarApply = this.mapper.apply(t7);
            io.reactivex.internal.functions.a.b(jVarApply, "The mapper returned a null MaybeSource");
            j<? extends R> jVar = jVarApply;
            if (isDisposed()) {
                return;
            }
            jVar.a(new a());
        } catch (Exception e12) {
            io.reactivex.exceptions.a.a(e12);
            this.downstream.onError(e12);
        }
    }
}
