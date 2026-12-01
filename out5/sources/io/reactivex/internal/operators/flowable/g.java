package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<K, T> extends xu1.a<K, T> {
    public static final /* synthetic */ int d = 0;
    public final FlowableGroupBy$State<T, K> c;

    public g(K k, FlowableGroupBy$State<T, K> flowableGroupBy$State) {
        super(k);
        this.c = flowableGroupBy$State;
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        this.c.subscribe(gVar);
    }
}
