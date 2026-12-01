package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v2 implements kv1.l {
    public static final v2 a = new v2();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.renderer.s sVar = w2.a;
        kotlin.reflect.jvm.internal.impl.types.e0 type = ((kotlin.reflect.jvm.internal.impl.descriptors.f1) obj).getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return w2.d(type);
    }
}
