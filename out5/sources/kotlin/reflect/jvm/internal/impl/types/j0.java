package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j0 implements kv1.a {
    public final kotlin.reflect.jvm.internal.impl.types.checker.f a;
    public final k0 b;

    public j0(kotlin.reflect.jvm.internal.impl.types.checker.f fVar, k0 k0Var) {
        this.a = fVar;
        this.b = k0Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        return this.a.a(this.b.c.invoke());
    }
}
