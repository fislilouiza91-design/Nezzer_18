package kotlin.reflect.jvm.internal.impl.load.kotlin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 implements kv1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f58651a = new c0();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.i.f(it, "it");
        return it.length() > 1 ? androidx.room.j.c(';', "L", it) : it;
    }
}
