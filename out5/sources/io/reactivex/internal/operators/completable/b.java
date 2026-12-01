package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.c;
import io.reactivex.internal.functions.Functions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends uu1.a {
    public final yu1.a a;

    public b(yu1.a aVar) {
        this.a = aVar;
    }

    @Override // uu1.a
    public final void b(uu1.b bVar) {
        io.reactivex.disposables.b bVarA = c.a(Functions.b);
        bVar.onSubscribe(bVarA);
        try {
            this.a.run();
            if (bVarA.isDisposed()) {
                return;
            }
            bVar.onComplete();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            if (bVarA.isDisposed()) {
                bv1.a.b(th);
            } else {
                bVar.onError(th);
            }
        }
    }
}
