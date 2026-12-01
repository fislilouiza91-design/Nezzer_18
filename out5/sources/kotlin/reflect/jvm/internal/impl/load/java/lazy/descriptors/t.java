package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.t0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t implements kv1.l {
    public final t0 a;
    public final v b;

    public t(t0 t0Var, v vVar) {
        this.a = t0Var;
        this.b = vVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.name.f accessorName = (kotlin.reflect.jvm.internal.impl.name.f) obj;
        kotlin.jvm.internal.i.f(accessorName, "accessorName");
        t0 t0Var = this.a;
        if (kotlin.jvm.internal.i.a(t0Var.getName(), accessorName)) {
            return kotlin.collections.q.b(t0Var);
        }
        v vVar = this.b;
        return kotlin.collections.y.V(vVar.N(accessorName), vVar.O(accessorName));
    }
}
