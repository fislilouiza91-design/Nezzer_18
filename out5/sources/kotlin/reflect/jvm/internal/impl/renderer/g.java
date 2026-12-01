package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements kv1.l {
    public static final g a = new g();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        t withOptions = (t) obj;
        s sVar = m.a;
        kotlin.jvm.internal.i.f(withOptions, "$this$withOptions");
        withOptions.j(EmptySet.INSTANCE);
        withOptions.l(a.b.a);
        withOptions.c(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return kotlin.l.a;
    }
}
