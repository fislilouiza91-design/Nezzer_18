package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements kv1.a {
    public final zv1.k a;
    public final v b;

    public p(v vVar, zv1.k kVar) {
        this.a = kVar;
        this.b = vVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        zv1.k kVar = this.a;
        zv1.d dVar = kVar.a;
        return kotlin.collections.y.m0(dVar.x.h(this.b.n, kVar));
    }
}
