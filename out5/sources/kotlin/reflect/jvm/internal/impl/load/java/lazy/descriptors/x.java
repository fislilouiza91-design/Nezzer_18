package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements kv1.a {
    public final zv1.k a;
    public final z b;

    public x(z zVar, zv1.k kVar) {
        this.a = kVar;
        this.b = zVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        zv1.d dVar = this.a.a;
        kotlin.reflect.jvm.internal.impl.name.c packageFqName = this.b.o.e;
        dVar.b.getClass();
        kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
        return null;
    }
}
