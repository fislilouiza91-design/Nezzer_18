package iw1;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.d1;
import kotlin.reflect.jvm.internal.impl.descriptors.g1;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ninlineClassesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 inlineClassesUtils.kt\norg/jetbrains/kotlin/resolve/InlineClassesUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1563#2:89\n1634#2,3:90\n1563#2:94\n1634#2,3:95\n1761#2,3:98\n1#3:93\n*S KotlinDebug\n*F\n+ 1 inlineClassesUtils.kt\norg/jetbrains/kotlin/resolve/InlineClassesUtilsKt\n*L\n38#1:89\n38#1:90,3\n54#1:94\n54#1:95,3\n65#1:98,3\n*E\n"})
public final class i {
    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmInline");
        cVar.b();
        kotlin.reflect.jvm.internal.impl.name.f fVarF = cVar.a.f();
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = kotlin.reflect.jvm.internal.impl.name.c.c;
        kotlin.reflect.jvm.internal.impl.name.c.a.a(fVarF).a.c();
    }

    public static final boolean a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        d1<n0> d1VarO;
        kotlin.jvm.internal.i.f(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof o0)) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarP = ((o0) callableMemberDescriptor).P();
        kotlin.jvm.internal.i.e(n0VarP, "getCorrespondingProperty(...)");
        if (n0VarP.J() != null) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = n0VarP.d();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD : null;
        if (dVar == null || (d1VarO = dVar.O()) == null) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.name.f name = n0VarP.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        return d1VarO.a(name);
    }

    public static final boolean b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        kotlin.jvm.internal.i.f(iVar, "<this>");
        return (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) && (((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar).O() instanceof kotlin.reflect.jvm.internal.impl.descriptors.u);
    }

    public static final boolean c(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (fVarB != null) {
            return b(fVarB);
        }
        return false;
    }

    public static final boolean d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        kotlin.jvm.internal.i.f(iVar, "<this>");
        return (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) && (((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar).O() instanceof a0);
    }

    public static final boolean e(@NotNull g1 g1Var) {
        if (g1Var.J() != null) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = g1Var.d();
        kotlin.reflect.jvm.internal.impl.name.f fVar = null;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD : null;
        if (dVar != null) {
            int i = DescriptorUtilsKt.a;
            d1<n0> d1VarO = dVar.O();
            kotlin.reflect.jvm.internal.impl.descriptors.u uVar = d1VarO instanceof kotlin.reflect.jvm.internal.impl.descriptors.u ? (kotlin.reflect.jvm.internal.impl.descriptors.u) d1VarO : null;
            if (uVar != null) {
                fVar = uVar.a;
            }
        }
        return kotlin.jvm.internal.i.a(fVar, g1Var.getName());
    }

    public static final boolean f(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        kotlin.jvm.internal.i.f(iVar, "<this>");
        return b(iVar) || d(iVar);
    }

    public static final boolean g(@NotNull e0 e0Var) {
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (fVarB != null) {
            return f(fVarB);
        }
        return false;
    }

    public static final boolean h(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        return (fVarB == null || !d(fVarB) || p1.e(e0Var)) ? false : true;
    }

    @Nullable
    public static final n0 i(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
        if (dVar != null) {
            int i = DescriptorUtilsKt.a;
            d1<n0> d1VarO = dVar.O();
            kotlin.reflect.jvm.internal.impl.descriptors.u uVar = d1VarO instanceof kotlin.reflect.jvm.internal.impl.descriptors.u ? (kotlin.reflect.jvm.internal.impl.descriptors.u) d1VarO : null;
            if (uVar != null) {
                return (n0) uVar.b;
            }
        }
        return null;
    }
}
