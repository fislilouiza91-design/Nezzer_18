package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.j;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeFlatMapNotification$FlatMapMaybeObserver<T, R> extends AtomicReference<io.reactivex.disposables.b> implements i<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 4375739915521278546L;
    final i<? super R> downstream;
    final Callable<? extends j<? extends R>> onCompleteSupplier;
    final h<? super Throwable, ? extends j<? extends R>> onErrorMapper;
    final h<? super T, ? extends j<? extends R>> onSuccessMapper;
    io.reactivex.disposables.b upstream;

    public final class a implements i<R> {
        public a() {
        }

        @Override // uu1.i
        public final void onComplete() {
            MaybeFlatMapNotification$FlatMapMaybeObserver.this.downstream.onComplete();
        }

        @Override // uu1.i
        public final void onError(Throwable th2) {
            MaybeFlatMapNotification$FlatMapMaybeObserver.this.downstream.onError(th2);
        }

        @Override // uu1.i
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(MaybeFlatMapNotification$FlatMapMaybeObserver.this, bVar);
        }

        @Override // uu1.i
        public final void onSuccess(R r6) {
            MaybeFlatMapNotification$FlatMapMaybeObserver.this.downstream.onSuccess(r6);
        }
    }

    public MaybeFlatMapNotification$FlatMapMaybeObserver(i<? super R> iVar, h<? super T, ? extends j<? extends R>> hVar, h<? super Throwable, ? extends j<? extends R>> hVar2, Callable<? extends j<? extends R>> callable) {
        this.downstream = iVar;
        this.onSuccessMapper = hVar;
        this.onErrorMapper = hVar2;
        this.onCompleteSupplier = callable;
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
        try {
            j<? extends R> jVarCall = this.onCompleteSupplier.call();
            io.reactivex.internal.functions.a.b(jVarCall, "The onCompleteSupplier returned a null MaybeSource");
            jVarCall.a(new a());
        } catch (Exception e12) {
            io.reactivex.exceptions.a.a(e12);
            this.downstream.onError(e12);
        }
    }

    @Override // uu1.i
    public void onError(Throwable th2) {
        try {
            j<? extends R> jVarApply = this.onErrorMapper.apply(th2);
            io.reactivex.internal.functions.a.b(jVarApply, "The onErrorMapper returned a null MaybeSource");
            jVarApply.a(new a());
        } catch (Exception e12) {
            io.reactivex.exceptions.a.a(e12);
            this.downstream.onError(new CompositeException(th2, e12));
        }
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
            j<? extends R> jVarApply = this.onSuccessMapper.apply(t7);
            io.reactivex.internal.functions.a.b(jVarApply, "The onSuccessMapper returned a null MaybeSource");
            jVarApply.a(new a());
        } catch (Exception e12) {
            io.reactivex.exceptions.a.a(e12);
            this.downstream.onError(e12);
        }
    }
}
