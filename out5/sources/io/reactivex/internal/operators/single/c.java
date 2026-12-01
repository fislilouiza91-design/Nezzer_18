package io.reactivex.internal.operators.single;

import com.aliexpress.module.cart.engine.utils.PdpPreloadManager;
import io.reactivex.internal.functions.Functions;
import java.util.List;
import uu1.s;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<T> extends s<T> {
    public final xl0.c a;

    public c(xl0.c cVar) {
        this.a = cVar;
    }

    @Override // uu1.s
    public final void b(t<? super T> tVar) {
        io.reactivex.disposables.b bVarA = io.reactivex.disposables.c.a(Functions.b);
        tVar.onSubscribe(bVarA);
        if (bVarA.isDisposed()) {
            return;
        }
        try {
            List listA = PdpPreloadManager.a(this.a.a);
            io.reactivex.internal.functions.a.b(listA, "The callable returned a null value");
            if (bVarA.isDisposed()) {
                return;
            }
            tVar.onSuccess(listA);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            if (bVarA.isDisposed()) {
                bv1.a.b(th);
            } else {
                tVar.onError(th);
            }
        }
    }
}
