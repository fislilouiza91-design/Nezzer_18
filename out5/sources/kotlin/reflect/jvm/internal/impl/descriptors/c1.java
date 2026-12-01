package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ntypeParameterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n+ 2 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n16#2,2:101\n1563#3:103\n1634#3,3:104\n*S KotlinDebug\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n*L\n37#1:101,2\n42#1:103\n42#1:104,3\n*E\n"})
public final class c1 {
    public static final l0 a(kotlin.reflect.jvm.internal.impl.types.n0 n0Var, g gVar, int i) {
        if (gVar == null || qw1.i.f(gVar)) {
            return null;
        }
        int size = gVar.o().size() + i;
        if (gVar.w()) {
            List<kotlin.reflect.jvm.internal.impl.types.i1> listSubList = n0Var.D0().subList(i, size);
            i iVarD = gVar.d();
            return new l0(gVar, listSubList, a(n0Var, iVarD instanceof g ? (g) iVarD : null, size));
        }
        if (size != n0Var.D0().size()) {
            iw1.h.o(gVar);
        }
        return new l0(gVar, n0Var.D0().subList(i, n0Var.D0().size()), null);
    }

    @NotNull
    public static final List<z0> b(@NotNull g gVar) {
        List<z0> parameters;
        Object next;
        kotlin.reflect.jvm.internal.impl.types.e1 e1VarG;
        kotlin.jvm.internal.i.f(gVar, "<this>");
        List<z0> listO = gVar.o();
        kotlin.jvm.internal.i.e(listO, "getDeclaredTypeParameters(...)");
        if (!gVar.w() && !(gVar.d() instanceof a)) {
            return listO;
        }
        int i = DescriptorUtilsKt.a;
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.b bVar = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.b.a;
        List listL = kotlin.sequences.v.l(kotlin.sequences.v.i(kotlin.sequences.v.f(new kotlin.sequences.w(kotlin.sequences.v.e(kotlin.sequences.s.c(gVar, bVar), 1)), a1.a), b1.a));
        Iterator it = kotlin.sequences.v.e(kotlin.sequences.s.c(gVar, bVar), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof d));
        d dVar = (d) next;
        if (dVar != null && (e1VarG = dVar.g()) != null) {
            parameters = e1VarG.getParameters();
        }
        if (parameters == null) {
            parameters = EmptyList.INSTANCE;
        }
        if (listL.isEmpty() && parameters.isEmpty()) {
            List<z0> listO2 = gVar.o();
            kotlin.jvm.internal.i.e(listO2, "getDeclaredTypeParameters(...)");
            return listO2;
        }
        ArrayList<z0> arrayListV = kotlin.collections.y.V(listL, parameters);
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(arrayListV));
        for (z0 z0Var : arrayListV) {
            kotlin.jvm.internal.i.c(z0Var);
            arrayList.add(new b(z0Var, gVar, listO.size()));
        }
        return kotlin.collections.y.V(listO, arrayList);
    }
}
