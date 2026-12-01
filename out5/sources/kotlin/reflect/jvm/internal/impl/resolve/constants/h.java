package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements kv1.l {
    public final PrimitiveType a;

    public h(PrimitiveType primitiveType) {
        this.a = primitiveType;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.descriptors.z it = (kotlin.reflect.jvm.internal.impl.descriptors.z) obj;
        kotlin.jvm.internal.i.f(it, "it");
        return it.j().q(this.a);
    }
}
