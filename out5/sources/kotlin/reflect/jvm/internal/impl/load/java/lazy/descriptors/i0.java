package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 implements kv1.l {
    public static final i0 a = new i0();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        cw1.p it = (cw1.p) obj;
        int i = o0.p;
        kotlin.jvm.internal.i.f(it, "it");
        return Boolean.valueOf(it.isStatic());
    }
}
