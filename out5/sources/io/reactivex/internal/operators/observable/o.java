package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o<K, T> extends uu1.l<Object> {
    public final Object a;
    public final ObservableGroupBy$State<T, K> b;

    public o() {
        throw null;
    }

    public o(K k, ObservableGroupBy$State<T, K> observableGroupBy$State) {
        this.a = k;
        this.b = observableGroupBy$State;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.b.subscribe(qVar);
    }
}
