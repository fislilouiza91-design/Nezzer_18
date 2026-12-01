package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,234:1\n1#2:235\n1#2:241\n1#2:246\n1#2:268\n1761#3,3:236\n295#3,2:242\n1625#3:244\n1869#3:245\n1870#3:247\n1626#3:248\n1761#3,3:249\n1803#3,3:252\n1803#3,3:255\n1617#3,9:258\n1869#3:267\n1870#3:269\n1626#3:270\n72#4,2:239\n384#5,7:271\n*S KotlinDebug\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n*L\n42#1:241\n83#1:246\n164#1:268\n30#1:236,3\n81#1:242,2\n83#1:244\n83#1:245\n83#1:247\n83#1:248\n90#1:249,3\n126#1:252,3\n138#1:255,3\n164#1:258,9\n164#1:267\n164#1:269\n164#1:270\n42#1:239,2\n229#1:271,7\n*E\n"})
public abstract class a<TAnnotation> {

    @NotNull
    public static final LinkedHashMap c;

    @NotNull
    public final JavaTypeEnhancementState a;

    @NotNull
    public final ConcurrentHashMap<Object, TAnnotation> b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String javaTarget = annotationQualifierApplicabilityType.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, annotationQualifierApplicabilityType);
            }
        }
        c = linkedHashMap;
    }

    public a(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        kotlin.jvm.internal.i.f(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.a = javaTypeEnhancementState;
        this.b = new ConcurrentHashMap<>();
    }

    @NotNull
    public abstract ArrayList a(@NotNull Object obj, boolean z);

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final w b(@Nullable w wVar, @NotNull rv1.g annotations) {
        boolean z;
        q qVar;
        ReportLevel reportLevelI;
        q qVar2;
        Object objC;
        Object next;
        Pair pair;
        boolean z2;
        int i;
        dw1.j jVarA;
        kotlin.jvm.internal.i.f(annotations, "annotations");
        JavaTypeEnhancementState javaTypeEnhancementState = this.a;
        if (!javaTypeEnhancementState.c) {
            ArrayList<q> arrayList = new ArrayList();
            Iterator<rv1.c> it = annotations.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                rv1.c next2 = it.next();
                q qVar3 = null;
                if (javaTypeEnhancementState.c || (qVar = (q) r.e.get(d(next2))) == null) {
                    qVar2 = null;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.c cVarD = d(next2);
                    if (cVarD == null || !r.c.containsKey(cVarD)) {
                        reportLevelI = i(next2);
                        if (reportLevelI == null) {
                            reportLevelI = javaTypeEnhancementState.a.a;
                        }
                    } else {
                        reportLevelI = javaTypeEnhancementState.b.invoke(cVarD);
                    }
                    if (reportLevelI == ReportLevel.IGNORE) {
                        reportLevelI = null;
                    }
                    if (reportLevelI == null) {
                        qVar2 = null;
                    } else {
                        dw1.j jVarA2 = dw1.j.a(qVar.a, null, reportLevelI.isWarning(), 1);
                        Collection<AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes = qVar.b;
                        kotlin.jvm.internal.i.f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                        qVar2 = new q(jVarA2, qualifierApplicabilityTypes, qVar.c);
                    }
                }
                if (qVar2 != null) {
                    qVar3 = qVar2;
                } else {
                    if (javaTypeEnhancementState.a.e || (objC = c(next2, b0.f)) == null) {
                        pair = null;
                    } else {
                        Iterator it2 = f(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (j(next) == null);
                        if (next == null) {
                            pair = null;
                        } else {
                            ArrayList arrayListA = a(objC, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = arrayListA.iterator();
                            while (it3.hasNext()) {
                                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = (AnnotationQualifierApplicabilityType) c.get((String) it3.next());
                                if (annotationQualifierApplicabilityType != null) {
                                    linkedHashSet.add(annotationQualifierApplicabilityType);
                                }
                            }
                            if (linkedHashSet.contains(AnnotationQualifierApplicabilityType.TYPE_USE)) {
                                Set setA = kotlin.collections.o.A(AnnotationQualifierApplicabilityType.values());
                                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                                kotlin.jvm.internal.i.f(setA, "<this>");
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet(kotlin.collections.h0.a(setA.size()));
                                boolean z3 = false;
                                for (Object obj : setA) {
                                    if (z3 || !kotlin.jvm.internal.i.a(obj, annotationQualifierApplicabilityType2)) {
                                        z2 = true;
                                    } else {
                                        z3 = true;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        linkedHashSet2.add(obj);
                                    }
                                }
                                linkedHashSet = o0.c(linkedHashSet2, linkedHashSet);
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair != null) {
                        Object extractNullability = pair.component1();
                        Set set = (Set) pair.component2();
                        ReportLevel reportLevelI2 = i(next2);
                        if (reportLevelI2 == null && (reportLevelI2 = i(extractNullability)) == null) {
                            reportLevelI2 = javaTypeEnhancementState.a.a;
                        }
                        if (!reportLevelI2.isIgnore()) {
                            kotlin.jvm.internal.i.f(extractNullability, "$this$extractNullability");
                            dw1.j jVarH = h(extractNullability, false);
                            if (jVarH != null) {
                                jVarA = jVarH;
                            } else {
                                Object objJ = j(extractNullability);
                                if (objJ != null) {
                                    ReportLevel reportLevelI3 = i(extractNullability);
                                    if (reportLevelI3 == null) {
                                        reportLevelI3 = javaTypeEnhancementState.a.a;
                                    }
                                    if (!reportLevelI3.isIgnore()) {
                                        dw1.j jVarH2 = h(objJ, false);
                                        if (jVarH2 != null) {
                                            i = 1;
                                            jVarA = dw1.j.a(jVarH2, null, reportLevelI3.isWarning(), 1);
                                        } else {
                                            i = 1;
                                            jVarA = null;
                                        }
                                    }
                                    if (jVarA != null) {
                                        qVar3 = new q(dw1.j.a(jVarA, null, reportLevelI2.isWarning(), i), set);
                                    }
                                }
                                jVarA = null;
                            }
                            i = 1;
                            if (jVarA != null) {
                                qVar3 = new q(dw1.j.a(jVarA, null, reportLevelI2.isWarning(), i), set);
                            }
                        }
                    }
                }
                if (qVar3 != null) {
                    arrayList.add(qVar3);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(AnnotationQualifierApplicabilityType.class);
                for (q qVar4 : arrayList) {
                    for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 : qVar4.b) {
                        enumMap.containsKey(annotationQualifierApplicabilityType3);
                        enumMap.put(annotationQualifierApplicabilityType3, qVar4);
                    }
                }
                EnumMap enumMap2 = wVar != null ? new EnumMap((EnumMap) wVar.a) : new EnumMap(AnnotationQualifierApplicabilityType.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType4 = (AnnotationQualifierApplicabilityType) entry.getKey();
                    q qVar5 = (q) entry.getValue();
                    if (qVar5 != null) {
                        enumMap2.put(annotationQualifierApplicabilityType4, qVar5);
                        z = true;
                    }
                }
                if (z) {
                    return new w(enumMap2);
                }
            }
        }
        return wVar;
    }

    public final TAnnotation c(TAnnotation tannotation, kotlin.reflect.jvm.internal.impl.name.c cVar) {
        for (TAnnotation tannotation2 : f(tannotation)) {
            if (kotlin.jvm.internal.i.a(d(tannotation2), cVar)) {
                return tannotation2;
            }
        }
        return null;
    }

    @Nullable
    public abstract kotlin.reflect.jvm.internal.impl.name.c d(@NotNull TAnnotation tannotation);

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.d e(@NotNull Object obj);

    @NotNull
    public abstract Iterable<TAnnotation> f(@NotNull TAnnotation tannotation);

    public final boolean g(TAnnotation tannotation, kotlin.reflect.jvm.internal.impl.name.c cVar) {
        Iterable<TAnnotation> iterableF = f(tannotation);
        if ((iterableF instanceof Collection) && ((Collection) iterableF).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableF.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.i.a(d(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    public final dw1.j h(TAnnotation tannotation, boolean z) {
        NullabilityQualifier nullabilityQualifier;
        kotlin.reflect.jvm.internal.impl.name.c cVarD = d(tannotation);
        if (cVarD == null) {
            return null;
        }
        ReportLevel reportLevelInvoke = this.a.b.invoke(cVarD);
        if (reportLevelInvoke.isIgnore()) {
            return null;
        }
        if (b0.k.contains(cVarD)) {
            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        } else if (b0.l.contains(cVarD)) {
            nullabilityQualifier = NullabilityQualifier.NULLABLE;
        } else if (b0.m.contains(cVarD)) {
            nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
        } else {
            if (!cVarD.equals(b0.g)) {
                return null;
            }
            String str = (String) kotlin.collections.y.H(a(tannotation, false));
            if (str != null) {
                switch (str) {
                    case "MAYBE":
                    case "NEVER":
                        if (!str.equals("MAYBE")) {
                            return null;
                        }
                        nullabilityQualifier = NullabilityQualifier.NULLABLE;
                        break;
                    case "UNKNOWN":
                        nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                        break;
                    case "ALWAYS":
                        if (!str.equals("ALWAYS")) {
                            return null;
                        }
                        nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                        break;
                    default:
                        return null;
                }
            } else {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
        }
        return new dw1.j(nullabilityQualifier, reportLevelInvoke.isWarning() || z);
    }

    public final ReportLevel i(TAnnotation tannotation) {
        String str;
        JavaTypeEnhancementState javaTypeEnhancementState = this.a;
        ReportLevel reportLevel = javaTypeEnhancementState.a.c.get(d(tannotation));
        if (reportLevel != null) {
            return reportLevel;
        }
        TAnnotation tannotationC = c(tannotation, b0.q);
        if (tannotationC == null || (str = (String) kotlin.collections.y.H(a(tannotationC, false))) == null) {
            return null;
        }
        ReportLevel reportLevel2 = javaTypeEnhancementState.a.b;
        if (reportLevel2 != null) {
            return reportLevel2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return ReportLevel.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return ReportLevel.WARN;
        }
        return null;
    }

    @Nullable
    public final TAnnotation j(@NotNull TAnnotation annotation) {
        TAnnotation tannotationJ;
        kotlin.jvm.internal.i.f(annotation, "annotation");
        if (!this.a.a.e) {
            if (kotlin.collections.y.A(b0.j, d(annotation)) || g(annotation, b0.d)) {
                return annotation;
            }
            if (g(annotation, b0.e)) {
                ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.b;
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarE = e(annotation);
                TAnnotation tannotation = concurrentHashMap.get(dVarE);
                if (tannotation != null) {
                    return tannotation;
                }
                Iterator<TAnnotation> it = f(annotation).iterator();
                do {
                    if (!it.hasNext()) {
                        tannotationJ = null;
                        break;
                    }
                    tannotationJ = j(it.next());
                } while (tannotationJ == null);
                if (tannotationJ != null) {
                    TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(dVarE, tannotationJ);
                    return tannotationPutIfAbsent == null ? tannotationJ : tannotationPutIfAbsent;
                }
            }
        }
        return null;
    }
}
