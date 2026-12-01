package kotlin.reflect.jvm.internal.impl.renderer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements kv1.l {
    public static final k a = new k();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        t withOptions = (t) obj;
        s sVar = m.a;
        kotlin.jvm.internal.i.f(withOptions, "$this$withOptions");
        withOptions.l(a.b.a);
        withOptions.c(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return kotlin.l.a;
    }
}
