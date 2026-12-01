package kotlin.reflect.jvm.internal.impl.load.kotlin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kv1.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f58650a = new c();

    @Override // kv1.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo0invoke(Object obj, Object obj2) {
        h loadConstantFromProperty = (h) obj;
        y it = (y) obj2;
        kotlin.jvm.internal.i.f(loadConstantFromProperty, "$this$loadConstantFromProperty");
        kotlin.jvm.internal.i.f(it, "it");
        return loadConstantFromProperty.f58676b.get(it);
    }
}
