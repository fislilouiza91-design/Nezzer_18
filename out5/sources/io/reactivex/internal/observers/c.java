package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import uu1.q;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<T> implements q<T>, io.reactivex.disposables.b {
    public final q<? super T> a;
    public final g<? super io.reactivex.disposables.b> b;
    public final Functions.b c;
    public io.reactivex.disposables.b d;

    public c(q qVar, g gVar, Functions.b bVar) {
        this.a = qVar;
        this.b = gVar;
        this.c = bVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        io.reactivex.disposables.b bVar = this.d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.d = disposableHelper;
            try {
                this.c.getClass();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                bv1.a.b(th);
            }
            bVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // uu1.q
    public final void onComplete() {
        io.reactivex.disposables.b bVar = this.d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.d = disposableHelper;
            this.a.onComplete();
        }
    }

    @Override // uu1.q
    public final void onError(Throwable th) {
        io.reactivex.disposables.b bVar = this.d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper) {
            bv1.a.b(th);
        } else {
            this.d = disposableHelper;
            this.a.onError(th);
        }
    }

    @Override // uu1.q
    public final void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        q<? super T> qVar = this.a;
        try {
            this.b.accept(bVar);
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                qVar.onSubscribe(this);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            bVar.dispose();
            this.d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, qVar);
        }
    }
}
