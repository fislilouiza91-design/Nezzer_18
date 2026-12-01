package kotlin.reflect.jvm.internal.impl.renderer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kv1.l {
    public static final i a = new i();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        t withOptions = (t) obj;
        s sVar = m.a;
        kotlin.jvm.internal.i.f(withOptions, "$this$withOptions");
        withOptions.j(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        return kotlin.l.a;
    }
}
