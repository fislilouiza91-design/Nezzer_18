package dw1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ntypeEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1#2:262\n3550#3,7:263\n1740#3,3:270\n3550#3,7:273\n*S KotlinDebug\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n*L\n117#1:263,7\n143#1:270,3\n155#1:273,7\n*E\n"})
public final class g {

    public static final class a {

        @Nullable
        public final s1 a;
        public final int b;

        public a(@Nullable s1 s1Var, int i) {
            this.a = s1Var;
            this.b = i;
        }
    }

    public static final class b {

        @Nullable
        public final kotlin.reflect.jvm.internal.impl.types.n0 a;
        public final int b;
        public final boolean c;

        public b(@Nullable kotlin.reflect.jvm.internal.impl.types.n0 n0Var, int i, boolean z) {
            this.a = n0Var;
            this.b = i;
            this.c = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    public static b a(kotlin.reflect.jvm.internal.impl.types.n0 n0Var, dw1.b bVar, int i, TypeComponentPosition typeComponentPosition, boolean z, boolean z2) {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA;
        Boolean bool;
        kotlin.reflect.jvm.internal.impl.types.e1 e1VarF0;
        a aVar;
        kotlin.reflect.jvm.internal.impl.types.j1 j1VarJ;
        dw1.b bVar2 = bVar;
        ?? r4 = 0;
        kotlin.jvm.internal.i.f(typeComponentPosition, "<this>");
        TypeComponentPosition typeComponentPosition2 = TypeComponentPosition.INFLEXIBLE;
        boolean z3 = typeComponentPosition != typeComponentPosition2;
        boolean z4 = (z2 && z) ? false : true;
        s1 s1Var = null;
        if (!z3 && n0Var.D0().isEmpty()) {
            return new b(null, 1, false);
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = n0Var.F0().b();
        if (fVarB == null) {
            return new b(null, 1, false);
        }
        h hVar = (h) bVar2.invoke(Integer.valueOf(i));
        f fVar = n1.a;
        if (typeComponentPosition == typeComponentPosition2 || !(fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d)) {
            dVarA = null;
        } else if (hVar.b == MutabilityQualifier.READ_ONLY && typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
            kotlin.reflect.jvm.internal.impl.name.d dVarG = iw1.h.g(dVar);
            HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.c> map = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.j;
            if (map.containsKey(dVarG)) {
                kotlin.reflect.jvm.internal.impl.name.c cVar = map.get(iw1.h.g(dVar));
                if (cVar == null) {
                    throw new IllegalArgumentException("Given class " + dVar + " is not a mutable collection");
                }
                dVarA = DescriptorUtilsKt.e(dVar).j(cVar);
            } else if (hVar.b == MutabilityQualifier.MUTABLE) {
                dVarA = null;
            } else {
                dVarA = null;
            }
        } else if (hVar.b == MutabilityQualifier.MUTABLE || typeComponentPosition != TypeComponentPosition.FLEXIBLE_UPPER) {
            dVarA = null;
        } else {
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
            String str2 = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
            if (kotlin.reflect.jvm.internal.impl.builtins.jvm.c.k.containsKey(iw1.h.g(dVar2))) {
                dVarA = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(dVar2);
            } else {
                dVarA = null;
            }
        }
        if (typeComponentPosition == typeComponentPosition2) {
            bool = null;
        } else {
            NullabilityQualifier nullabilityQualifier = hVar.a;
            int i2 = nullabilityQualifier == null ? -1 : n1.a.a[nullabilityQualifier.ordinal()];
            if (i2 == 1) {
                bool = Boolean.TRUE;
            } else if (i2 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (dVarA == null || (e1VarF0 = dVarA.g()) == null) {
            e1VarF0 = n0Var.F0();
        }
        int i3 = i + 1;
        List<kotlin.reflect.jvm.internal.impl.types.i1> listD0 = n0Var.D0();
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters = e1VarF0.getParameters();
        kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = parameters;
        Iterator<T> it = listD0.iterator();
        Iterator<T> it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.s.m(listD0), kotlin.collections.s.m(list)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var = (kotlin.reflect.jvm.internal.impl.descriptors.z0) it2.next();
            kotlin.reflect.jvm.internal.impl.types.i1 i1Var = (kotlin.reflect.jvm.internal.impl.types.i1) next;
            if (!z4) {
                aVar = new a(s1Var, r4);
            } else if (!i1Var.a()) {
                aVar = b(i1Var.getType().I0(), bVar2, i3, z2);
            } else if (((h) bVar2.invoke(Integer.valueOf(i3))).a == NullabilityQualifier.FORCE_FLEXIBILITY) {
                s1 s1VarI0 = i1Var.getType().I0();
                aVar = new a(kotlin.reflect.jvm.internal.impl.types.h0.a(kotlin.reflect.jvm.internal.impl.types.a0.b(s1VarI0).J0(r4), kotlin.reflect.jvm.internal.impl.types.a0.c(s1VarI0).J0(true)), 1);
            } else {
                aVar = new a(null, 1);
            }
            i3 += aVar.b;
            s1 s1Var2 = aVar.a;
            if (s1Var2 != null) {
                Variance varianceB = i1Var.b();
                kotlin.jvm.internal.i.e(varianceB, "getProjectionKind(...)");
                j1VarJ = sw1.c.c(s1Var2, varianceB, z0Var);
            } else if (dVarA == null || i1Var.a()) {
                j1VarJ = dVarA != null ? p1.j(z0Var) : null;
            } else {
                kotlin.reflect.jvm.internal.impl.types.e0 type = i1Var.getType();
                kotlin.jvm.internal.i.e(type, "getType(...)");
                Variance varianceB2 = i1Var.b();
                kotlin.jvm.internal.i.e(varianceB2, "getProjectionKind(...)");
                j1VarJ = sw1.c.c(type, varianceB2, z0Var);
            }
            arrayList.add(j1VarJ);
            bVar2 = bVar;
            r4 = 0;
            s1Var = null;
        }
        int i4 = i3 - i;
        if (dVarA == null && bool == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((kotlin.reflect.jvm.internal.impl.types.i1) it3.next()) == null);
            }
            return new b(null, i4, false);
        }
        rv1.g annotations = n0Var.getAnnotations();
        f fVar2 = n1.b;
        if (dVarA == null) {
            fVar2 = null;
        }
        f fVar3 = n1.a;
        if (bool == null) {
            fVar3 = null;
        }
        ArrayList arrayListL = kotlin.collections.o.l(new rv1.g[]{annotations, fVar2, fVar3});
        int size = arrayListL.size();
        if (size == 0) {
            throw new IllegalStateException("At least one Annotations object expected");
        }
        kotlin.reflect.jvm.internal.impl.types.c1 c1VarB = kotlin.reflect.jvm.internal.impl.types.d1.b(size != 1 ? new rv1.n(kotlin.collections.y.i0(arrayListL)) : (rv1.g) kotlin.collections.y.Z(arrayListL));
        List<kotlin.reflect.jvm.internal.impl.types.i1> listD1 = n0Var.D0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listD1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(kotlin.collections.s.m(arrayList), kotlin.collections.s.m(listD1)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            kotlin.reflect.jvm.internal.impl.types.i1 i1Var2 = (kotlin.reflect.jvm.internal.impl.types.i1) it5.next();
            kotlin.reflect.jvm.internal.impl.types.i1 i1Var3 = (kotlin.reflect.jvm.internal.impl.types.i1) next2;
            if (i1Var3 != null) {
                i1Var2 = i1Var3;
            }
            arrayList2.add(i1Var2);
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarC = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarB, e1VarF0, arrayList2, bool != null ? bool.booleanValue() : n0Var.G0(), null);
        if (hVar.c) {
            n0VarC = new i(n0VarC);
        }
        return new b(n0VarC, i4, bool != null && hVar.d);
    }

    public static a b(s1 s1Var, dw1.b bVar, int i, boolean z) {
        s1 s1VarA;
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var;
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var2;
        s1 s1VarC = null;
        if (kotlin.reflect.jvm.internal.impl.types.i0.a(s1Var)) {
            return new a(null, 1);
        }
        if (!(s1Var instanceof kotlin.reflect.jvm.internal.impl.types.x)) {
            if (!(s1Var instanceof kotlin.reflect.jvm.internal.impl.types.n0)) {
                throw new NoWhenBranchMatchedException();
            }
            b bVarA = a((kotlin.reflect.jvm.internal.impl.types.n0) s1Var, bVar, i, TypeComponentPosition.INFLEXIBLE, false, z);
            boolean z2 = bVarA.c;
            s1 s1VarC2 = bVarA.a;
            if (z2) {
                s1VarC2 = r1.c(s1Var, s1VarC2);
            }
            return new a(s1VarC2, bVarA.b);
        }
        boolean z3 = s1Var instanceof aw1.j;
        kotlin.reflect.jvm.internal.impl.types.x xVar = (kotlin.reflect.jvm.internal.impl.types.x) s1Var;
        b bVarA2 = a(xVar.b, bVar, i, TypeComponentPosition.FLEXIBLE_LOWER, z3, z);
        b bVarA3 = a(xVar.c, bVar, i, TypeComponentPosition.FLEXIBLE_UPPER, z3, z);
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var3 = bVarA3.a;
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var4 = bVarA2.a;
        if (n0Var4 != null || n0Var3 != null) {
            if (bVarA2.c || bVarA3.c) {
                if (n0Var3 != null) {
                    if (n0Var4 == null) {
                        n0Var4 = n0Var3;
                    }
                    s1VarA = kotlin.reflect.jvm.internal.impl.types.h0.a(n0Var4, n0Var3);
                } else {
                    kotlin.jvm.internal.i.c(n0Var4);
                    s1VarA = n0Var4;
                }
                s1VarC = r1.c(s1Var, s1VarA);
            } else {
                kotlin.reflect.jvm.internal.impl.types.n0 n0Var5 = xVar.c;
                kotlin.reflect.jvm.internal.impl.types.n0 n0Var6 = xVar.b;
                if (z3) {
                    if (n0Var4 == null) {
                        n0Var = n0Var4;
                        n0Var2 = n0Var4;
                        n0Var2 = n0Var6;
                    }
                    if (n0Var3 == null) {
                        n0Var3 = n0Var5;
                    }
                    s1VarC = new aw1.j(n0Var2, n0Var3);
                } else {
                    if (n0Var4 == null) {
                        n0Var = n0Var6;
                    }
                    if (n0Var3 == null) {
                        n0Var3 = n0Var5;
                    }
                    s1VarC = kotlin.reflect.jvm.internal.impl.types.h0.a(n0Var, n0Var3);
                }
            }
        }
        return new a(s1VarC, bVarA2.b);
    }
}
