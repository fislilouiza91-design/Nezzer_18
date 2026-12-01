package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 implements kv1.l {
    public static final b1 a = new b1();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        i it = (i) obj;
        kotlin.jvm.internal.i.f(it, "it");
        List<z0> typeParameters = ((a) it).getTypeParameters();
        kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
        return kotlin.collections.y.y(typeParameters);
    }
}
