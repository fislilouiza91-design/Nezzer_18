package iw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements kv1.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.a f56660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.a f56661b;

    public f(kotlin.reflect.jvm.internal.impl.descriptors.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        this.f56660a = aVar;
        this.f56661b = aVar2;
    }

    @Override // kv1.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo0invoke(Object obj, Object obj2) {
        return Boolean.valueOf(kotlin.jvm.internal.i.a((kotlin.reflect.jvm.internal.impl.descriptors.i) obj, this.f56660a) && kotlin.jvm.internal.i.a((kotlin.reflect.jvm.internal.impl.descriptors.i) obj2, this.f56661b));
    }
}
