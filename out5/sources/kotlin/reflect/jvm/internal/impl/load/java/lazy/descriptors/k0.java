package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k0 implements kv1.l {
    public final kotlin.reflect.jvm.internal.impl.name.f a;

    public k0(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        this.a = fVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        nw1.j it = (nw1.j) obj;
        kotlin.jvm.internal.i.f(it, "it");
        return it.b(this.a, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
    }
}
