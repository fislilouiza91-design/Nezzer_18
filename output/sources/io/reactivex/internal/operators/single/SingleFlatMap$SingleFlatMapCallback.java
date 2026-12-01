package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;
import uu1.u;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleFlatMap$SingleFlatMapCallback<T, R> extends AtomicReference<io.reactivex.disposables.b> implements t<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 3258103020495908596L;
    final t<? super R> downstream;
    final h<? super T, ? extends u<? extends R>> mapper;

    public static final class a<R> implements t<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<io.reactivex.disposables.b> f56319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t<? super R> f56320b;

        public a(AtomicReference<io.reactivex.disposables.b> atomicReference, t<? super R> tVar) {
            this.f56319a = atomicReference;
            this.f56320b = tVar;
        }

        @Override // uu1.t
        public final void onError(Throwable th2) {
            this.f56320b.onError(th2);
        }

        @Override // uu1.t
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this.f56319a, bVar);
        }

        @Override // uu1.t
        public final void onSuccess(R r6) {
            this.f56320b.onSuccess(r6);
        }
    }

    public SingleFlatMap$SingleFlatMapCallback(t<? super R> tVar, h<? super T, ? extends u<? extends R>> hVar) {
        this.downstream = tVar;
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

    @Override // uu1.t
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        try {
            u<? extends R> uVarApply = this.mapper.apply(t7);
            io.reactivex.internal.functions.a.b(uVarApply, "The single returned by the mapper is null");
            u<? extends R> uVar = uVarApply;
            if (isDisposed()) {
                return;
            }
            uVar.a(new a(this, this.downstream));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.downstream.onError(th2);
        }
    }
}
