package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<K, T> extends xu1.a<K, T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f56133d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FlowableGroupBy$State<T, K> f56134c;

    public g(K k12, FlowableGroupBy$State<T, K> flowableGroupBy$State) {
        super(k12);
        this.f56134c = flowableGroupBy$State;
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        this.f56134c.subscribe(gVar);
    }
}
