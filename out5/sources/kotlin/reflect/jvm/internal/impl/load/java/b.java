package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AnnotationTypeQualifierResolver\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n77#2:58\n97#2,5:59\n1374#3:64\n1460#3,5:65\n*S KotlinDebug\n*F\n+ 1 AnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AnnotationTypeQualifierResolver\n*L\n43#1:58\n43#1:59,5\n52#1:64\n52#1:65,5\n*E\n"})
public final class b extends a<rv1.c> {
    public static List k(kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar) {
        if (!(gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b)) {
            return gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.k ? kotlin.collections.q.b(((kotlin.reflect.jvm.internal.impl.resolve.constants.k) gVar).c.d()) : EmptyList.INSTANCE;
        }
        Iterable iterable = (Iterable) ((kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar).a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            kotlin.collections.v.q(arrayList, k((kotlin.reflect.jvm.internal.impl.resolve.constants.g) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.a
    public final ArrayList a(Object obj, boolean z) {
        rv1.c cVar = (rv1.c) obj;
        kotlin.jvm.internal.i.f(cVar, "<this>");
        Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> mapA = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> entry : mapA.entrySet()) {
            kotlin.collections.v.q(arrayList, (!z || kotlin.jvm.internal.i.a(entry.getKey(), a0.b)) ? k(entry.getValue()) : EmptyList.INSTANCE);
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.a
    public final kotlin.reflect.jvm.internal.impl.name.c d(rv1.c cVar) {
        rv1.c cVar2 = cVar;
        kotlin.jvm.internal.i.f(cVar2, "<this>");
        return cVar2.c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.a
    public final kotlin.reflect.jvm.internal.impl.descriptors.d e(Object obj) {
        rv1.c cVar = (rv1.c) obj;
        kotlin.jvm.internal.i.f(cVar, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = DescriptorUtilsKt.d(cVar);
        kotlin.jvm.internal.i.c(dVarD);
        return dVarD;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.a
    public final Iterable<rv1.c> f(rv1.c cVar) {
        rv1.g annotations;
        rv1.c cVar2 = cVar;
        kotlin.jvm.internal.i.f(cVar2, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = DescriptorUtilsKt.d(cVar2);
        return (dVarD == null || (annotations = dVarD.getAnnotations()) == null) ? EmptyList.INSTANCE : annotations;
    }
}
