package dw1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1563#2:297\n1634#2,3:298\n1563#2:301\n1634#2,3:302\n1563#2:306\n1634#2,3:307\n1761#2,3:310\n1761#2,3:313\n1573#2:316\n1604#2,4:317\n1563#2:321\n1634#2,3:322\n1563#2:325\n1634#2,3:326\n1#3:305\n*S KotlinDebug\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n*L\n55#1:297\n55#1:298,3\n66#1:301\n66#1:302,3\n123#1:306\n123#1:307,3\n144#1:310,3\n150#1:313,3\n156#1:316\n156#1:317,4\n170#1:321\n170#1:322,3\n220#1:325\n220#1:326,3\n*E\n"})
public final class j1 {
    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:111:0x0200  */
    /* JADX WARN: Code duplicated, block: B:116:0x0215  */
    /* JADX WARN: Code duplicated, block: B:120:0x0221  */
    /* JADX WARN: Code duplicated, block: B:122:0x022a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0232  */
    /* JADX WARN: Code duplicated, block: B:129:0x0238  */
    /* JADX WARN: Code duplicated, block: B:130:0x0241  */
    /* JADX WARN: Code duplicated, block: B:132:0x0244  */
    /* JADX WARN: Code duplicated, block: B:133:0x0249  */
    /* JADX WARN: Code duplicated, block: B:136:0x024d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0257  */
    /* JADX WARN: Code duplicated, block: B:139:0x025a  */
    /* JADX WARN: Code duplicated, block: B:141:0x025d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0260  */
    /* JADX WARN: Code duplicated, block: B:151:0x0271  */
    /* JADX WARN: Code duplicated, block: B:158:0x0288  */
    /* JADX WARN: Code duplicated, block: B:161:0x028c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x028f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0298 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x029a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x029d  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:178:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:184:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:336:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0185  */
    /* JADX WARN: Code duplicated, block: B:82:0x019d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v26, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r1v11, types: [kotlin.reflect.jvm.internal.impl.load.java.b] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [kotlin.reflect.jvm.internal.impl.load.java.q] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier] */
    public final kotlin.reflect.jvm.internal.impl.types.e0 a(l1 l1Var, kotlin.reflect.jvm.internal.impl.types.e0 e0Var, List<? extends kotlin.reflect.jvm.internal.impl.types.e0> list, m1 m1Var, boolean z) {
        int size;
        boolean z2;
        rw1.d dVar;
        Iterable annotations;
        Iterable annotations2;
        kotlin.reflect.jvm.internal.impl.descriptors.z0 z0VarQ;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType;
        boolean z3;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2;
        boolean z4;
        Iterable annotations3;
        Iterator it;
        MutabilityQualifier mutabilityQualifier;
        ?? r1;
        int i;
        kotlin.reflect.jvm.internal.impl.load.java.b bVarE;
        a aVar;
        Iterator it2;
        ArrayList arrayList;
        j jVar;
        ArrayList arrayList2;
        zv1.k kVar;
        j jVar2;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3;
        kotlin.reflect.jvm.internal.impl.load.java.w wVar;
        ?? r2;
        j jVarB;
        j jVarA;
        Object obj;
        boolean z5;
        j jVarB2;
        ?? r4;
        boolean z6;
        h hVar;
        NullabilityQualifier nullabilityQualifier;
        boolean z7;
        NullabilityQualifier nullabilityQualifier2;
        NullabilityQualifier nullabilityQualifier3;
        kotlin.reflect.jvm.internal.impl.load.java.q qVar;
        NullabilityQualifier nullabilityQualifier4;
        NullabilityQualifier nullabilityQualifier5;
        boolean z8;
        Object next;
        j jVarH;
        rv1.c cVarJ;
        ReportLevel reportLevelI;
        a aVar2;
        j jVarH2;
        j jVarA2;
        kotlin.reflect.jvm.internal.impl.name.c cVarD;
        MutabilityQualifier mutabilityQualifier2;
        kotlin.reflect.jvm.internal.impl.types.e1 e1VarI;
        NullabilityQualifier nullabilityQualifier6;
        boolean z9;
        Object hVar2;
        rw1.d dVar2;
        ?? C;
        TypeVariance typeVarianceA;
        List<? extends kotlin.reflect.jvm.internal.impl.types.e0> overrides = list;
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.jvm.internal.i.f(overrides, "overrides");
        ArrayList arrayListD = l1Var.d(e0Var);
        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(overrides));
        Iterator it3 = overrides.iterator();
        while (it3.hasNext()) {
            arrayList3.add(l1Var.d((rw1.d) it3.next()));
        }
        zv1.k kVar2 = l1Var.c;
        boolean z10 = l1Var.b;
        if (!z10 || ((overrides instanceof Collection) && overrides.isEmpty())) {
            size = arrayListD.size();
            break;
        }
        Iterator it4 = overrides.iterator();
        while (true) {
            if (!it4.hasNext()) {
                size = arrayListD.size();
                break;
            }
            rw1.d other = (rw1.d) it4.next();
            kotlin.jvm.internal.i.f(other, "other");
            if (!kVar2.a.u.c(e0Var, (kotlin.reflect.jvm.internal.impl.types.e0) other)) {
                size = 1;
                break;
            }
        }
        h[] hVarArr = new h[size];
        int i2 = 0;
        while (i2 < size) {
            d.a aVar3 = (d.a) arrayListD.get(i2);
            rw1.d dVar3 = aVar3.a;
            kotlin.reflect.jvm.internal.impl.types.checker.p pVar = kotlin.reflect.jvm.internal.impl.types.checker.p.a;
            kotlin.reflect.jvm.internal.impl.descriptors.j jVar3 = l1Var.a;
            rw1.j jVar4 = aVar3.c;
            if (dVar3 != null) {
                if (jVar4 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dVar = aVar3.a;
                if (dVar != null) {
                    annotations = ((kotlin.reflect.jvm.internal.impl.types.e0) dVar).getAnnotations();
                } else {
                    annotations = EmptyList.INSTANCE;
                }
                annotations2 = annotations;
                if (dVar != null || (e1VarI = pVar.i(dVar)) == null) {
                    z0VarQ = null;
                } else {
                    z0VarQ = kotlin.reflect.jvm.internal.impl.types.checker.b.a.q(e1VarI);
                }
                annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                z3 = z2;
                annotationQualifierApplicabilityType2 = l1Var.d;
                if (annotationQualifierApplicabilityType2 == annotationQualifierApplicabilityType) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3) {
                    if (!z4) {
                        kVar2.a.t.getClass();
                    }
                    if (jVar3 != null || (annotations3 = jVar3.getAnnotations()) == null) {
                        annotations3 = EmptyList.INSTANCE;
                    }
                    annotations2 = kotlin.collections.y.T(annotations3, annotations2);
                }
                kotlin.reflect.jvm.internal.impl.load.java.b bVarE2 = l1Var.e();
                bVarE2.getClass();
                kotlin.jvm.internal.i.f(annotations2, "annotations");
                it = annotations2.iterator();
                mutabilityQualifier = null;
                r1 = bVarE2;
                while (true) {
                    if (it.hasNext()) {
                        i = size;
                        break;
                    }
                    i = size;
                    cVarD = r1.d(it.next());
                    ?? r23 = r1;
                    if (kotlin.collections.y.A(kotlin.reflect.jvm.internal.impl.load.java.b0.n, cVarD)) {
                        mutabilityQualifier2 = MutabilityQualifier.READ_ONLY;
                    } else {
                        if (kotlin.collections.y.A(kotlin.reflect.jvm.internal.impl.load.java.b0.o, cVarD)) {
                            mutabilityQualifier2 = MutabilityQualifier.MUTABLE;
                        } else {
                            continue;
                        }
                        size = i;
                        r1 = r23;
                    }
                    if (mutabilityQualifier == null && mutabilityQualifier != mutabilityQualifier2) {
                        mutabilityQualifier = null;
                        break;
                    }
                    mutabilityQualifier = mutabilityQualifier2;
                    size = i;
                    r1 = r23;
                }
                bVarE = l1Var.e();
                aVar = new a(l1Var, aVar3);
                bVarE.getClass();
                it2 = annotations2.iterator();
                arrayList = arrayListD;
                jVar = null;
                while (true) {
                    if (it2.hasNext()) {
                        arrayList2 = arrayList3;
                        kVar = kVar2;
                        jVar2 = null;
                        break;
                    }
                    arrayList2 = arrayList3;
                    next = it2.next();
                    kVar = kVar2;
                    jVarH = bVarE.h(next, ((Boolean) aVar.invoke(next)).booleanValue());
                    if (jVarH != null) {
                        bVarE = bVarE;
                        aVar2 = aVar;
                        jVarA2 = jVarH;
                        jVar2 = null;
                    } else {
                        cVarJ = bVarE.j(next);
                        if (cVarJ != null) {
                            reportLevelI = bVarE.i(next);
                            if (reportLevelI == null) {
                                reportLevelI = bVarE.a.a.a;
                            }
                            if (reportLevelI.isIgnore()) {
                                aVar2 = aVar;
                            } else {
                                aVar2 = aVar;
                                jVarH2 = bVarE.h(cVarJ, ((Boolean) aVar.invoke(cVarJ)).booleanValue());
                                if (jVarH2 != null) {
                                    bVarE = bVarE;
                                    jVar2 = null;
                                    jVarA2 = j.a(jVarH2, null, reportLevelI.isWarning(), 1);
                                }
                            }
                            jVar2 = null;
                            jVarA2 = null;
                        } else {
                            aVar2 = aVar;
                            jVar2 = null;
                            jVarA2 = null;
                        }
                    }
                    if (jVar != null) {
                        jVar = jVarA2;
                    } else if (jVarA2 != null && !jVarA2.equals(jVar)) {
                        boolean z11 = jVar.b;
                        boolean z12 = jVarA2.b;
                        if (!z12 || z11) {
                            if (z12 || !z11) {
                                jVar = jVar2;
                                break;
                            }
                            jVar = jVarA2;
                        }
                    }
                    bVarE = bVarE;
                    arrayList3 = arrayList2;
                    kVar2 = kVar;
                    aVar = aVar2;
                }
                if (jVar != null) {
                    nullabilityQualifier4 = NullabilityQualifier.NOT_NULL;
                    nullabilityQualifier5 = jVar.a;
                    if (nullabilityQualifier5 == nullabilityQualifier4 || z0VarQ == null) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    hVar = new h(nullabilityQualifier5, mutabilityQualifier, z8, jVar.b);
                } else {
                    if (!z3 || z4) {
                        annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType2;
                    } else {
                        annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.TYPE_USE;
                    }
                    wVar = aVar3.b;
                    if (wVar != null) {
                        qVar = wVar.a.get(annotationQualifierApplicabilityType3);
                    } else {
                        r2 = jVar2;
                    }
                    if (z0VarQ != null) {
                        r2 = qVar;
                        jVarB = l1Var.b(z0VarQ);
                    } else {
                        r2 = qVar;
                        jVarB = jVar2;
                    }
                    if (jVarB != null) {
                        jVarA = j.a(jVarB, NullabilityQualifier.NOT_NULL, false, 2);
                    } else if (r2 != 0) {
                        jVarA = r2.a;
                    } else {
                        jVarA = jVar2;
                    }
                    if (jVarB != null) {
                        obj = jVarB.a;
                    } else {
                        obj = jVar2;
                    }
                    if (obj == NullabilityQualifier.NOT_NULL && (z0VarQ == null || r2 == 0 || !r2.c)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (jVar4 != null || (jVarB2 = l1Var.b(jVar4)) == null) {
                        jVarB2 = jVar2;
                    } else if (jVarB2.a == NullabilityQualifier.NULLABLE) {
                        jVarB2 = j.a(jVarB2, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2);
                    }
                    if (jVarB2 != null) {
                        if (jVarA == null) {
                            jVarA = jVarB2;
                        } else {
                            boolean z13 = jVarA.b;
                            z7 = jVarB2.b;
                            if (z7 || z13) {
                                if (z7 && z13) {
                                    jVarA = jVarB2;
                                } else {
                                    nullabilityQualifier2 = jVarB2.a;
                                    nullabilityQualifier3 = jVarA.a;
                                    if (nullabilityQualifier2.compareTo(nullabilityQualifier3) >= 0 && nullabilityQualifier2.compareTo(nullabilityQualifier3) > 0) {
                                        jVarA = jVarB2;
                                    }
                                }
                            }
                        }
                    }
                    if (jVarA != null) {
                        nullabilityQualifier = jVarA.a;
                    } else {
                        r4 = jVar2;
                    }
                    if (jVarA == null && jVarA.b) {
                        r4 = nullabilityQualifier;
                        z6 = true;
                    } else {
                        r4 = nullabilityQualifier;
                        r4 = nullabilityQualifier;
                        z6 = false;
                    }
                    hVar = new h(r4, mutabilityQualifier, z5, z6);
                }
            } else {
                if (jVar4 == null) {
                    typeVarianceA = null;
                } else {
                    if (!(jVar4 instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) {
                        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb.append(jVar4);
                        sb.append(", ");
                        throw new IllegalArgumentException(aa0.w0.a(kotlin.jvm.internal.l.a, jVar4.getClass(), sb).toString());
                    }
                    Variance varianceI = ((kotlin.reflect.jvm.internal.impl.descriptors.z0) jVar4).i();
                    kotlin.jvm.internal.i.e(varianceI, "getVariance(...)");
                    typeVarianceA = rw1.l.a(varianceI);
                }
                if (typeVarianceA == TypeVariance.IN) {
                    hVar = h.e;
                    i = size;
                    arrayList = arrayListD;
                    arrayList2 = arrayList3;
                    kVar = kVar2;
                    jVar2 = null;
                } else {
                    if (jVar4 == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dVar = aVar3.a;
                    if (dVar != null) {
                        annotations = ((kotlin.reflect.jvm.internal.impl.types.e0) dVar).getAnnotations();
                    } else {
                        annotations = EmptyList.INSTANCE;
                    }
                    annotations2 = annotations;
                    if (dVar != null) {
                        z0VarQ = null;
                    } else {
                        z0VarQ = null;
                    }
                    annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                    z3 = z2;
                    annotationQualifierApplicabilityType2 = l1Var.d;
                    if (annotationQualifierApplicabilityType2 == annotationQualifierApplicabilityType) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                        if (!z4) {
                            kVar2.a.t.getClass();
                        }
                        if (jVar3 != null) {
                            annotations3 = EmptyList.INSTANCE;
                        } else {
                            annotations3 = EmptyList.INSTANCE;
                        }
                        annotations2 = kotlin.collections.y.T(annotations3, annotations2);
                    }
                    kotlin.reflect.jvm.internal.impl.load.java.b bVarE3 = l1Var.e();
                    bVarE3.getClass();
                    kotlin.jvm.internal.i.f(annotations2, "annotations");
                    it = annotations2.iterator();
                    mutabilityQualifier = null;
                    r1 = bVarE3;
                    while (true) {
                        if (it.hasNext()) {
                            i = size;
                            break;
                        }
                        i = size;
                        cVarD = r1.d(it.next());
                        ?? r24 = r1;
                        if (kotlin.collections.y.A(kotlin.reflect.jvm.internal.impl.load.java.b0.n, cVarD)) {
                            mutabilityQualifier2 = MutabilityQualifier.READ_ONLY;
                        } else {
                            if (kotlin.collections.y.A(kotlin.reflect.jvm.internal.impl.load.java.b0.o, cVarD)) {
                                mutabilityQualifier2 = MutabilityQualifier.MUTABLE;
                            } else {
                                continue;
                            }
                            size = i;
                            r1 = r24;
                        }
                        if (mutabilityQualifier == null) {
                        }
                        mutabilityQualifier = mutabilityQualifier2;
                        size = i;
                        r1 = r24;
                    }
                    bVarE = l1Var.e();
                    aVar = new a(l1Var, aVar3);
                    bVarE.getClass();
                    it2 = annotations2.iterator();
                    arrayList = arrayListD;
                    jVar = null;
                    while (true) {
                        if (it2.hasNext()) {
                            arrayList2 = arrayList3;
                            kVar = kVar2;
                            jVar2 = null;
                            break;
                        }
                        arrayList2 = arrayList3;
                        next = it2.next();
                        kVar = kVar2;
                        jVarH = bVarE.h(next, ((Boolean) aVar.invoke(next)).booleanValue());
                        if (jVarH != null) {
                            bVarE = bVarE;
                            aVar2 = aVar;
                            jVarA2 = jVarH;
                            jVar2 = null;
                        } else {
                            cVarJ = bVarE.j(next);
                            if (cVarJ != null) {
                                reportLevelI = bVarE.i(next);
                                if (reportLevelI == null) {
                                    reportLevelI = bVarE.a.a.a;
                                }
                                if (reportLevelI.isIgnore()) {
                                    aVar2 = aVar;
                                } else {
                                    aVar2 = aVar;
                                    jVarH2 = bVarE.h(cVarJ, ((Boolean) aVar.invoke(cVarJ)).booleanValue());
                                    if (jVarH2 != null) {
                                        bVarE = bVarE;
                                        jVar2 = null;
                                        jVarA2 = j.a(jVarH2, null, reportLevelI.isWarning(), 1);
                                    }
                                }
                                jVar2 = null;
                                jVarA2 = null;
                            } else {
                                aVar2 = aVar;
                                jVar2 = null;
                                jVarA2 = null;
                            }
                        }
                        if (jVar != null) {
                            jVar = jVarA2;
                        } else if (jVarA2 != null) {
                            continue;
                        }
                        bVarE = bVarE;
                        arrayList3 = arrayList2;
                        kVar2 = kVar;
                        aVar = aVar2;
                    }
                    if (jVar != null) {
                        nullabilityQualifier4 = NullabilityQualifier.NOT_NULL;
                        nullabilityQualifier5 = jVar.a;
                        if (nullabilityQualifier5 == nullabilityQualifier4) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        hVar = new h(nullabilityQualifier5, mutabilityQualifier, z8, jVar.b);
                    } else {
                        if (z3) {
                            annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType2;
                        } else {
                            annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType2;
                        }
                        wVar = aVar3.b;
                        if (wVar != null) {
                            qVar = wVar.a.get(annotationQualifierApplicabilityType3);
                        } else {
                            r2 = jVar2;
                        }
                        if (z0VarQ != null) {
                            r2 = qVar;
                            jVarB = l1Var.b(z0VarQ);
                        } else {
                            r2 = qVar;
                            jVarB = jVar2;
                        }
                        if (jVarB != null) {
                            jVarA = j.a(jVarB, NullabilityQualifier.NOT_NULL, false, 2);
                        } else if (r2 != 0) {
                            jVarA = r2.a;
                        } else {
                            jVarA = jVar2;
                        }
                        if (jVarB != null) {
                            obj = jVarB.a;
                        } else {
                            obj = jVar2;
                        }
                        if (obj == NullabilityQualifier.NOT_NULL) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (jVar4 != null) {
                            jVarB2 = jVar2;
                        } else {
                            jVarB2 = jVar2;
                        }
                        if (jVarB2 != null) {
                            if (jVarA == null) {
                                jVarA = jVarB2;
                            } else {
                                boolean z14 = jVarA.b;
                                z7 = jVarB2.b;
                                if (z7) {
                                    if (z7) {
                                        nullabilityQualifier2 = jVarB2.a;
                                        nullabilityQualifier3 = jVarA.a;
                                        if (nullabilityQualifier2.compareTo(nullabilityQualifier3) >= 0) {
                                            jVarA = jVarB2;
                                        }
                                    } else {
                                        nullabilityQualifier2 = jVarB2.a;
                                        nullabilityQualifier3 = jVarA.a;
                                        if (nullabilityQualifier2.compareTo(nullabilityQualifier3) >= 0) {
                                            jVarA = jVarB2;
                                        }
                                    }
                                } else if (z7) {
                                    nullabilityQualifier2 = jVarB2.a;
                                    nullabilityQualifier3 = jVarA.a;
                                    if (nullabilityQualifier2.compareTo(nullabilityQualifier3) >= 0) {
                                        jVarA = jVarB2;
                                    }
                                } else {
                                    nullabilityQualifier2 = jVarB2.a;
                                    nullabilityQualifier3 = jVarA.a;
                                    if (nullabilityQualifier2.compareTo(nullabilityQualifier3) >= 0) {
                                        jVarA = jVarB2;
                                    }
                                }
                            }
                        }
                        if (jVarA != null) {
                            nullabilityQualifier = jVarA.a;
                        } else {
                            r4 = jVar2;
                        }
                        if (jVarA == null) {
                            r4 = nullabilityQualifier;
                            r4 = nullabilityQualifier;
                            z6 = false;
                        } else {
                            r4 = nullabilityQualifier;
                            r4 = nullabilityQualifier;
                            z6 = false;
                        }
                        hVar = new h(r4, mutabilityQualifier, z5, z6);
                    }
                }
            }
            ArrayList<h> arrayList4 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                d.a aVar4 = (d.a) kotlin.collections.y.J(i2, (List) it5.next());
                if (aVar4 == null || (dVar2 = aVar4.a) == null) {
                    hVar2 = jVar2;
                } else {
                    NullabilityQualifier nullabilityQualifierC = d.c(dVar2);
                    if (nullabilityQualifierC == null) {
                        kotlin.reflect.jvm.internal.impl.types.e0 e0VarA = r1.a((kotlin.reflect.jvm.internal.impl.types.e0) dVar2);
                        C = e0VarA != null ? d.c(e0VarA) : jVar2;
                    } else {
                        C = nullabilityQualifierC;
                    }
                    String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
                    hVar2 = new h(C, kotlin.reflect.jvm.internal.impl.builtins.jvm.c.k.containsKey(l1Var.f(pVar.z(dVar2))) ? MutabilityQualifier.READ_ONLY : kotlin.reflect.jvm.internal.impl.builtins.jvm.c.j.containsKey(l1Var.f(pVar.d0(dVar2))) ? MutabilityQualifier.MUTABLE : jVar2, pVar.n0(dVar2) || (((kotlin.reflect.jvm.internal.impl.types.e0) dVar2).I0() instanceof i), C != nullabilityQualifierC);
                }
                if (hVar2 != null) {
                    arrayList4.add(hVar2);
                }
            }
            boolean z15 = i2 == 0 && z10;
            boolean z16 = i2 == 0 && (jVar3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f1) && ((kotlin.reflect.jvm.internal.impl.descriptors.f1) jVar3).n0() != null;
            ArrayList arrayList5 = new ArrayList();
            for (h hVar3 : arrayList4) {
                Object obj2 = hVar3.d ? jVar2 : hVar3.a;
                if (obj2 != null) {
                    arrayList5.add(obj2);
                }
            }
            Set setM0 = kotlin.collections.y.m0(arrayList5);
            boolean z17 = hVar.d;
            NullabilityQualifier nullabilityQualifier7 = hVar.a;
            ?? r12 = z17 ? jVar2 : nullabilityQualifier7;
            NullabilityQualifier nullabilityQualifier8 = NullabilityQualifier.FORCE_FLEXIBILITY;
            if (r12 != nullabilityQualifier8) {
                nullabilityQualifier8 = (NullabilityQualifier) o1.a(setM0, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, r12, z15);
            }
            if (nullabilityQualifier8 == null) {
                ArrayList arrayList6 = new ArrayList();
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    NullabilityQualifier nullabilityQualifier9 = ((h) it6.next()).a;
                    if (nullabilityQualifier9 != null) {
                        arrayList6.add(nullabilityQualifier9);
                    }
                }
                Set setM1 = kotlin.collections.y.m0(arrayList6);
                nullabilityQualifier6 = NullabilityQualifier.FORCE_FLEXIBILITY;
                if (nullabilityQualifier7 != nullabilityQualifier6) {
                    nullabilityQualifier6 = (NullabilityQualifier) o1.a(setM1, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier7, z15);
                }
            } else {
                nullabilityQualifier6 = nullabilityQualifier8;
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it7 = arrayList4.iterator();
            while (it7.hasNext()) {
                MutabilityQualifier mutabilityQualifier3 = ((h) it7.next()).b;
                if (mutabilityQualifier3 != null) {
                    arrayList7.add(mutabilityQualifier3);
                }
            }
            MutabilityQualifier mutabilityQualifier4 = (MutabilityQualifier) o1.a(kotlin.collections.y.m0(arrayList7), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, hVar.b, z15);
            ?? r14 = (nullabilityQualifier6 == null || z || (z16 && nullabilityQualifier6 == NullabilityQualifier.NULLABLE)) ? jVar2 : nullabilityQualifier6;
            boolean z18 = r14 != 0 && nullabilityQualifier8 == null;
            if (r14 != NullabilityQualifier.NOT_NULL) {
                z9 = false;
            } else {
                if (z17 != z18 || !hVar.c) {
                    if (!arrayList4.isEmpty()) {
                        Iterator it8 = arrayList4.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                h hVar4 = (h) it8.next();
                                if (hVar4.d != z18 || !hVar4.c) {
                                }
                            }
                        }
                    }
                    z9 = false;
                }
                z9 = true;
            }
            hVarArr[i2] = new h(r14, mutabilityQualifier4, z9, z18);
            i2++;
            arrayListD = arrayList;
            size = i;
            arrayList3 = arrayList2;
            kVar2 = kVar;
        }
        return g.b(e0Var.I0(), new b(m1Var, hVarArr), 0, l1Var.e).a;
    }

    public final kotlin.reflect.jvm.internal.impl.types.e0 b(kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, boolean z, zv1.k kVar, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, m1 m1Var, boolean z2, kv1.l lVar) {
        l1 l1Var = new l1(aVar2, z, kVar, annotationQualifierApplicabilityType, false);
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = (kotlin.reflect.jvm.internal.impl.types.e0) lVar.invoke(aVar);
        Collection<? extends CallableMemberDescriptor> collectionK = aVar.k();
        kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionK;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(collection));
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            kotlin.jvm.internal.i.c(callableMemberDescriptor);
            arrayList.add((kotlin.reflect.jvm.internal.impl.types.e0) lVar.invoke(callableMemberDescriptor));
        }
        return a(l1Var, e0Var, arrayList, m1Var, z2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:108:0x0200  */
    /* JADX WARN: Code duplicated, block: B:109:0x0204  */
    /* JADX WARN: Code duplicated, block: B:115:0x0211  */
    /* JADX WARN: Code duplicated, block: B:117:0x0216  */
    /* JADX WARN: Code duplicated, block: B:118:0x021a  */
    /* JADX WARN: Code duplicated, block: B:121:0x023f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0250  */
    /* JADX WARN: Code duplicated, block: B:128:0x0253  */
    /* JADX WARN: Code duplicated, block: B:133:0x026b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0275  */
    /* JADX WARN: Code duplicated, block: B:141:0x028d  */
    /* JADX WARN: Code duplicated, block: B:142:0x028f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0292  */
    /* JADX WARN: Code duplicated, block: B:145:0x029f  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:163:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:179:0x0316  */
    /* JADX WARN: Code duplicated, block: B:185:0x030e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[LOOP:4: B:134:0x026f->B:203:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x014f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b2  */
    @NotNull
    public final ArrayList c(@NotNull zv1.k c, @NotNull Collection platformSignatures) {
        rv1.g annotations;
        kotlin.reflect.jvm.internal.impl.types.e0 type;
        d1 d1Var;
        boolean z;
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType;
        m1 m1Var;
        kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarB;
        kotlin.reflect.jvm.internal.impl.types.e0 returnType;
        i1 i1Var;
        boolean z2;
        Pair pair;
        ArrayList arrayList3;
        int i;
        int i2;
        kotlin.reflect.jvm.internal.impl.types.e0 type2;
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarJ;
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarJ2;
        boolean zC;
        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> list;
        Iterator<T> it;
        kotlin.reflect.jvm.internal.impl.types.e0 type3;
        boolean z3;
        kotlin.reflect.jvm.internal.impl.types.e0 type4;
        m1 m1Var2;
        zv1.k kVarB;
        List<m1> list2;
        tv1.n0 n0Var2;
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(platformSignatures, "platformSignatures");
        Collection<CallableMemberDescriptor> collection = platformSignatures;
        ArrayList arrayList4 = new ArrayList(kotlin.collections.s.m(collection));
        for (CallableMemberDescriptor callableMemberDescriptorO0 : collection) {
            if (callableMemberDescriptorO0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) {
                boolean z4 = true;
                if (callableMemberDescriptorO0.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE || callableMemberDescriptorO0.z0().k().size() != 1) {
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarA = kotlin.reflect.jvm.internal.impl.descriptors.o.a(callableMemberDescriptorO0);
                    if (fVarA == null) {
                        annotations = callableMemberDescriptorO0.getAnnotations();
                    } else {
                        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVar = fVarA instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m ? (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m) fVarA : null;
                        List list3 = mVar != null ? (List) mVar.k.getValue() : null;
                        List list4 = list3;
                        if (list4 == null || list4.isEmpty()) {
                            annotations = callableMemberDescriptorO0.getAnnotations();
                        } else {
                            List list5 = list3;
                            ArrayList arrayList5 = new ArrayList(kotlin.collections.s.m(list5));
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList5.add(new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.i((cw1.a) it2.next(), c, true));
                            }
                            ArrayList arrayListT = kotlin.collections.y.T(callableMemberDescriptorO0.getAnnotations(), arrayList5);
                            annotations = arrayListT.isEmpty() ? rv1.g.a.a : new rv1.h(arrayListT);
                        }
                    }
                    zv1.k kVarB2 = zv1.c.b(c, annotations);
                    kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (!(callableMemberDescriptorO0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) || (n0Var2 = ((tv1.m0) callableMemberDescriptorO0).w) == null || n0Var2.e) ? callableMemberDescriptorO0 : n0Var2;
                    if (callableMemberDescriptorO0.J() != null) {
                        kotlin.reflect.jvm.internal.impl.descriptors.t tVar = aVar2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.t ? (kotlin.reflect.jvm.internal.impl.descriptors.t) aVar2 : null;
                        kotlin.reflect.jvm.internal.impl.descriptors.a aVar3 = tVar != null ? (kotlin.reflect.jvm.internal.impl.descriptors.f1) tVar.m0(JavaMethodDescriptor.G) : null;
                        type = b((kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0, aVar3, false, aVar3 != null ? zv1.c.b(kVarB2, aVar3.getAnnotations()) : kVarB2, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, null, false, e1.a);
                    } else {
                        type = null;
                    }
                    JavaMethodDescriptor javaMethodDescriptor = callableMemberDescriptorO0 instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) callableMemberDescriptorO0 : null;
                    if (javaMethodDescriptor != null) {
                        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = javaMethodDescriptor.d();
                        kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String strA = kotlin.reflect.jvm.internal.impl.load.kotlin.z.a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD, kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(javaMethodDescriptor, 3));
                        if (strA == null || (d1Var = (d1) c1.d.get(strA)) == null) {
                            d1Var = null;
                        } else {
                            String str3 = d1Var.c;
                            if (str3 != null && !kotlin.text.t.t(str3, "2.", false)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (str3 != null) {
                                d1Var = d1Var.d;
                            }
                        }
                    } else {
                        d1Var = null;
                    }
                    if (d1Var != null) {
                        d1Var.b.size();
                        ((JavaMethodDescriptor) callableMemberDescriptorO0).e().size();
                    }
                    JavaTypeEnhancementState javaTypeEnhancementState = c.a.v;
                    kotlin.jvm.internal.i.f(javaTypeEnhancementState, "javaTypeEnhancementState");
                    if (javaTypeEnhancementState.b.invoke(kotlin.reflect.jvm.internal.impl.load.java.u.a) == ReportLevel.STRICT) {
                        if ((callableMemberDescriptorO0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.t) && kotlin.jvm.internal.i.a(callableMemberDescriptorO0.m0(JavaMethodDescriptor.H), Boolean.TRUE)) {
                            z = true;
                        }
                        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = aVar2.e();
                        str = "getValueParameters(...)";
                        kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> list6 = listE;
                        arrayList = new ArrayList(kotlin.collections.s.m(list6));
                        for (kotlin.reflect.jvm.internal.impl.descriptors.f1 f1Var : list6) {
                            if (d1Var != null || (list2 = d1Var.b) == null) {
                                m1Var2 = null;
                            } else {
                                m1Var2 = (m1) kotlin.collections.y.J(f1Var.getIndex(), list2);
                            }
                            kv1.l f1Var2 = new f1(f1Var);
                            ArrayList arrayList6 = arrayList;
                            kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar4 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                            if (f1Var != null) {
                                kVarB = zv1.c.b(kVarB2, f1Var.getAnnotations());
                            } else {
                                kVarB = kVarB2;
                            }
                            arrayList6.add(b(aVar4, f1Var, false, kVarB, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, m1Var2, z, f1Var2));
                            str = str;
                            arrayList = arrayList6;
                        }
                        str2 = str;
                        arrayList2 = arrayList;
                        if (callableMemberDescriptorO0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.n0) {
                            n0Var = (kotlin.reflect.jvm.internal.impl.descriptors.n0) callableMemberDescriptorO0;
                        } else {
                            n0Var = null;
                        }
                        if (n0Var == null && kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.c.a(n0Var)) {
                            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
                        } else {
                            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                        }
                        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = annotationQualifierApplicabilityType;
                        if (d1Var != null) {
                            m1Var = d1Var.a;
                        } else {
                            m1Var = null;
                        }
                        aVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                        e0VarB = b(aVar, aVar2, true, kVarB2, annotationQualifierApplicabilityType2, m1Var, false, g1.a);
                        returnType = callableMemberDescriptorO0.getReturnType();
                        kotlin.jvm.internal.i.c(returnType);
                        i1Var = i1.a;
                        if (p1.c(returnType, i1Var, null)) {
                            z2 = true;
                        } else {
                            q0VarJ2 = callableMemberDescriptorO0.J();
                            if (q0VarJ2 != null || (type4 = q0VarJ2.getType()) == null) {
                                zC = false;
                            } else {
                                zC = p1.c(type4, i1Var, null);
                            }
                            if (zC) {
                                z2 = true;
                            } else {
                                List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE2 = callableMemberDescriptorO0.e();
                                kotlin.jvm.internal.i.e(listE2, str2);
                                list = listE2;
                                if (!(list instanceof Collection) && list.isEmpty()) {
                                    z3 = false;
                                    break;
                                }
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    type3 = ((kotlin.reflect.jvm.internal.impl.descriptors.f1) it.next()).getType();
                                    kotlin.jvm.internal.i.e(type3, "getType(...)");
                                    if (p1.c(type3, i1Var, null)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                                if (z3) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z2) {
                            pair = new Pair(kw1.b.a, new kotlin.reflect.jvm.internal.impl.load.java.j(aVar));
                        } else {
                            pair = null;
                        }
                        if (type == null || e0VarB != null) {
                            kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar5 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                            if (type == null) {
                                q0VarJ = callableMemberDescriptorO0.J();
                                if (q0VarJ != null) {
                                    type = q0VarJ.getType();
                                } else {
                                    type = null;
                                }
                            }
                            arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
                            i = 0;
                            for (Object obj : arrayList2) {
                                i2 = i + 1;
                                if (i >= 0) {
                                    kotlin.collections.r.l();
                                    throw null;
                                }
                                type2 = (kotlin.reflect.jvm.internal.impl.types.e0) obj;
                                if (type2 == null) {
                                    type2 = callableMemberDescriptorO0.e().get(i).getType();
                                    kotlin.jvm.internal.i.e(type2, "getType(...)");
                                }
                                arrayList3.add(type2);
                                i = i2;
                            }
                            if (e0VarB == null) {
                                e0VarB = callableMemberDescriptorO0.getReturnType();
                                kotlin.jvm.internal.i.c(e0VarB);
                            }
                            callableMemberDescriptorO0 = aVar5.o0(type, arrayList3, e0VarB, pair);
                        } else {
                            if (arrayList2.isEmpty()) {
                                z4 = false;
                                break;
                            }
                            Iterator it3 = arrayList2.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    z4 = false;
                                    break;
                                }
                            } while (!(((kotlin.reflect.jvm.internal.impl.types.e0) it3.next()) != null));
                            if (z4 || pair != null) {
                                kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar6 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                                if (type == null) {
                                    q0VarJ = callableMemberDescriptorO0.J();
                                    if (q0VarJ != null) {
                                        type = q0VarJ.getType();
                                    } else {
                                        type = null;
                                    }
                                }
                                arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
                                i = 0;
                                while (r7.hasNext()) {
                                    i2 = i + 1;
                                    if (i >= 0) {
                                        kotlin.collections.r.l();
                                        throw null;
                                    }
                                    type2 = (kotlin.reflect.jvm.internal.impl.types.e0) obj;
                                    if (type2 == null) {
                                        type2 = callableMemberDescriptorO0.e().get(i).getType();
                                        kotlin.jvm.internal.i.e(type2, "getType(...)");
                                    }
                                    arrayList3.add(type2);
                                    i = i2;
                                }
                                if (e0VarB == null) {
                                    e0VarB = callableMemberDescriptorO0.getReturnType();
                                    kotlin.jvm.internal.i.c(e0VarB);
                                }
                                callableMemberDescriptorO0 = aVar6.o0(type, arrayList3, e0VarB, pair);
                            }
                        }
                    } else {
                        kVarB2.a.t.getClass();
                    }
                    z = false;
                    List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE3 = aVar2.e();
                    str = "getValueParameters(...)";
                    kotlin.jvm.internal.i.e(listE3, "getValueParameters(...)");
                    List<kotlin.reflect.jvm.internal.impl.descriptors.f1> list7 = listE3;
                    arrayList = new ArrayList(kotlin.collections.s.m(list7));
                    while (r10.hasNext()) {
                        if (d1Var != null) {
                            m1Var2 = null;
                        } else {
                            m1Var2 = null;
                        }
                        kv1.l f1Var3 = new f1(f1Var);
                        ArrayList arrayList7 = arrayList;
                        kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar7 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                        if (f1Var != null) {
                            kVarB = zv1.c.b(kVarB2, f1Var.getAnnotations());
                        } else {
                            kVarB = kVarB2;
                        }
                        arrayList7.add(b(aVar7, f1Var, false, kVarB, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, m1Var2, z, f1Var3));
                        str = str;
                        arrayList = arrayList7;
                    }
                    str2 = str;
                    arrayList2 = arrayList;
                    if (callableMemberDescriptorO0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.n0) {
                        n0Var = (kotlin.reflect.jvm.internal.impl.descriptors.n0) callableMemberDescriptorO0;
                    } else {
                        n0Var = null;
                    }
                    if (n0Var == null) {
                        annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                    } else {
                        annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                    }
                    AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType;
                    if (d1Var != null) {
                        m1Var = d1Var.a;
                    } else {
                        m1Var = null;
                    }
                    aVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                    e0VarB = b(aVar, aVar2, true, kVarB2, annotationQualifierApplicabilityType3, m1Var, false, g1.a);
                    returnType = callableMemberDescriptorO0.getReturnType();
                    kotlin.jvm.internal.i.c(returnType);
                    i1Var = i1.a;
                    if (p1.c(returnType, i1Var, null)) {
                        z2 = true;
                    } else {
                        q0VarJ2 = callableMemberDescriptorO0.J();
                        if (q0VarJ2 != null) {
                            zC = false;
                        } else {
                            zC = false;
                        }
                        if (zC) {
                            List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE4 = callableMemberDescriptorO0.e();
                            kotlin.jvm.internal.i.e(listE4, str2);
                            list = listE4;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    type3 = ((kotlin.reflect.jvm.internal.impl.descriptors.f1) it.next()).getType();
                                    kotlin.jvm.internal.i.e(type3, "getType(...)");
                                    if (p1.c(type3, i1Var, null)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    type3 = ((kotlin.reflect.jvm.internal.impl.descriptors.f1) it.next()).getType();
                                    kotlin.jvm.internal.i.e(type3, "getType(...)");
                                    if (p1.c(type3, i1Var, null)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (z3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        pair = new Pair(kw1.b.a, new kotlin.reflect.jvm.internal.impl.load.java.j(aVar));
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar8 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                        if (type == null) {
                            q0VarJ = callableMemberDescriptorO0.J();
                            if (q0VarJ != null) {
                                type = q0VarJ.getType();
                            } else {
                                type = null;
                            }
                        }
                        arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
                        i = 0;
                        while (r7.hasNext()) {
                            i2 = i + 1;
                            if (i >= 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            type2 = (kotlin.reflect.jvm.internal.impl.types.e0) obj;
                            if (type2 == null) {
                                type2 = callableMemberDescriptorO0.e().get(i).getType();
                                kotlin.jvm.internal.i.e(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i = i2;
                        }
                        if (e0VarB == null) {
                            e0VarB = callableMemberDescriptorO0.getReturnType();
                            kotlin.jvm.internal.i.c(e0VarB);
                        }
                        callableMemberDescriptorO0 = aVar8.o0(type, arrayList3, e0VarB, pair);
                    } else {
                        kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar9 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) callableMemberDescriptorO0;
                        if (type == null) {
                            q0VarJ = callableMemberDescriptorO0.J();
                            if (q0VarJ != null) {
                                type = q0VarJ.getType();
                            } else {
                                type = null;
                            }
                        }
                        arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
                        i = 0;
                        while (r7.hasNext()) {
                            i2 = i + 1;
                            if (i >= 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            type2 = (kotlin.reflect.jvm.internal.impl.types.e0) obj;
                            if (type2 == null) {
                                type2 = callableMemberDescriptorO0.e().get(i).getType();
                                kotlin.jvm.internal.i.e(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i = i2;
                        }
                        if (e0VarB == null) {
                            e0VarB = callableMemberDescriptorO0.getReturnType();
                            kotlin.jvm.internal.i.c(e0VarB);
                        }
                        callableMemberDescriptorO0 = aVar9.o0(type, arrayList3, e0VarB, pair);
                    }
                }
            }
            arrayList4.add(callableMemberDescriptorO0);
        }
        return arrayList4;
    }
}
