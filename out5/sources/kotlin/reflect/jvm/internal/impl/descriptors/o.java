package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ndescriptorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,113:1\n1#2:114\n19#3:115\n*S KotlinDebug\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n*L\n38#1:115\n*E\n"})
public final class o {
    @Nullable
    public static final f a(@NotNull i iVar) {
        kotlin.jvm.internal.i.f(iVar, "<this>");
        i iVarD = iVar.d();
        if (iVarD == null || (iVar instanceof d0)) {
            return null;
        }
        if (!(iVarD.d() instanceof d0)) {
            return a(iVarD);
        }
        if (iVarD instanceof f) {
            return (f) iVarD;
        }
        return null;
    }

    @Nullable
    public static final d b(@NotNull tv1.h0 h0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull NoLookupLocation lookupLocation) {
        nw1.j jVarN;
        kotlin.jvm.internal.i.f(h0Var, "<this>");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        kotlin.jvm.internal.i.f(lookupLocation, "lookupLocation");
        kotlin.reflect.jvm.internal.impl.name.d dVar = fqName.a;
        if (!dVar.c()) {
            f fVarE = ((nw1.a) h0Var.c0(fqName.b()).l()).e(dVar.f(), lookupLocation);
            d dVar2 = fVarE instanceof d ? (d) fVarE : null;
            if (dVar2 != null) {
                return dVar2;
            }
            d dVarB = b(h0Var, fqName.b(), lookupLocation);
            f fVarE2 = (dVarB == null || (jVarN = dVarB.N()) == null) ? null : jVarN.e(dVar.f(), lookupLocation);
            if (fVarE2 instanceof d) {
                return (d) fVarE2;
            }
        }
        return null;
    }
}
