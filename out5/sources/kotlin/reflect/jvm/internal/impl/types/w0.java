package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStarProjectionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarProjectionImpl.kt\norg/jetbrains/kotlin/types/StarProjectionImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1563#2:102\n1634#2,3:103\n1563#2:106\n1634#2,3:107\n*S KotlinDebug\n*F\n+ 1 StarProjectionImpl.kt\norg/jetbrains/kotlin/types/StarProjectionImplKt\n*L\n66#1:102\n66#1:103,3\n73#1:106\n73#1:107,3\n*E\n"})
public final class w0 {
    public static final e0 a(ArrayList arrayList, List list, qv1.l lVar) {
        e0 e0VarJ = TypeSubstitutor.e(new v0(arrayList)).j((e0) kotlin.collections.y.G(list), Variance.OUT_VARIANCE);
        return e0VarJ == null ? lVar.o() : e0VarJ;
    }

    @NotNull
    public static final e0 b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var) {
        kotlin.jvm.internal.i.f(z0Var, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = z0Var.d();
        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
        if (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.g) {
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters = ((kotlin.reflect.jvm.internal.impl.descriptors.g) iVarD).g().getParameters();
            kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = parameters;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                e1 e1VarG = ((kotlin.reflect.jvm.internal.impl.descriptors.z0) it.next()).g();
                kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
                arrayList.add(e1VarG);
            }
            List<e0> upperBounds = z0Var.getUpperBounds();
            kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, DescriptorUtilsKt.e(z0Var));
        }
        if (!(iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.t)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> typeParameters = ((kotlin.reflect.jvm.internal.impl.descriptors.t) iVarD).getTypeParameters();
        kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            e1 e1VarG2 = ((kotlin.reflect.jvm.internal.impl.descriptors.z0) it2.next()).g();
            kotlin.jvm.internal.i.e(e1VarG2, "getTypeConstructor(...)");
            arrayList2.add(e1VarG2);
        }
        List<e0> upperBounds2 = z0Var.getUpperBounds();
        kotlin.jvm.internal.i.e(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, DescriptorUtilsKt.e(z0Var));
    }
}
