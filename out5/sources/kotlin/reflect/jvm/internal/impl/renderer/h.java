package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements kv1.l {
    public static final h a = new h();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        t withOptions = (t) obj;
        s sVar = m.a;
        kotlin.jvm.internal.i.f(withOptions, "$this$withOptions");
        withOptions.m();
        withOptions.j(EmptySet.INSTANCE);
        withOptions.l(a.b.a);
        withOptions.d();
        withOptions.c(ParameterNameRenderingPolicy.NONE);
        withOptions.a();
        withOptions.b();
        withOptions.h();
        withOptions.f();
        return kotlin.l.a;
    }
}
