package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import iw1.h;
import java.util.Collection;
import kotlin.collections.o;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.g;
import kotlin.reflect.jvm.internal.impl.descriptors.j;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.sequences.s;
import kotlin.sequences.v;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDescriptorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorUtils.kt\norg/jetbrains/kotlin/resolve/descriptorUtil/DescriptorUtilsKt\n+ 2 ClassKind.kt\norg/jetbrains/kotlin/descriptors/ClassKindKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,466:1\n34#2:467\n827#3:468\n855#3,2:469\n1617#3,9:471\n1869#3:480\n1870#3:482\n1626#3:483\n827#3:484\n855#3,2:485\n827#3:489\n855#3,2:490\n360#3,7:493\n1761#3,3:500\n2746#3,3:503\n1563#3:506\n1634#3,3:507\n1#4:481\n1#4:492\n1310#5,2:487\n*S KotlinDebug\n*F\n+ 1 DescriptorUtils.kt\norg/jetbrains/kotlin/resolve/descriptorUtil/DescriptorUtilsKt\n*L\n148#1:467\n167#1:468\n167#1:469,2\n168#1:471,9\n168#1:480\n168#1:482\n168#1:483\n175#1:484\n175#1:485,2\n233#1:489\n233#1:490,2\n303#1:493,7\n449#1:500,3\n455#1:503,3\n208#1:506\n208#1:507,3\n168#1:481\n226#1:487,2\n*E\n"})
public final class DescriptorUtilsKt {
    public static final /* synthetic */ int a = 0;

    static {
        f.i("value");
    }

    public static final boolean a(@NotNull f1 f1Var) {
        i.f(f1Var, "<this>");
        Boolean boolD = xw1.b.d(q.b(f1Var), a.a, DescriptorUtilsKt$declaresOrInheritsDefaultValue$2.INSTANCE);
        i.e(boolD, "ifAny(...)");
        return boolD.booleanValue();
    }

    public static CallableMemberDescriptor b(CallableMemberDescriptor callableMemberDescriptor, l lVar) {
        i.f(callableMemberDescriptor, "<this>");
        return (CallableMemberDescriptor) xw1.b.b(q.b(callableMemberDescriptor), new c(), new e(lVar, new Ref$ObjectRef()));
    }

    @Nullable
    public static final kotlin.reflect.jvm.internal.impl.name.c c(@NotNull j jVar) {
        i.f(jVar, "<this>");
        kotlin.reflect.jvm.internal.impl.name.d dVarH = h(jVar);
        if (!dVarH.d()) {
            dVarH = null;
        }
        if (dVarH != null) {
            return dVarH.g();
        }
        return null;
    }

    @Nullable
    public static final kotlin.reflect.jvm.internal.impl.descriptors.d d(@NotNull rv1.c cVar) {
        i.f(cVar, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = cVar.getType().F0().b();
        if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
        }
        return null;
    }

    @NotNull
    public static final qv1.l e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        i.f(iVar, "<this>");
        return j(iVar).j();
    }

    @Nullable
    public static final kotlin.reflect.jvm.internal.impl.name.b f(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD;
        kotlin.reflect.jvm.internal.impl.name.b bVarF;
        if (fVar == null || (iVarD = fVar.d()) == null) {
            return null;
        }
        if (iVarD instanceof d0) {
            kotlin.reflect.jvm.internal.impl.name.c cVarC = ((d0) iVarD).c();
            f name = fVar.getName();
            i.e(name, "getName(...)");
            return new kotlin.reflect.jvm.internal.impl.name.b(cVarC, name);
        }
        if (!(iVarD instanceof g) || (bVarF = f((kotlin.reflect.jvm.internal.impl.descriptors.f) iVarD)) == null) {
            return null;
        }
        f name2 = fVar.getName();
        i.e(name2, "getName(...)");
        return bVarF.d(name2);
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c g(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        i.f(iVar, "<this>");
        kotlin.reflect.jvm.internal.impl.name.c cVarH = h.h(iVar);
        return cVarH != null ? cVarH : h.g(iVar.d()).a(iVar.getName()).g();
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.d h(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        i.f(iVar, "<this>");
        kotlin.reflect.jvm.internal.impl.name.d dVarG = h.g(iVar);
        i.e(dVarG, "getFqName(...)");
        return dVarG;
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.types.checker.f.a i(@NotNull z zVar) {
        i.f(zVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.f.a.a;
    }

    @NotNull
    public static final z j(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        i.f(iVar, "<this>");
        z zVarD = h.d(iVar);
        i.e(zVarD, "getContainingModule(...)");
        return zVarD;
    }

    @NotNull
    public static final CallableMemberDescriptor k(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        i.f(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof m0)) {
            return callableMemberDescriptor;
        }
        n0 n0VarP = ((m0) callableMemberDescriptor).P();
        i.e(n0VarP, "getCorrespondingProperty(...)");
        return n0VarP;
    }

    @NotNull
    public static final kotlin.sequences.f l(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        i.f(callableMemberDescriptor, "<this>");
        kotlin.sequences.i iVarI = o.i(new CallableMemberDescriptor[]{callableMemberDescriptor});
        Collection<? extends CallableMemberDescriptor> collectionK = callableMemberDescriptor.k();
        i.e(collectionK, "getOverriddenDescriptors(...)");
        return s.b(o.i(new kotlin.sequences.i[]{iVarI, v.i(y.y(collectionK), new d())}));
    }
}
