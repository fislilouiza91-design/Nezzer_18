package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nfindClassInModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n1#1,66:1\n43#1,2:67\n*S KotlinDebug\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n23#1:67,2\n*E\n"})
public final class FindClassInModuleKt {
    @Nullable
    public static final d a(@NotNull z zVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.i.f(zVar, "<this>");
        kotlin.jvm.internal.i.f(classId, "classId");
        f fVarB = b(zVar, classId);
        if (fVarB instanceof d) {
            return (d) fVarB;
        }
        return null;
    }

    @Nullable
    public static final f b(@NotNull z zVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.i.f(zVar, "<this>");
        kotlin.jvm.internal.i.f(classId, "classId");
        iw1.r rVar = (iw1.r) zVar.A0(iw1.s.a);
        z zVarA = rVar != null ? rVar.a() : null;
        kotlin.reflect.jvm.internal.impl.name.c cVar = classId.b;
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = classId.a;
        if (zVarA == null) {
            j0 j0VarC0 = zVar.c0(cVar2);
            kotlin.reflect.jvm.internal.impl.name.d dVar = cVar.a;
            dVar.getClass();
            List<kotlin.reflect.jvm.internal.impl.name.f> listE = kotlin.reflect.jvm.internal.impl.name.d.e(dVar);
            f fVarE = ((nw1.a) j0VarC0.l()).e((kotlin.reflect.jvm.internal.impl.name.f) kotlin.collections.y.G(listE), NoLookupLocation.FROM_DESERIALIZATION);
            if (fVarE != null) {
                for (kotlin.reflect.jvm.internal.impl.name.f fVar : listE.subList(1, listE.size())) {
                    if (fVarE instanceof d) {
                        f fVarE2 = ((d) fVarE).N().e(fVar, NoLookupLocation.FROM_DESERIALIZATION);
                        fVarE = fVarE2 instanceof d ? (d) fVarE2 : null;
                        if (fVarE != null) {
                        }
                    }
                }
                return fVarE;
            }
        } else {
            j0 j0VarC1 = zVarA.c0(cVar2);
            kotlin.reflect.jvm.internal.impl.name.d dVar2 = cVar.a;
            dVar2.getClass();
            List<kotlin.reflect.jvm.internal.impl.name.f> listE2 = kotlin.reflect.jvm.internal.impl.name.d.e(dVar2);
            f fVarE3 = ((nw1.a) j0VarC1.l()).e((kotlin.reflect.jvm.internal.impl.name.f) kotlin.collections.y.G(listE2), NoLookupLocation.FROM_DESERIALIZATION);
            if (fVarE3 == null) {
                fVarE3 = null;
                break;
            }
            for (kotlin.reflect.jvm.internal.impl.name.f fVar2 : listE2.subList(1, listE2.size())) {
                if (fVarE3 instanceof d) {
                    f fVarE4 = ((d) fVarE3).N().e(fVar2, NoLookupLocation.FROM_DESERIALIZATION);
                    fVarE3 = fVarE4 instanceof d ? (d) fVarE4 : null;
                    if (fVarE3 != null) {
                    }
                }
                fVarE3 = null;
            }
            if (fVarE3 != null) {
                return fVarE3;
            }
            j0 j0VarC2 = zVar.c0(cVar2);
            kotlin.reflect.jvm.internal.impl.name.d dVar3 = cVar.a;
            dVar3.getClass();
            List<kotlin.reflect.jvm.internal.impl.name.f> listE3 = kotlin.reflect.jvm.internal.impl.name.d.e(dVar3);
            f fVarE5 = ((nw1.a) j0VarC2.l()).e((kotlin.reflect.jvm.internal.impl.name.f) kotlin.collections.y.G(listE3), NoLookupLocation.FROM_DESERIALIZATION);
            if (fVarE5 != null) {
                for (kotlin.reflect.jvm.internal.impl.name.f fVar3 : listE3.subList(1, listE3.size())) {
                    if (fVarE5 instanceof d) {
                        f fVarE6 = ((d) fVarE5).N().e(fVar3, NoLookupLocation.FROM_DESERIALIZATION);
                        fVarE5 = fVarE6 instanceof d ? (d) fVarE6 : null;
                        if (fVarE5 != null) {
                        }
                    }
                }
                return fVarE5;
            }
        }
        return null;
    }

    @NotNull
    public static final d c(@NotNull z zVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull c0 notFoundClasses) {
        kotlin.jvm.internal.i.f(zVar, "<this>");
        kotlin.jvm.internal.i.f(classId, "classId");
        kotlin.jvm.internal.i.f(notFoundClasses, "notFoundClasses");
        d dVarA = a(zVar, classId);
        return dVarA != null ? dVarA : notFoundClasses.a(classId, kotlin.sequences.v.l(kotlin.sequences.v.j(kotlin.sequences.s.c(classId, new PropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.jvm.internal.PropertyReference1
            public Object get(Object obj) {
                return ((kotlin.reflect.jvm.internal.impl.name.b) obj).e();
            }
        }), s.a)));
    }
}
