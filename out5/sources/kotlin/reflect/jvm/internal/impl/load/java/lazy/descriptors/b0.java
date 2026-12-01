package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements kv1.a {
    public final h0 a;
    public final cw1.n b;
    public final Ref$ObjectRef c;

    public b0(h0 h0Var, cw1.n nVar, Ref$ObjectRef ref$ObjectRef) {
        this.a = h0Var;
        this.b = nVar;
        this.c = ref$ObjectRef;
    }

    @Override // kv1.a
    public final Object invoke() {
        zv1.d dVar = this.a.b.a;
        kotlin.reflect.jvm.internal.impl.descriptors.n0 descriptor = (kotlin.reflect.jvm.internal.impl.descriptors.n0) this.c.element;
        dVar.h.getClass();
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        return null;
    }
}
