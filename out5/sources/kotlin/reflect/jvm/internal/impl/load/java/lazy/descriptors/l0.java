package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0 implements xw1.b.c {
    public static final l0 a = new l0();

    @Override // xw1.b.c
    public final Iterable a(Object obj) {
        int i = o0.p;
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = ((kotlin.reflect.jvm.internal.impl.descriptors.d) obj).g().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        return new kotlin.sequences.u(kotlin.sequences.v.k(kotlin.collections.y.y(supertypes), m0.a));
    }
}
