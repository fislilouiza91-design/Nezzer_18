package yv1;

import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.reflect.jvm.internal.impl.load.java.a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f a = kotlin.reflect.jvm.internal.impl.name.f.i("message");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f b = kotlin.reflect.jvm.internal.impl.name.f.i("allowedTargets");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f c = kotlin.reflect.jvm.internal.impl.name.f.i("value");

    @NotNull
    public static final Object d = i0.i(new Pair(qv1.n.a.t, a0.c), new Pair(qv1.n.a.w, a0.d), new Pair(qv1.n.a.x, a0.f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public static kotlin.reflect.jvm.internal.impl.load.java.descriptors.f a(@NotNull kotlin.reflect.jvm.internal.impl.name.c kotlinName, @NotNull cw1.d annotationOwner, @NotNull zv1.k c2) {
        cw1.a aVarI;
        kotlin.jvm.internal.i.f(kotlinName, "kotlinName");
        kotlin.jvm.internal.i.f(annotationOwner, "annotationOwner");
        kotlin.jvm.internal.i.f(c2, "c");
        if (kotlinName.equals(qv1.n.a.m)) {
            kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION = a0.e;
            kotlin.jvm.internal.i.e(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            cw1.a aVarI2 = annotationOwner.i(DEPRECATED_ANNOTATION);
            if (aVarI2 != null) {
                return new i(aVarI2, c2);
            }
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) d.get(kotlinName);
        if (cVar == null || (aVarI = annotationOwner.i(cVar)) == null) {
            return null;
        }
        return b(aVarI, c2, false);
    }

    @Nullable
    public static kotlin.reflect.jvm.internal.impl.load.java.descriptors.f b(@NotNull cw1.a annotation, @NotNull zv1.k c2, boolean z) {
        kotlin.jvm.internal.i.f(annotation, "annotation");
        kotlin.jvm.internal.i.f(c2, "c");
        kotlin.reflect.jvm.internal.impl.name.b bVarD = annotation.d();
        kotlin.reflect.jvm.internal.impl.name.c TARGET_ANNOTATION = a0.c;
        kotlin.jvm.internal.i.e(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (bVarD.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(TARGET_ANNOTATION))) {
            return new m(annotation, c2);
        }
        kotlin.reflect.jvm.internal.impl.name.c RETENTION_ANNOTATION = a0.d;
        kotlin.jvm.internal.i.e(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (bVarD.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(RETENTION_ANNOTATION))) {
            return new l(annotation, c2);
        }
        kotlin.reflect.jvm.internal.impl.name.c DOCUMENTED_ANNOTATION = a0.f;
        kotlin.jvm.internal.i.e(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (bVarD.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(DOCUMENTED_ANNOTATION))) {
            return new d(c2, annotation, qv1.n.a.x);
        }
        kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION = a0.e;
        kotlin.jvm.internal.i.e(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (bVarD.equals(kotlin.reflect.jvm.internal.impl.name.b.a.b(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.i(annotation, c2, z);
    }
}
