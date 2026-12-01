package io.reactivex.internal.operators.observable;

import io.reactivex.internal.functions.Functions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h<T> extends a<T, T> {
    public final yu1.g<? super io.reactivex.disposables.b> b;
    public final Functions.b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(uu1.l lVar, yu1.g gVar) {
        super(lVar);
        Functions.b bVar = Functions.c;
        this.b = gVar;
        this.c = bVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(new io.reactivex.internal.observers.c(qVar, this.b, this.c));
    }
}
