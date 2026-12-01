package kotlin.reflect.jvm.internal.impl.renderer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kv1.l {
    public static final c a = new c();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        t withOptions = (t) obj;
        s sVar = m.a;
        kotlin.jvm.internal.i.f(withOptions, "$this$withOptions");
        withOptions.e(RenderingFormat.HTML);
        withOptions.j(DescriptorRendererModifier.ALL);
        return kotlin.l.a;
    }
}
