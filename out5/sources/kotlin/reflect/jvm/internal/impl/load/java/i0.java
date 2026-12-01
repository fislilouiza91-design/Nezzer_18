package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "SpecialBuiltinMembers")
@SourceDebugExtension({"SMAP\nspecialBuiltinMembers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 specialBuiltinMembers.kt\norg/jetbrains/kotlin/load/java/SpecialBuiltinMembers\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class i0 {
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public static final String a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.t tVar) {
        kotlin.reflect.jvm.internal.impl.name.f fVar;
        CallableMemberDescriptor callableMemberDescriptorB = qv1.l.z(tVar) ? b(tVar) : null;
        if (callableMemberDescriptorB != null) {
            CallableMemberDescriptor callableMemberDescriptorK = DescriptorUtilsKt.k(callableMemberDescriptorB);
            if (callableMemberDescriptorK instanceof n0) {
                qv1.l.z(callableMemberDescriptorK);
                CallableMemberDescriptor callableMemberDescriptorB2 = DescriptorUtilsKt.b(DescriptorUtilsKt.k(callableMemberDescriptorK), h.a);
                if (callableMemberDescriptorB2 != null && (fVar = (kotlin.reflect.jvm.internal.impl.name.f) g.a.get(DescriptorUtilsKt.g(callableMemberDescriptorB2))) != null) {
                    return fVar.b();
                }
            } else if (callableMemberDescriptorK instanceof t0) {
                int i = c.l;
                LinkedHashMap linkedHashMap = SpecialGenericSignatures.i;
                String strB = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.b((t0) callableMemberDescriptorK);
                kotlin.reflect.jvm.internal.impl.name.f fVar2 = strB == null ? null : (kotlin.reflect.jvm.internal.impl.name.f) linkedHashMap.get(strB);
                if (fVar2 != null) {
                    return fVar2.b();
                }
            }
        }
        return null;
    }

    @Nullable
    public static final <T extends CallableMemberDescriptor> T b(@NotNull T t) {
        kotlin.jvm.internal.i.f(t, "<this>");
        if (!SpecialGenericSignatures.j.contains(t.getName()) && !g.d.contains(DescriptorUtilsKt.k(t).getName())) {
            return null;
        }
        if ((t instanceof n0) || (t instanceof m0)) {
            return (T) DescriptorUtilsKt.b(t, f0.a);
        }
        if (t instanceof t0) {
            return (T) DescriptorUtilsKt.b(t, g0.a);
        }
        return null;
    }

    @Nullable
    public static final <T extends CallableMemberDescriptor> T c(@NotNull T t) {
        kotlin.jvm.internal.i.f(t, "<this>");
        T t2 = (T) b(t);
        if (t2 != null) {
            return t2;
        }
        int i = f.l;
        kotlin.reflect.jvm.internal.impl.name.f name = t.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        if (f.b(name)) {
            return (T) DescriptorUtilsKt.b(t, h0.a);
        }
        return null;
    }

    public static final boolean d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull CallableMemberDescriptor specialCallableDescriptor) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        kotlin.jvm.internal.i.f(specialCallableDescriptor, "specialCallableDescriptor");
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = specialCallableDescriptor.d();
        kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD).n();
        kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
        for (kotlin.reflect.jvm.internal.impl.descriptors.d dVarJ = iw1.h.j(dVar); dVarJ != null; dVarJ = iw1.h.j(dVarJ)) {
            if (!(dVarJ instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c)) {
                kotlin.reflect.jvm.internal.impl.types.n0 n0VarN2 = dVarJ.n();
                if (n0VarN2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                s1 s1VarG = null;
                arrayDeque.add(new kotlin.reflect.jvm.internal.impl.types.checker.q(n0VarN2, null));
                e1 e1VarF0 = n0VarN.F0();
                while (!arrayDeque.isEmpty()) {
                    kotlin.reflect.jvm.internal.impl.types.checker.q qVar = (kotlin.reflect.jvm.internal.impl.types.checker.q) arrayDeque.poll();
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarH = qVar.a;
                    e1 e1VarF1 = e0VarH.F0();
                    if (e1VarF1 == null) {
                        kotlin.reflect.jvm.internal.impl.types.checker.r.a(3);
                        throw null;
                    }
                    if (e1VarF0 == null) {
                        kotlin.reflect.jvm.internal.impl.types.checker.r.a(4);
                        throw null;
                    }
                    if (e1VarF1.equals(e1VarF0)) {
                        boolean zG0 = e0VarH.G0();
                        for (kotlin.reflect.jvm.internal.impl.types.checker.q qVar2 = qVar.b; qVar2 != null; qVar2 = qVar2.b) {
                            kotlin.reflect.jvm.internal.impl.types.e0 e0Var = qVar2.a;
                            List<i1> listD0 = e0Var.D0();
                            if (!(listD0 instanceof Collection) || !listD0.isEmpty()) {
                                Iterator<T> it = listD0.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        e0VarH = TypeSubstitutor.e(g1.b.a(e0Var.F0(), e0Var.D0())).h(e0VarH, Variance.INVARIANT);
                                        break;
                                    }
                                    Variance varianceB = ((i1) it.next()).b();
                                    Variance variance = Variance.INVARIANT;
                                    if (varianceB != variance) {
                                        e0VarH = tw1.c.a(TypeSubstitutor.e(jw1.f.b(g1.b.a(e0Var.F0(), e0Var.D0()))).h(e0VarH, variance)).b;
                                        break;
                                    }
                                }
                            } else {
                                e0VarH = TypeSubstitutor.e(g1.b.a(e0Var.F0(), e0Var.D0())).h(e0VarH, Variance.INVARIANT);
                                break;
                            }
                            zG0 = zG0 || e0Var.G0();
                        }
                        e1 e1VarF2 = e0VarH.F0();
                        if (e1VarF2 == null) {
                            kotlin.reflect.jvm.internal.impl.types.checker.r.a(3);
                            throw null;
                        }
                        if (e1VarF2.equals(e1VarF0)) {
                            s1VarG = p1.g(e0VarH, zG0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + kotlin.reflect.jvm.internal.impl.types.checker.s.a(e1VarF2) + ", \n\nsupertype: " + kotlin.reflect.jvm.internal.impl.types.checker.s.a(e1VarF0) + " \n" + e1VarF2.equals(e1VarF0));
                    }
                    for (kotlin.reflect.jvm.internal.impl.types.e0 e0Var2 : e1VarF1.getSupertypes()) {
                        kotlin.jvm.internal.i.c(e0Var2);
                        arrayDeque.add(new kotlin.reflect.jvm.internal.impl.types.checker.q(e0Var2, qVar));
                    }
                }
                if (s1VarG != null) {
                    return !qv1.l.z(dVarJ);
                }
            }
        }
        return false;
    }
}
