package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.l {
    public static final b a = new b();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Class it = (Class) obj;
        h hVar = g.a;
        kotlin.jvm.internal.i.f(it, "it");
        return new KClassImpl(it);
    }
}
