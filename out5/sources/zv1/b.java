package zv1;

import kotlin.reflect.jvm.internal.impl.load.java.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.a {
    public final k a;
    public final rv1.g b;

    public b(k kVar, rv1.g gVar) {
        this.a = kVar;
        this.b = gVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.a
    public final Object invoke() {
        k kVar = this.a;
        kotlin.jvm.internal.i.f(kVar, "<this>");
        rv1.g additionalAnnotations = this.b;
        kotlin.jvm.internal.i.f(additionalAnnotations, "additionalAnnotations");
        d dVar = kVar.a;
        return dVar.q.b((w) kVar.c.getValue(), additionalAnnotations);
    }
}
