package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y2 implements kv1.l {
    public static final y2 a = new y2();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Class cls = (Class) obj;
        kotlin.jvm.internal.i.c(cls);
        return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(cls);
    }
}
