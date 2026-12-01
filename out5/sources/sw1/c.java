package sw1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a0;
import kotlin.collections.c0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.d;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.g;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.d1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.u0;
import kotlin.reflect.jvm.internal.impl.types.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,390:1\n245#1,14:415\n260#1:433\n249#1,12:434\n245#1,14:446\n260#1:464\n249#1,12:465\n256#1,3:483\n260#1:490\n256#1,3:491\n260#1:498\n256#1,3:499\n260#1:506\n381#1:532\n381#1:533\n381#1:534\n1761#2,3:391\n1563#2:394\n1634#2,3:395\n1617#2,9:399\n1869#2:408\n1870#2:410\n1626#2:411\n774#2:412\n865#2,2:413\n1563#2:429\n1634#2,3:430\n1563#2:460\n1634#2,3:461\n1761#2,3:477\n1761#2,3:480\n1563#2:486\n1634#2,3:487\n1563#2:494\n1634#2,3:495\n1563#2:502\n1634#2,3:503\n1563#2:507\n1634#2,3:508\n1563#2:511\n1634#2,3:512\n1761#2,3:515\n295#2,2:518\n1563#2:520\n1634#2,3:521\n1563#2:524\n1634#2,3:525\n1563#2:528\n1634#2,3:529\n1#3:398\n1#3:409\n*S KotlinDebug\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n184#1:415,14\n184#1:433\n184#1:434,12\n185#1:446,14\n185#1:464\n185#1:465,12\n248#1:483,3\n248#1:490\n249#1:491,3\n249#1:498\n251#1:499,3\n251#1:506\n373#1:532\n376#1:533\n379#1:534\n80#1:391,3\n131#1:394\n131#1:395,3\n167#1:399,9\n167#1:408\n167#1:410\n167#1:411\n173#1:412\n173#1:413,2\n184#1:429\n184#1:430,3\n185#1:460\n185#1:461,3\n223#1:477,3\n235#1:480,3\n248#1:486\n248#1:487,3\n249#1:494\n249#1:495,3\n251#1:502\n251#1:503,3\n258#1:507\n258#1:508,3\n265#1:511\n265#1:512,3\n291#1:515,3\n298#1:518,2\n308#1:520\n308#1:521,3\n327#1:524\n327#1:525,3\n335#1:528\n335#1:529,3\n167#1:409\n*E\n"})
public final class c {
    @NotNull
    public static final k1 a(@NotNull e0 e0Var) {
        i.f(e0Var, "<this>");
        return new k1(e0Var);
    }

    public static final boolean b(e0 e0Var, e1 e1Var, Set<? extends z0> set) {
        boolean zB;
        if (i.a(e0Var.F0(), e1Var)) {
            return true;
        }
        f fVarB = e0Var.F0().b();
        g gVar = fVarB instanceof g ? (g) fVarB : null;
        List<z0> listO = gVar != null ? gVar.o() : null;
        Iterable iterableN0 = y.n0(e0Var.D0());
        if (!(iterableN0 instanceof Collection) || !((Collection) iterableN0).isEmpty()) {
            Iterator it = iterableN0.iterator();
            do {
                c0 c0Var = (c0) it;
                if (c0Var.a.hasNext()) {
                    a0 a0Var = (a0) c0Var.next();
                    int i = a0Var.a;
                    i1 i1Var = (i1) a0Var.b;
                    z0 z0Var = listO != null ? (z0) y.J(i, listO) : null;
                    if ((z0Var == null || set == null || !set.contains(z0Var)) && !i1Var.a()) {
                        e0 type = i1Var.getType();
                        i.e(type, "getType(...)");
                        zB = b(type, e1Var, set);
                    } else {
                        zB = false;
                    }
                }
            } while (!zB);
            return true;
        }
        return false;
    }

