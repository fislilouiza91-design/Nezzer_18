package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kv1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f58376a = new n();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        if (!kotlin.reflect.jvm.internal.impl.name.f.j(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return kotlin.reflect.jvm.internal.impl.name.f.i(simpleName);
        }
        return null;
    }
}
