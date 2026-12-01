package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements kv1.l {
    public static final m a = new m();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Class cls = (Class) obj;
        kotlin.jvm.internal.i.c(cls);
        return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(cls);
    }
}
