package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T, R> extends uu1.e<R> {
    public final uu1.e<T> b;

    public a(uu1.e<T> eVar) {
        io.reactivex.internal.functions.a.b(eVar, "source is null");
        this.b = eVar;
    }
}
