package zv1;

import kotlin.reflect.jvm.internal.impl.load.java.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements kv1.a {
    public final k a;
    public final kotlin.reflect.jvm.internal.impl.descriptors.e b;

    public a(k kVar, kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
        this.a = kVar;
        this.b = eVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.a
    public final Object invoke() {
        rv1.g additionalAnnotations = this.b.getAnnotations();
        k kVar = this.a;
        kotlin.jvm.internal.i.f(kVar, "<this>");
        kotlin.jvm.internal.i.f(additionalAnnotations, "additionalAnnotations");
        d dVar = kVar.a;
        return dVar.q.b((w) kVar.c.getValue(), additionalAnnotations);
    }
}
