package kotlin.reflect.jvm.internal.impl.load.kotlin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.p {
    public static final b a = new b();

    @Override // kv1.p
    public final Object invoke(Object obj, Object obj2) {
        h loadConstantFromProperty = (h) obj;
        y it = (y) obj2;
        kotlin.jvm.internal.i.f(loadConstantFromProperty, "$this$loadConstantFromProperty");
        kotlin.jvm.internal.i.f(it, "it");
        return loadConstantFromProperty.c.get(it);
    }
}
