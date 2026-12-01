package dw1;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements kv1.l {
    public final l1 a;
    public final d.a b;

    public a(l1 l1Var, d.a aVar) {
        this.a = l1Var;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:23:0x0063->B:36:?, LOOP_END, SYNTHETIC] */
    @Override // kv1.l
    public final Object invoke(Object extractNullability) {
        rw1.d dVar;
        boolean z;
        kotlin.reflect.jvm.internal.impl.load.java.b bVarE;
        rv1.c cVarC;
        boolean z2;
        ArrayList arrayListA;
        Iterator it;
        kotlin.jvm.internal.i.f(extractNullability, "$this$extractNullability");
        d.a aVar = this.b;
        l1 l1Var = this.a;
        rv1.c annotation = (rv1.c) extractNullability;
        if ((annotation instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) && ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) annotation).b()) {
            z = true;
        } else {
            boolean z3 = annotation instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.i;
            zv1.k kVar = l1Var.c;
            if (z3) {
                kVar.a.t.getClass();
                if (!((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.i) annotation).h) {
                    if (l1Var.d != AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
                        dVar = aVar.a;
                        if (dVar != null && qv1.l.F((kotlin.reflect.jvm.internal.impl.types.e0) dVar)) {
                            bVarE = l1Var.e();
                            bVarE.getClass();
                            kotlin.jvm.internal.i.f(annotation, "annotation");
                            cVarC = bVarE.c(annotation, qv1.n.a.t);
                            z2 = false;
                            if (cVarC != null) {
                                arrayListA = bVarE.a(cVarC, false);
                                if (!arrayListA.isEmpty()) {
                                    it = arrayListA.iterator();
                                    while (it.hasNext()) {
                                        if (kotlin.jvm.internal.i.a((String) it.next(), "TYPE")) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (z2) {
                                kVar.a.t.getClass();
                            }
                        }
                        z = false;
                    }
                }
                z = true;
            } else {
                dVar = aVar.a;
                if (dVar != null) {
                    bVarE = l1Var.e();
                    bVarE.getClass();
                    kotlin.jvm.internal.i.f(annotation, "annotation");
                    cVarC = bVarE.c(annotation, qv1.n.a.t);
                    z2 = false;
                    if (cVarC != null) {
                        arrayListA = bVarE.a(cVarC, false);
                        if (!arrayListA.isEmpty()) {
                            it = arrayListA.iterator();
                            while (it.hasNext()) {
                                if (kotlin.jvm.internal.i.a((String) it.next(), "TYPE")) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (z2) {
                        kVar.a.t.getClass();
                        z = true;
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
