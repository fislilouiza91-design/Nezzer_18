package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements kv1.l {
    public final c0 a;

    public b0(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.name.c fqName = (kotlin.reflect.jvm.internal.impl.name.c) obj;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return new tv1.q(this.a.b, fqName);
    }
}
