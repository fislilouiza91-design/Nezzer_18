package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements kv1.a {
    public final c0 a;

    public b0(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        c0 c0Var = this.a;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = c0Var.k;
        return kotlin.collections.y.i0(oVar.a.e.h(c0Var.l, oVar.b));
    }
}
