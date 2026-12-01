package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import iw1.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import nw1.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.l;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1563#2:69\n1634#2,3:70\n*S KotlinDebug\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n*L\n40#1:69\n40#1:70,3\n*E\n"})
public final class g {
    @NotNull
    public static final ArrayList a(@NotNull List list, @NotNull Collection oldValueParameters, @NotNull t tVar) {
        i.f(oldValueParameters, "oldValueParameters");
        list.size();
        oldValueParameters.size();
        ArrayList<Pair> arrayListO0 = y.o0(list, oldValueParameters);
        ArrayList arrayList = new ArrayList(s.m(arrayListO0));
        for (Pair pair : arrayListO0) {
            e0 e0Var = (e0) pair.component1();
            f1 f1Var = (f1) pair.component2();
            int index = f1Var.getIndex();
            rv1.g annotations = f1Var.getAnnotations();
            kotlin.reflect.jvm.internal.impl.name.f name = f1Var.getName();
            i.e(name, "getName(...)");
            boolean zT0 = f1Var.t0();
            boolean zI0 = f1Var.i0();
            boolean zG0 = f1Var.g0();
            e0 e0VarF = f1Var.n0() != null ? DescriptorUtilsKt.j(tVar).j().f(e0Var) : null;
            u0 u0VarF = f1Var.f();
            i.e(u0VarF, "getSource(...)");
            arrayList.add(new x0(tVar, null, index, annotations, name, e0Var, zT0, zI0, zG0, e0VarF, u0VarF));
        }
        return arrayList;
    }

    @Nullable
    public static final o0 b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar2;
        i.f(dVar, "<this>");
        int i = DescriptorUtilsKt.a;
        Iterator<e0> it = dVar.n().F0().getSupertypes().iterator();
        while (true) {
            if (!it.hasNext()) {
                dVar2 = null;
                break;
            }
            e0 next = it.next();
            if (!l.x(next)) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = next.F0().b();
                int i2 = h.a;
                if (h.n(fVarB, ClassKind.CLASS) || h.n(fVarB, ClassKind.ENUM_CLASS)) {
                    i.d(fVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    dVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
                    break;
                }
            }
        }
        if (dVar2 == null) {
            return null;
        }
        j jVarD0 = dVar2.d0();
        o0 o0Var = jVarD0 instanceof o0 ? (o0) jVarD0 : null;
        return o0Var == null ? b(dVar2) : o0Var;
    }
}
