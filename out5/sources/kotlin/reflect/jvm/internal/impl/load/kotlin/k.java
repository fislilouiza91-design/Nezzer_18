package kotlin.reflect.jvm.internal.impl.load.kotlin;

import aa0.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import tv1.i0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ndescriptorBasedTypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorBasedTypeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/DescriptorBasedTypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
public final class k {
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @NotNull
    public static final String a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor, @NotNull e0 typeMappingConfiguration) {
        kotlin.jvm.internal.i.f(classDescriptor, "klass");
        kotlin.jvm.internal.i.f(typeMappingConfiguration, "typeMappingConfiguration");
        typeMappingConfiguration.getClass();
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = classDescriptor.d();
        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
        kotlin.reflect.jvm.internal.impl.name.f name = classDescriptor.getName();
        if (name != null) {
            kotlin.reflect.jvm.internal.impl.name.f fVar = kotlin.reflect.jvm.internal.impl.name.h.a;
            if (name.b) {
                name = kotlin.reflect.jvm.internal.impl.name.h.c;
            }
        } else {
            name = kotlin.reflect.jvm.internal.impl.name.h.c;
        }
        String strD = name.d();
        if (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) {
            kotlin.reflect.jvm.internal.impl.name.c cVarC = ((kotlin.reflect.jvm.internal.impl.descriptors.d0) iVarD).c();
            if (cVarC.a.c()) {
                return strD;
            }
            return kotlin.text.t.q(cVarC.a.a, '.', '/') + '/' + strD;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD : null;
        if (dVar != null) {
            return ah1.e.a('$', a(dVar, typeMappingConfiguration), strD);
        }
        throw new IllegalArgumentException("Unexpected container: " + iVarD + " for " + classDescriptor);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0370  */
    /* JADX WARN: Code duplicated, block: B:152:0x0383  */
    /* JADX WARN: Code duplicated, block: B:42:0x0134  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f5 A[EDGE_INSN: B:80:0x01f5->B:83:0x021e BREAK  A[LOOP:1: B:75:0x01e0->B:187:?]] */
    @NotNull
    public static final Object b(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 kotlinType, @NotNull f0 f0Var, @NotNull kv1.q writeGenericType) {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar;
        r.b bVar;
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var;
        f0 f0Var2;
        Object objB;
        int i;
        JvmPrimitiveType jvmPrimitiveType;
        r.c possiblyPrimitiveType;
        boolean z;
        JvmPrimitiveType jvmPrimitiveType2;
        kotlin.reflect.jvm.internal.impl.types.x xVarG;
        e0 e0Var2 = e0.a;
        kotlin.jvm.internal.i.f(kotlinType, "kotlinType");
        kotlin.jvm.internal.i.f(writeGenericType, "writeGenericType");
        Object bVar2 = null;
        if (qv1.i.i(kotlinType)) {
            i0 i0Var = qv1.o.a;
            qv1.i.i(kotlinType);
            qv1.l lVarE = sw1.c.e(kotlinType);
            rv1.g annotations = kotlinType.getAnnotations();
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarF = qv1.i.f(kotlinType);
            List<kotlin.reflect.jvm.internal.impl.types.e0> listD = qv1.i.d(kotlinType);
            List<i1> listG = qv1.i.g(kotlinType);
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listG));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((i1) it.next()).getType());
            }
            c1.b.getClass();
            c1 c1Var = c1.c;
            e1 e1VarG = qv1.o.a.g();
            qv1.i.h(kotlinType);
            kotlin.reflect.jvm.internal.impl.types.e0 type = ((i1) kotlin.collections.y.P(kotlinType.D0())).getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            ArrayList arrayListW = kotlin.collections.y.W(arrayList, h0.c(c1Var, e1VarG, kotlin.collections.q.b(sw1.c.a(type)), false, null));
            n0 n0VarO = sw1.c.e(kotlinType).o();
            kotlin.jvm.internal.i.e(n0VarO, "getNullableAnyType(...)");
            return b(qv1.i.b(lVarE, annotations, e0VarF, listD, arrayListW, n0VarO, false).J0(kotlinType.G0()), f0Var, writeGenericType);
        }
        n0 n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(kotlinType);
        if (n0VarH == null && ((xVarG = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(kotlinType)) == null || (n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.M(xVarG)) == null)) {
            n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(kotlinType);
            kotlin.jvm.internal.i.c(n0VarH);
        }
        e1 receiver = kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(n0VarH);
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.x(receiver)) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (!(receiver instanceof e1)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(receiver);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
            }
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = receiver.b();
            kotlin.jvm.internal.i.d(fVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            PrimitiveType primitiveTypeT = qv1.l.t((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB);
            if (primitiveTypeT != null) {
                switch (s.a.a[primitiveTypeT.ordinal()]) {
                    case 1:
                        possiblyPrimitiveType = r.a;
                        break;
                    case 2:
                        possiblyPrimitiveType = r.b;
                        break;
                    case 3:
                        possiblyPrimitiveType = r.c;
                        break;
                    case 4:
                        possiblyPrimitiveType = r.d;
                        break;
                    case 5:
                        possiblyPrimitiveType = r.e;
                        break;
                    case 6:
                        possiblyPrimitiveType = r.f;
                        break;
                    case 7:
                        possiblyPrimitiveType = r.g;
                        break;
                    case 8:
                        possiblyPrimitiveType = r.h;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(kotlinType)) {
                    z = true;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.c ENHANCED_NULLABILITY_ANNOTATION = kotlin.reflect.jvm.internal.impl.load.java.a0.p;
                    kotlin.jvm.internal.i.e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.t(kotlinType, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                kotlin.jvm.internal.i.f(possiblyPrimitiveType, "possiblyPrimitiveType");
                if (!z || (jvmPrimitiveType2 = possiblyPrimitiveType.i) == null) {
                    bVar2 = possiblyPrimitiveType;
                } else {
                    String strD = lw1.d.b(jvmPrimitiveType2.getWrapperFqName()).d();
                    kotlin.jvm.internal.i.e(strD, "getInternalName(...)");
                    bVar2 = new r.b(strD);
                }
            } else {
                kotlin.jvm.internal.i.f(receiver, "$receiver");
                if (!(receiver instanceof e1)) {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(receiver);
                    sb2.append(", ");
                    throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb2).toString());
                }
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = receiver.b();
                kotlin.jvm.internal.i.d(fVarB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                PrimitiveType primitiveTypeR = qv1.l.r((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB2);
                if (primitiveTypeR != null) {
                    bVar2 = s.a("[" + JvmPrimitiveType.get(primitiveTypeR).getDesc());
                } else {
                    kotlin.jvm.internal.i.f(receiver, "$receiver");
                    if (!(receiver instanceof e1)) {
                        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb3.append(receiver);
                        sb3.append(", ");
                        throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb3).toString());
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarB3 = receiver.b();
                    if (fVarB3 != null && qv1.l.J(fVarB3)) {
                        kotlin.jvm.internal.i.f(receiver, "$receiver");
                        if (!(receiver instanceof e1)) {
                            StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb4.append(receiver);
                            sb4.append(", ");
                            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb4).toString());
                        }
                        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB4 = receiver.b();
                        kotlin.jvm.internal.i.d(fVarB4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        kotlin.reflect.jvm.internal.impl.name.d dVarH = DescriptorUtilsKt.h((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB4);
                        String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f(dVarH);
                        if (bVarF != null) {
                            if (!f0Var.g) {
                                List<kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a> list = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.n;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it2 = list.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            bVar2 = new r.b(lw1.d.e(bVarF));
                                            break;
                                        }
                                    } while (!((kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a) it2.next()).a.equals(bVarF));
                                } else {
                                    bVar2 = new r.b(lw1.d.e(bVarF));
                                    break;
                                }
                            } else {
                                bVar2 = new r.b(lw1.d.e(bVarF));
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (bVar2 != null) {
            if (f0Var.a && (bVar2 instanceof r.c) && (jvmPrimitiveType = ((r.c) bVar2).i) != null) {
                String strD2 = lw1.d.b(jvmPrimitiveType.getWrapperFqName()).d();
                kotlin.jvm.internal.i.e(strD2, "getInternalName(...)");
                bVar2 = new r.b(strD2);
            }
            writeGenericType.invoke(kotlinType, bVar2, f0Var);
            return bVar2;
        }
        e1 e1VarF0 = kotlinType.F0();
        if (e1VarF0 instanceof kotlin.reflect.jvm.internal.impl.types.d0) {
            kotlin.reflect.jvm.internal.impl.types.d0 d0Var = (kotlin.reflect.jvm.internal.impl.types.d0) e1VarF0;
            kotlin.reflect.jvm.internal.impl.types.e0 e0Var3 = d0Var.a;
            if (e0Var3 != null) {
                return b(sw1.c.l(e0Var3), f0Var, writeGenericType);
            }
            LinkedHashSet<kotlin.reflect.jvm.internal.impl.types.e0> types = d0Var.b;
            kotlin.jvm.internal.i.f(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + kotlin.collections.y.N(types, null, null, null, null, 63));
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB5 = e1VarF0.b();
        if (fVarB5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (qw1.i.f(fVarB5)) {
            return new r.b("error/NonExistentClass");
        }
        boolean z2 = fVarB5 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d;
        boolean z3 = f0Var.c;
        if (z2 && qv1.l.y(kotlinType)) {
            if (kotlinType.D0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            i1 i1Var = kotlinType.D0().get(0);
            kotlin.reflect.jvm.internal.impl.types.e0 type2 = i1Var.getType();
            kotlin.jvm.internal.i.e(type2, "getType(...)");
            if (i1Var.b() == Variance.IN_VARIANCE) {
                objB = new r.b("java/lang/Object");
            } else {
                Variance varianceB = i1Var.b();
                kotlin.jvm.internal.i.e(varianceB, "getProjectionKind(...)");
                if (z3 || ((i = f0.a.a[varianceB.ordinal()]) == 1 ? (f0Var2 = f0Var.h) == null : !(i == 2 ? (f0Var2 = f0Var.i) != null : (f0Var2 = f0Var.f) != null))) {
                    f0Var2 = f0Var;
                }
                objB = b(type2, f0Var2, writeGenericType);
            }
            return s.a("[" + s.b((r) objB));
        }
        if (!z2) {
            if (fVarB5 instanceof z0) {
                kotlin.reflect.jvm.internal.impl.types.e0 e0VarF2 = sw1.c.f((z0) fVarB5);
                if (kotlinType.G0()) {
                    e0VarF2 = sw1.c.j(e0VarF2);
                }
                return b(e0VarF2, f0Var, xw1.e.a);
            }
            if ((fVarB5 instanceof y0) && f0Var.j) {
                return b(((y0) fVarB5).C(), f0Var, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (iw1.i.b(fVarB5) && !f0Var.b && (e0Var = (kotlin.reflect.jvm.internal.impl.types.e0) iu1.b.c(kotlinType, new HashSet())) != null) {
            return b(e0Var, new f0(f0Var.a, true, f0Var.c, f0Var.d, f0Var.e, f0Var.f, f0Var.g, f0Var.h, f0Var.i, 512), writeGenericType);
        }
        if (z3) {
            kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
            if (qv1.l.b((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB5, qv1.n.a.Q)) {
                bVar = new r.b("java/lang/Class");
            } else {
                dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB5;
                kotlin.jvm.internal.i.e(dVar.z0(), "getOriginal(...)");
                if (dVar.getKind() == ClassKind.ENUM_ENTRY) {
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = dVar.d();
                    kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD;
                }
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarZ0 = dVar.z0();
                kotlin.jvm.internal.i.e(dVarZ0, "getOriginal(...)");
                String internalName = a(dVarZ0, e0Var2);
                kotlin.jvm.internal.i.f(internalName, "internalName");
                bVar = new r.b(internalName);
            }
        } else {
            dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB5;
            kotlin.jvm.internal.i.e(dVar.z0(), "getOriginal(...)");
            if (dVar.getKind() == ClassKind.ENUM_ENTRY) {
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = dVar.d();
                kotlin.jvm.internal.i.d(iVarD2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD2;
            }
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarZ1 = dVar.z0();
            kotlin.jvm.internal.i.e(dVarZ1, "getOriginal(...)");
            String internalName2 = a(dVarZ1, e0Var2);
            kotlin.jvm.internal.i.f(internalName2, "internalName");
            bVar = new r.b(internalName2);
        }
        writeGenericType.invoke(kotlinType, bVar, f0Var);
        return bVar;
    }
}
