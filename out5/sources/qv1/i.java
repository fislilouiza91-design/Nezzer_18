package qv1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.constants.v;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.d1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nfunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n1#2:302\n1563#3:303\n1634#3,3:304\n230#3,2:307\n1563#3:309\n1634#3,3:310\n1563#3:313\n1634#3,3:314\n1604#3,4:317\n*S KotlinDebug\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n*L\n160#1:303\n160#1:304,3\n195#1:307,2\n200#1:309\n200#1:310,3\n222#1:313\n222#1:314,3\n225#1:317,4\n*E\n"})
public final class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        rv1.c cVarI = e0Var.getAnnotations().i(n.a.q);
        if (cVarI == null) {
            return 0;
        }
        kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) i0.f(cVarI.a(), n.e);
        kotlin.jvm.internal.i.d(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.n) gVar).a).intValue();
    }

    @JvmOverloads
    @NotNull
    public static final n0 b(@NotNull l lVar, @NotNull rv1.g gVar, @Nullable e0 e0Var, @NotNull List contextReceiverTypes, @NotNull ArrayList arrayList, @NotNull e0 e0Var2, boolean z) {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarK;
        kotlin.jvm.internal.i.f(contextReceiverTypes, "contextReceiverTypes");
        ArrayList arrayList2 = new ArrayList(contextReceiverTypes.size() + arrayList.size() + (e0Var != null ? 1 : 0) + 1);
        List list = contextReceiverTypes;
        ArrayList arrayList3 = new ArrayList(s.m(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(sw1.c.a((e0) it.next()));
        }
        arrayList2.addAll(arrayList3);
        xw1.a.a(arrayList2, e0Var != null ? sw1.c.a(e0Var) : null);
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            rv1.g hVar = rv1.g.a.a;
            if (!zHasNext) {
                arrayList2.add(sw1.c.a(e0Var2));
                int size = contextReceiverTypes.size() + arrayList.size() + (e0Var == null ? 0 : 1);
                if (z) {
                    dVarK = lVar.v(size);
                } else {
                    kotlin.reflect.jvm.internal.impl.name.f fVar = n.a;
                    dVarK = lVar.k("Function" + size);
                }
                if (e0Var != null) {
                    kotlin.reflect.jvm.internal.impl.name.c cVar = n.a.p;
                    if (!gVar.S(cVar)) {
                        ArrayList arrayListU = y.U(gVar, new rv1.k(lVar, cVar, i0.e()));
                        gVar = arrayListU.isEmpty() ? hVar : new rv1.h(arrayListU);
                    }
                }
                if (!contextReceiverTypes.isEmpty()) {
                    int size2 = contextReceiverTypes.size();
                    kotlin.reflect.jvm.internal.impl.name.c cVar2 = n.a.q;
                    if (!gVar.S(cVar2)) {
                        ArrayList arrayListU2 = y.U(gVar, new rv1.k(lVar, cVar2, h0.b(new Pair(n.e, new kotlin.reflect.jvm.internal.impl.resolve.constants.n(size2)))));
                        if (!arrayListU2.isEmpty()) {
                            hVar = new rv1.h(arrayListU2);
                        }
                        gVar = hVar;
                    }
                }
                return kotlin.reflect.jvm.internal.impl.types.h0.b(d1.b(gVar), dVarK, arrayList2);
            }
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            arrayList2.add(sw1.c.a((e0) next));
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final kotlin.reflect.jvm.internal.impl.name.f c(@NotNull e0 e0Var) {
        String str;
        rv1.c cVarI = e0Var.getAnnotations().i(n.a.r);
        if (cVarI != null) {
            Object objA0 = y.a0(cVarI.a().values());
            v vVar = objA0 instanceof v ? (v) objA0 : null;
            if (vVar != null && (str = (String) vVar.a) != null) {
                if (!kotlin.reflect.jvm.internal.impl.name.f.j(str)) {
                    str = null;
                }
                if (str != null) {
                    return kotlin.reflect.jvm.internal.impl.name.f.i(str);
                }
            }
        }
        return null;
    }

    @NotNull
    public static final List<e0> d(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        h(e0Var);
        int iA = a(e0Var);
        if (iA == 0) {
            return EmptyList.INSTANCE;
        }
        List<i1> listSubList = e0Var.D0().subList(0, iA);
        ArrayList arrayList = new ArrayList(s.m(listSubList));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((i1) it.next()).getType());
        }
        return arrayList;
    }

    @Nullable
    public static final kotlin.reflect.jvm.internal.impl.builtins.functions.e e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
        if (!(fVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) || !l.J(fVar)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.d dVarH = DescriptorUtilsKt.h(fVar);
        if (!dVarH.d() || dVarH.c()) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.builtins.functions.f fVar2 = kotlin.reflect.jvm.internal.impl.builtins.functions.f.c;
        kotlin.reflect.jvm.internal.impl.name.c cVarB = dVarH.g().b();
        String strB = dVarH.f().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        fVar2.getClass();
        kotlin.reflect.jvm.internal.impl.builtins.functions.f.a aVarA = fVar2.a(strB, cVarB);
        if (aVarA != null) {
            return aVarA.a;
        }
        return null;
    }

    @Nullable
    public static final e0 f(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        h(e0Var);
        if (e0Var.getAnnotations().i(n.a.p) == null) {
            return null;
        }
        return e0Var.D0().get(a(e0Var)).getType();
    }

    @NotNull
    public static final List<i1> g(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        h(e0Var);
        List<i1> listD0 = e0Var.D0();
        return listD0.subList(((!h(e0Var) || e0Var.getAnnotations().i(n.a.p) == null) ? 0 : 1) + a(e0Var), listD0.size() - 1);
    }

    public static final boolean h(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (fVarB == null) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.builtins.functions.e eVarE = e(fVarB);
        return kotlin.jvm.internal.i.a(eVarE, kotlin.reflect.jvm.internal.impl.builtins.functions.e.a.c) || kotlin.jvm.internal.i.a(eVarE, kotlin.reflect.jvm.internal.impl.builtins.functions.e.d.c);
    }

    public static final boolean i(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        return kotlin.jvm.internal.i.a(fVarB != null ? e(fVarB) : null, kotlin.reflect.jvm.internal.impl.builtins.functions.e.d.c);
    }
}