    @NotNull
    public static final k1 c(@NotNull e0 type, @NotNull Variance projectionKind, @Nullable z0 z0Var) {
        i.f(type, "type");
        i.f(projectionKind, "projectionKind");
        if ((z0Var != null ? z0Var.i() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new k1(type, projectionKind);
    }

    public static final void d(e0 e0Var, n0 n0Var, LinkedHashSet linkedHashSet, Set set) {
        f fVarB = e0Var.F0().b();
        if (fVarB instanceof z0) {
            if (!i.a(e0Var.F0(), n0Var.F0())) {
                linkedHashSet.add(fVarB);
                return;
            }
            for (e0 e0Var2 : ((z0) fVarB).getUpperBounds()) {
                i.c(e0Var2);
                d(e0Var2, n0Var, linkedHashSet, set);
            }
            return;
        }
        f fVarB2 = e0Var.F0().b();
        g gVar = fVarB2 instanceof g ? (g) fVarB2 : null;
        List<z0> listO = gVar != null ? gVar.o() : null;
        int i = 0;
        for (i1 i1Var : e0Var.D0()) {
            int i2 = i + 1;
            z0 z0Var = listO != null ? (z0) y.J(i, listO) : null;
            if ((z0Var == null || set == null || !set.contains(z0Var)) && !i1Var.a() && !y.A(linkedHashSet, i1Var.getType().F0().b()) && !i.a(i1Var.getType().F0(), n0Var.F0())) {
                e0 type = i1Var.getType();
                i.e(type, "getType(...)");
                d(type, n0Var, linkedHashSet, set);
            }
            i = i2;
        }
    }

    @NotNull
    public static final l e(@NotNull e0 e0Var) {
        i.f(e0Var, "<this>");
        l lVarJ = e0Var.F0().j();
        i.e(lVarJ, "getBuiltIns(...)");
        return lVarJ;
    }

    @NotNull
    public static final e0 f(@NotNull z0 z0Var) {
        Object obj;
        List<e0> upperBounds = z0Var.getUpperBounds();
        i.e(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<e0> upperBounds2 = z0Var.getUpperBounds();
        i.e(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            f fVarB = ((e0) next).F0().b();
            d dVar = fVarB instanceof d ? (d) fVarB : null;
            if (dVar != null && dVar.getKind() != ClassKind.INTERFACE && dVar.getKind() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        e0 e0Var = (e0) obj;
        if (e0Var != null) {
            return e0Var;
        }
        List<e0> upperBounds3 = z0Var.getUpperBounds();
        i.e(upperBounds3, "getUpperBounds(...)");
        Object objG = y.G(upperBounds3);
        i.e(objG, "first(...)");
        return (e0) objG;
    }

    @JvmOverloads
    public static final boolean g(@NotNull z0 typeParameter, @Nullable e1 e1Var, @Nullable Set<? extends z0> set) {
        i.f(typeParameter, "typeParameter");
        List<e0> upperBounds = typeParameter.getUpperBounds();
        i.e(upperBounds, "getUpperBounds(...)");
        List<e0> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (e0 e0Var : list) {
            i.c(e0Var);
            if (b(e0Var, typeParameter.n().F0(), set) && (e1Var == null || i.a(e0Var.F0(), e1Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean h(z0 z0Var, e1 e1Var, int i) {
        if ((i & 2) != 0) {
            e1Var = null;
        }
        return g(z0Var, e1Var, null);
    }

    public static final boolean i(@NotNull e0 e0Var, @NotNull e0 superType) {
        i.f(superType, "superType");
        return kotlin.reflect.jvm.internal.impl.types.checker.d.a.d(e0Var, superType);
    }

    @NotNull
    public static final s1 j(@NotNull e0 e0Var) {
        i.f(e0Var, "<this>");
        s1 s1VarG = p1.g(e0Var, true);
        i.e(s1VarG, "makeNullable(...)");
        return s1VarG;
    }

    @NotNull
    public static final e0 k(@NotNull e0 e0Var, @NotNull rv1.g gVar) {
        return (e0Var.getAnnotations().isEmpty() && gVar.isEmpty()) ? e0Var : e0Var.I0().L0(d1.a(e0Var.E0(), gVar));
    }

    @NotNull
    public static final s1 l(@NotNull e0 e0Var) {
        n0 n0Var;
        s1 s1VarD;
        i.f(e0Var, "<this>");
        s1 s1VarI0 = e0Var.I0();
        if (s1VarI0 instanceof x) {
            x xVar = (x) s1VarI0;
            n0 n0VarD = xVar.b;
            if (!n0VarD.F0().getParameters().isEmpty() && n0VarD.F0().b() != null) {
                List<z0> parameters = n0VarD.F0().getParameters();
                i.e(parameters, "getParameters(...)");
                List<z0> list = parameters;
                ArrayList arrayList = new ArrayList(s.m(list));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new u0((z0) it.next()));
                }
                n0VarD = n1.d(n0VarD, arrayList, null, 2);
            }
            n0 n0VarD2 = xVar.c;
            if (!n0VarD2.F0().getParameters().isEmpty() && n0VarD2.F0().b() != null) {
                List<z0> parameters2 = n0VarD2.F0().getParameters();
                i.e(parameters2, "getParameters(...)");
                List<z0> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(s.m(list2));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new u0((z0) it2.next()));
                }
                n0VarD2 = n1.d(n0VarD2, arrayList2, null, 2);
            }
            s1VarD = h0.a(n0VarD, n0VarD2);
        } else {
            if (!(s1VarI0 instanceof n0)) {
                throw new NoWhenBranchMatchedException();
            }
            n0Var = (n0) s1VarI0;
            if (!n0Var.F0().getParameters().isEmpty() && n0Var.F0().b() != null) {
                s1VarD = n0Var;
                s1VarD = n0Var;
                List<z0> parameters3 = n0Var.F0().getParameters();
                i.e(parameters3, "getParameters(...)");
                List<z0> list3 = parameters3;
                ArrayList arrayList3 = new ArrayList(s.m(list3));
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new u0((z0) it3.next()));
                }
                s1VarD = n1.d(n0Var, arrayList3, null, 2);
            }
        }
        s1VarD = n0Var;
        s1VarD = n0Var;
        s1VarD = n0Var;
        return r1.b(s1VarD, s1VarI0);
    }
}
