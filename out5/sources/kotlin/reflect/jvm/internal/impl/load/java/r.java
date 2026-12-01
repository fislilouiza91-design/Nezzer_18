package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r {

    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> a;

    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> b;

    @NotNull
    public static final Object c;

    @NotNull
    public static final Object d;

    @NotNull
    public static final LinkedHashMap e;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List<AnnotationQualifierApplicabilityType> listG = kotlin.collections.r.g(AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, annotationQualifierApplicabilityType, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        a = listG;
        List<AnnotationQualifierApplicabilityType> listB = kotlin.collections.q.b(annotationQualifierApplicabilityType);
        b = listB;
        kotlin.reflect.jvm.internal.impl.name.c cVar = b0.a;
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        List<AnnotationQualifierApplicabilityType> list = listG;
        Map mapI = kotlin.collections.i0.i(new Pair(cVar, new q(new dw1.j(nullabilityQualifier, false), list, false)), new Pair(b0.b, new q(new dw1.j(nullabilityQualifier, false), list, false)), new Pair(b0.c, new q(new dw1.j(NullabilityQualifier.FORCE_FLEXIBILITY, false), list)));
        c = mapI;
        List<AnnotationQualifierApplicabilityType> list2 = listB;
        Map mapI2 = kotlin.collections.i0.i(new Pair(b0.h, new q(new dw1.j(nullabilityQualifier, false), list2)), new Pair(b0.i, new q(new dw1.j(NullabilityQualifier.NULLABLE, false), list2)));
        d = mapI2;
        e = kotlin.collections.i0.m(mapI, mapI2);
    }
}
