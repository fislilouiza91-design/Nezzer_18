package aw1;

import cw1.a0;
import cw1.w;
import cw1.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.c0;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.load.java.u;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.d1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.h1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.k0;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.m;
import qv1.n;
import zv1.k;
import zv1.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJavaTypeResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n1#2:322\n19#3:323\n1563#4:324\n1634#4,3:325\n1563#4:328\n1634#4,3:329\n1563#4:332\n1634#4,3:333\n*S KotlinDebug\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n*L\n144#1:323\n205#1:324\n205#1:325,3\n263#1:328\n263#1:329,3\n267#1:332\n267#1:333,3\n*E\n"})
public final class d {

    @NotNull
    public final k a;

    @NotNull
    public final o b;

    @NotNull
    public final f c;

    @NotNull
    public final h1 d;

    public d(@NotNull k c, @NotNull o typeParameterResolver) {
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(typeParameterResolver, "typeParameterResolver");
        this.a = c;
        this.b = typeParameterResolver;
        f fVar = new f();
        this.c = fVar;
        this.d = new h1(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object, kotlin.e] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [kotlin.reflect.jvm.internal.impl.types.n0] */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r5v13, types: [kotlin.reflect.jvm.internal.impl.types.e1] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    public final n0 a(cw1.j jVar, a aVar, n0 n0Var) throws Throwable {
        cw1.j jVar2;
        c1 c1VarB;
        ?? r16;
        e1 e1VarG;
        boolean z;
        e1 e1Var;
        Iterator it;
        j1 k1Var;
        Object next;
        List listI0;
        d dVar;
        i1 i1VarA;
        Throwable th;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarB;
        Variance varianceI;
        d dVar2 = this;
        a aVar2 = aVar;
        k c = dVar2.a;
        if (n0Var == null || (c1VarB = n0Var.E0()) == null) {
            jVar2 = jVar;
            c1VarB = d1.b(new zv1.g(c, jVar2, false));
        } else {
            jVar2 = jVar;
        }
        c1 c1Var = c1VarB;
        cw1.i iVarA = jVar2.a();
        if (iVarA == null) {
            b(jVar);
            throw null;
        }
        boolean z2 = iVarA instanceof cw1.g;
        TypeUsage typeUsage = aVar2.a;
        JavaTypeFlexibility javaTypeFlexibility = aVar2.b;
        boolean z3 = aVar2.d;
        if (z2) {
            cw1.g gVar = (cw1.g) iVarA;
            kotlin.reflect.jvm.internal.impl.name.c cVarC = gVar.c();
            if (cVarC == null) {
                throw new AssertionError("Class type should have a FQ name: " + iVarA);
            }
            if (z3 && cVarC.equals(e.a)) {
                m mVar = c.a.p;
                mVar.getClass();
                l<Object> property = m.e[0];
                mVar.c.getClass();
                kotlin.jvm.internal.i.f(property, "property");
                kotlin.reflect.jvm.internal.impl.name.f fVarI = kotlin.reflect.jvm.internal.impl.name.f.i(vw1.a.a(property.getName()));
                th = null;
                th = null;
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = ((nw1.j) mVar.b.getValue()).e(fVarI, NoLookupLocation.FROM_REFLECTION);
                kotlin.reflect.jvm.internal.impl.descriptors.d dVar3 = fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarE : null;
                dVarB = dVar3 == null ? mVar.a.a(new kotlin.reflect.jvm.internal.impl.name.b(n.i, fVarI), q.b(1)) : dVar3;
            } else {
                th = null;
                th = null;
                th = null;
                th = null;
                th = null;
                th = null;
                th = null;
                th = null;
                th = null;
                dVarB = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.b(cVarC, c.a.o.d);
                if (dVarB == null) {
                    dVarB = null;
                } else {
                    String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
                    kotlin.reflect.jvm.internal.impl.name.d dVarG = iw1.h.g(dVarB);
                    HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.c> map = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.k;
                    if (map.containsKey(dVarG)) {
                        if (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || typeUsage == TypeUsage.SUPERTYPE) {
                            dVarB = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(dVarB);
                        } else {
                            w wVar = (w) y.Q(jVar2.s());
                            a0 a0Var = wVar instanceof a0 ? (a0) wVar : null;
                            if (a0Var != null && a0Var.g() != null && !a0Var.D()) {
                                kotlin.reflect.jvm.internal.impl.name.d dVarG2 = iw1.h.g(dVarB);
                                String str2 = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
                                kotlin.reflect.jvm.internal.impl.name.c cVar = map.get(dVarG2);
                                if (cVar == null) {
                                    throw new IllegalArgumentException("Given class " + dVarB + " is not a read-only collection");
                                }
                                List<z0> parameters = DescriptorUtilsKt.e(dVarB).j(cVar).g().getParameters();
                                kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
                                z0 z0Var = (z0) y.Q(parameters);
                                if (z0Var != null && (varianceI = z0Var.i()) != null && varianceI != Variance.OUT_VARIANCE) {
                                    dVarB = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(dVarB);
                                }
                            }
                        }
                    }
                }
            }
            if (dVarB == null) {
                dVarB = c.a.k.a(gVar);
            }
            if (dVarB == null || (e1VarG = dVarB.g()) == null) {
                r16 = th;
                b(jVar);
                throw th;
            }
        } else {
            r16 = 0;
            r16 = 0;
            if (!(iVarA instanceof x)) {
                throw new IllegalStateException("Unknown classifier kind: " + iVarA);
            }
            z0 z0VarA = dVar2.b.a((x) iVarA);
            e1VarG = z0VarA != null ? z0VarA.g() : null;
        }
        if (e1VarG == null) {
            return r16;
        }
        boolean z4 = (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || z3 || typeUsage == TypeUsage.SUPERTYPE) ? false : true;
        if (kotlin.jvm.internal.i.a(n0Var != null ? n0Var.F0() : r16, e1VarG) && !jVar2.n() && z4) {
            return n0Var.J0(true);
        }
        if (!jVar2.n()) {
            if (jVar2.s().isEmpty()) {
                List<z0> parameters2 = e1VarG.getParameters();
                kotlin.jvm.internal.i.e(parameters2, "getParameters(...)");
                z = parameters2.isEmpty() ? false : true;
            }
        }
        List<z0> parameters3 = e1VarG.getParameters();
        kotlin.jvm.internal.i.e(parameters3, "getParameters(...)");
        if (z) {
            List<z0> list = parameters3;
            ArrayList arrayList = new ArrayList(s.m(list));
            ?? r17 = r16;
            for (z0 z0Var2 : list) {
                if (sw1.c.g(z0Var2, r17, aVar2.e)) {
                    i1VarA = p1.k(z0Var2, aVar2);
                    dVar = dVar2;
                } else {
                    LockBasedStorageManager lockBasedStorageManager = c.a.a;
                    c cVar2 = new c(dVar2, z0Var2, aVar, e1VarG, jVar2);
                    dVar = dVar2;
                    i1VarA = dVar.c.a(z0Var2, a.a(aVar, null, jVar.n(), null, null, 59), dVar.d, new k0(lockBasedStorageManager, cVar2));
                }
                arrayList.add(i1VarA);
                aVar2 = aVar;
                dVar2 = dVar;
                e1VarG = e1VarG;
                r17 = 0;
                jVar2 = jVar;
            }
            e1Var = e1VarG;
            listI0 = arrayList;
        } else {
            e1Var = e1VarG;
            if (parameters3.size() != jVar.s().size()) {
                List<z0> list2 = parameters3;
                ArrayList arrayList2 = new ArrayList(s.m(list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new k1(qw1.i.c(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, ((z0) it2.next()).getName().b())));
                }
                listI0 = y.i0(arrayList2);
            } else {
                b0 b0VarN0 = y.n0(jVar.s());
                ArrayList arrayList3 = new ArrayList(s.m(b0VarN0));
                Iterator it3 = b0VarN0.iterator();
                while (true) {
                    c0 c0Var = (c0) it3;
                    if (c0Var.a.hasNext()) {
                        kotlin.collections.a0 a0Var2 = (kotlin.collections.a0) c0Var.next();
                        w wVar2 = (w) a0Var2.b;
                        parameters3.size();
                        z0 z0Var3 = parameters3.get(a0Var2.a);
                        a aVarA = b.a(TypeUsage.COMMON, false, null, 7);
                        kotlin.jvm.internal.i.c(z0Var3);
                        if (wVar2 instanceof a0) {
                            a0 a0Var3 = (a0) wVar2;
                            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b0 b0VarG = a0Var3.g();
                            Variance variance = a0Var3.D() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
                            if (b0VarG == null || !(z0Var3.i() == Variance.INVARIANT || variance == z0Var3.i())) {
                                it = it3;
                                k1Var = p1.k(z0Var3, aVarA);
                            } else {
                                kotlin.jvm.internal.i.f(c, "c");
                                if (a0Var3.g() == null) {
                                    throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
                                }
                                Iterator<rv1.c> it4 = new zv1.g(c, a0Var3, false).iterator();
                                while (true) {
                                    kotlin.sequences.e.a aVar3 = (kotlin.sequences.e.a) it4;
                                    if (!aVar3.hasNext()) {
                                        it = it3;
                                        next = null;
                                        break;
                                    }
                                    next = aVar3.next();
                                    rv1.c cVar3 = (rv1.c) next;
                                    kotlin.reflect.jvm.internal.impl.name.c[] cVarArr = u.b;
                                    int length = cVarArr.length;
                                    it = it3;
                                    int i = 0;
                                    while (i < length) {
                                        int i2 = i;
                                        Iterator<rv1.c> it5 = it4;
                                        if (kotlin.jvm.internal.i.a(cVar3.c(), cVarArr[i2])) {
                                            break;
                                        }
                                        i = i2 + 1;
                                        it4 = it5;
                                    }
                                    it3 = it;
                                }
                                rv1.c cVar4 = (rv1.c) next;
                                e0 e0VarD = dVar2.d(b0VarG, b.a(TypeUsage.COMMON, false, null, 7));
                                if (cVar4 != null) {
                                    ArrayList arrayListU = y.U(e0VarD.getAnnotations(), cVar4);
                                    e0VarD = sw1.c.k(e0VarD, arrayListU.isEmpty() ? rv1.g.a.a : new rv1.h(arrayListU));
                                }
                                k1Var = sw1.c.c(e0VarD, variance, z0Var3);
                            }
                        } else {
                            it = it3;
                            k1Var = new k1(dVar2.d(wVar2, aVarA), Variance.INVARIANT);
                        }
                        arrayList3.add(k1Var);
                        it3 = it;
                    } else {
                        listI0 = y.i0(arrayList3);
                    }
                }
            }
        }
        return h0.c(c1Var, e1Var, listI0, z4, null);
    }

    public final e1 b(cw1.j jVar) {
        jVar.A();
        throw null;
    }

    @NotNull
    public final s1 c(@NotNull cw1.f arrayType, @NotNull a aVar, boolean z) {
        kotlin.jvm.internal.i.f(arrayType, "arrayType");
        w wVarU = arrayType.u();
        cw1.u uVar = wVarU instanceof cw1.u ? (cw1.u) wVarU : null;
        PrimitiveType type = uVar != null ? uVar.getType() : null;
        k kVar = this.a;
        zv1.g gVar = new zv1.g(kVar, arrayType, true);
        zv1.d dVar = kVar.a;
        boolean z2 = aVar.d;
        if (type == null) {
            e0 e0VarD = d(wVarU, b.a(TypeUsage.COMMON, z2, null, 6));
            if (z2) {
                return dVar.o.d.h(z ? Variance.OUT_VARIANCE : Variance.INVARIANT, e0VarD, gVar);
            }
            return h0.a(dVar.o.d.h(Variance.INVARIANT, e0VarD, gVar), dVar.o.d.h(Variance.OUT_VARIANCE, e0VarD, gVar).J0(true));
        }
        n0 n0VarQ = dVar.o.d.q(type);
        e0 e0VarK = sw1.c.k(n0VarQ, new rv1.n(kotlin.collections.o.z(new rv1.g[]{n0VarQ.getAnnotations(), gVar})));
        kotlin.jvm.internal.i.d(e0VarK, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        n0 n0Var = (n0) e0VarK;
        return z2 ? n0Var : h0.a(n0Var, n0Var.J0(true));
    }

    @NotNull
    public final e0 d(@Nullable w wVar, @NotNull a aVar) {
        boolean z = wVar instanceof cw1.u;
        k kVar = this.a;
        if (z) {
            PrimitiveType type = ((cw1.u) wVar).getType();
            return type != null ? kVar.a.o.d.s(type) : kVar.a.o.d.w();
        }
        boolean z2 = false;
        if (!(wVar instanceof cw1.j)) {
            if (wVar instanceof cw1.f) {
                return c((cw1.f) wVar, aVar, false);
            }
            if (wVar instanceof a0) {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b0 b0VarG = ((a0) wVar).g();
                return b0VarG != null ? d(b0VarG, aVar) : kVar.a.o.d.o();
            }
            if (wVar == null) {
                return kVar.a.o.d.o();
            }
            throw new UnsupportedOperationException("Unsupported type: " + wVar);
        }
        cw1.j jVar = (cw1.j) wVar;
        if (!aVar.d) {
            if (aVar.a != TypeUsage.SUPERTYPE) {
                z2 = true;
            }
        }
        boolean zN = jVar.n();
        if (!zN && !z2) {
            n0 n0VarA = a(jVar, aVar, null);
            return n0VarA != null ? n0VarA : qw1.i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, jVar.z());
        }
        n0 n0VarA2 = a(jVar, aVar.c(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (n0VarA2 == null) {
            return qw1.i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, jVar.z());
        }
        n0 n0VarA3 = a(jVar, aVar.c(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), n0VarA2);
        if (n0VarA3 == null) {
            return qw1.i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, jVar.z());
        }
        return zN ? new j(n0VarA2, n0VarA3) : h0.a(n0VarA2, n0VarA3);
    }
}
