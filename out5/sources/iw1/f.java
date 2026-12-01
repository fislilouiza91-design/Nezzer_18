package iw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements kv1.p {
    public final kotlin.reflect.jvm.internal.impl.descriptors.a a;
    public final kotlin.reflect.jvm.internal.impl.descriptors.a b;

    public f(kotlin.reflect.jvm.internal.impl.descriptors.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    @Override // kv1.p
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(kotlin.jvm.internal.i.a((kotlin.reflect.jvm.internal.impl.descriptors.i) obj, this.a) && kotlin.jvm.internal.i.a((kotlin.reflect.jvm.internal.impl.descriptors.i) obj2, this.b));
    }
}
