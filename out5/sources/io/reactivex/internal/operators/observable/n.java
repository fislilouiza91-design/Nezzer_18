package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n<T> extends uu1.l<T> {
    public final uu1.o<T> a;

    public n(uu1.o<T> oVar) {
        this.a = oVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(qVar);
    }
}
