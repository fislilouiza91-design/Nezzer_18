package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKotlinTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeFactory.kt\norg/jetbrains/kotlin/types/KotlinTypeFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n"})
public final class h0 {
    @JvmStatic
    @NotNull
    public static final s1 a(@NotNull n0 lowerBound, @NotNull n0 upperBound) {
        kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.i.f(upperBound, "upperBound");
        return lowerBound.equals(upperBound) ? lowerBound : new y(lowerBound, upperBound);
    }

    @JvmStatic
    @NotNull
    public static final n0 b(@NotNull c1 attributes, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d descriptor, @NotNull List<? extends i1> arguments) {
        kotlin.jvm.internal.i.f(attributes, "attributes");
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        e1 e1VarG = descriptor.g();
        kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
        return c(attributes, e1VarG, arguments, false, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final n0 c(@NotNull c1 attributes, @NotNull e1 constructor, @NotNull List<? extends i1> arguments, boolean z, @Nullable kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        nw1.j jVarA;
        tv1.d0 d0Var;
        kotlin.jvm.internal.i.f(attributes, "attributes");
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z && constructor.b() != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = constructor.b();
            kotlin.jvm.internal.i.c(fVarB);
            n0 n0VarN = fVarB.n();
            kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
            return n0VarN;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = constructor.b();
        if (fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) {
            jVarA = ((kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB2).n().l();
        } else if (fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = DescriptorUtilsKt.i(DescriptorUtilsKt.j(fVarB2));
            }
            if (arguments.isEmpty()) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB2;
                kotlin.jvm.internal.i.f(dVar, "<this>");
                kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                d0Var = dVar instanceof tv1.d0 ? (tv1.d0) dVar : null;
                if (d0Var == null || (jVarA = d0Var.a0(kotlinTypeRefiner)) == null) {
                    jVarA = dVar.Q();
                    kotlin.jvm.internal.i.e(jVarA, "getUnsubstitutedMemberScope(...)");
                }
            } else {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB2;
                l1 l1VarA = g1.b.a(constructor, arguments);
                kotlin.jvm.internal.i.f(dVar2, "<this>");
                kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                d0Var = dVar2 instanceof tv1.d0 ? (tv1.d0) dVar2 : null;
                if (d0Var == null || (jVarA = d0Var.Z(l1VarA, kotlinTypeRefiner)) == null) {
                    jVarA = dVar2.h0(l1VarA);
                    kotlin.jvm.internal.i.e(jVarA, "getMemberScope(...)");
                }
            }
        } else if (fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.y0) {
            jVarA = qw1.i.a(ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, true, ((kotlin.reflect.jvm.internal.impl.descriptors.y0) fVarB2).getName().a);
        } else {
            if (!(constructor instanceof d0)) {
                throw new IllegalStateException("Unsupported classifier: " + fVarB2 + " for constructor: " + constructor);
            }
            jVarA = nw1.u.a.a("member scope for intersection type", ((d0) constructor).b);
        }
        return f(attributes, constructor, arguments, z, jVarA, new f0(constructor, arguments, attributes, z));
    }

    public static n0 d(n0 baseType, e1 e1Var) {
        c1 annotations = baseType.E0();
        List<i1> arguments = baseType.D0();
        boolean zG0 = baseType.G0();
        kotlin.jvm.internal.i.f(baseType, "baseType");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        return c(annotations, e1Var, arguments, zG0, null);
    }

    @JvmStatic
    @NotNull
    public static final n0 e(@NotNull List arguments, @NotNull c1 attributes, @NotNull e1 constructor, @NotNull nw1.j memberScope, boolean z) {
        kotlin.jvm.internal.i.f(attributes, "attributes");
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        kotlin.jvm.internal.i.f(memberScope, "memberScope");
        o0 o0Var = new o0(constructor, arguments, z, memberScope, new g0(arguments, attributes, constructor, memberScope, z));
        return attributes.isEmpty() ? o0Var : new p0(o0Var, attributes);
    }

    @JvmStatic
    @NotNull
    public static final n0 f(@NotNull c1 attributes, @NotNull e1 constructor, @NotNull List<? extends i1> arguments, boolean z, @NotNull nw1.j memberScope, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.types.checker.f, ? extends n0> lVar) {
        kotlin.jvm.internal.i.f(attributes, "attributes");
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        kotlin.jvm.internal.i.f(memberScope, "memberScope");
        o0 o0Var = new o0(constructor, arguments, z, memberScope, lVar);
        return attributes.isEmpty() ? o0Var : new p0(o0Var, attributes);
    }
}
