package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j<T> extends uu1.l<T> {
    public final Functions.f a;

    public j(Functions.f fVar) {
        this.a = fVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        try {
            Serializable serializable = this.a.a;
            io.reactivex.internal.functions.a.b(serializable, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = (Throwable) serializable;
        } catch (Throwable th) {
            th = th;
            io.reactivex.exceptions.a.a(th);
        }
        EmptyDisposable.error(th, qVar);
    }
}
