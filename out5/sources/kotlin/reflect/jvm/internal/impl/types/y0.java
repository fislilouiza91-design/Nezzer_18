package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeAliasExpander.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1#2:279\n1634#3,3:280\n1573#3:283\n1604#3,4:284\n1573#3:288\n1604#3,4:289\n1878#3,3:293\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n*L\n148#1:280,3\n197#1:283\n197#1:284,4\n232#1:288\n232#1:289,4\n249#1:293,3\n*E\n"})
public final class y0 {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static c1 b(s1 s1Var, c1 c1Var) {
        j jVarA;
        if (i0.a(s1Var)) {
            return s1Var.E0();
        }
        c1 other = s1Var.E0();
        c1Var.getClass();
        kotlin.jvm.internal.i.f(other, "other");
        if (c1Var.isEmpty() && other.isEmpty()) {
            return c1Var;
        }
        ArrayList arrayList = new ArrayList();
        Collection<Integer> collectionValues = c1.b.a.values();
        kotlin.jvm.internal.i.e(collectionValues, "<get-values>(...)");
        Iterator<Integer> it = collectionValues.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            a1 a1Var = (a1) c1Var.a.get(iIntValue);
            a1 a1Var2 = (a1) other.a.get(iIntValue);
            if (a1Var == null) {
                jVarA = a1Var2 != null ? a1Var2.a(a1Var) : null;
            } else {
                jVarA = a1Var.a(a1Var2);
            }
            xw1.a.a(arrayList, jVarA);
        }
        return c1.a.a(arrayList);
    }

    public final void a(rv1.g gVar, rv1.g gVar2) {
        HashSet hashSet = new HashSet();
        Iterator<rv1.c> it = gVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().c());
        }
        Iterator<rv1.c> it2 = gVar2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(it2.next().c());
        }
    }

    public final n0 c(z0 z0Var, c1 c1Var, boolean z, int i, boolean z2) {
        Variance variance = Variance.INVARIANT;
        kotlin.reflect.jvm.internal.impl.descriptors.y0 y0Var = z0Var.b;
        i1 i1VarD = d(new k1(y0Var.l0(), variance), z0Var, null, i);
        e0 type = i1VarD.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        n0 n0VarA = n1.a(type);
        if (i0.a(n0VarA)) {
            return n0VarA;
        }
        i1VarD.b();
        a(n0VarA.getAnnotations(), k.a(c1Var));
        if (!i0.a(n0VarA)) {
            n0VarA = n1.d(n0VarA, null, b(n0VarA, c1Var), 1);
        }
        n0 n0VarI = p1.i(n0VarA, z);
        if (!z2) {
            return n0VarI;
        }
        e1 e1VarG = y0Var.g();
        kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
        return r0.c(n0VarI, h0.e(z0Var.c, c1Var, e1VarG, nw1.j.b.b, z));
    }

    public final i1 d(i1 i1Var, z0 z0Var, kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var2, int i) {
        Variance varianceI;
        n0 n0VarI;
        e0 e0VarD;
        Variance variance;
        Variance variance2;
        kotlin.reflect.jvm.internal.impl.descriptors.y0 typeAlias = z0Var.b;
        if (i > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAlias.getName());
        }
        if (i1Var.a()) {
            kotlin.jvm.internal.i.c(z0Var2);
            return p1.j(z0Var2);
        }
        e0 type = i1Var.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        e1 constructor = type.F0();
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = constructor.b();
        i1 i1Var2 = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0 ? z0Var.d.get(fVarB) : null;
        if (i1Var2 != null) {
            if (i1Var2.a()) {
                kotlin.jvm.internal.i.c(z0Var2);
                return p1.j(z0Var2);
            }
            s1 s1VarI0 = i1Var2.getType().I0();
            Variance varianceB = i1Var2.b();
            kotlin.jvm.internal.i.e(varianceB, "getProjectionKind(...)");
            Variance varianceB2 = i1Var.b();
            kotlin.jvm.internal.i.e(varianceB2, "getProjectionKind(...)");
            if (varianceB2 != varianceB && varianceB2 != (variance2 = Variance.INVARIANT)) {
                if (varianceB == variance2) {
                    varianceB = varianceB2;
                } else {
                    kotlin.jvm.internal.i.f(typeAlias, "typeAlias");
                }
            }
            if (z0Var2 == null || (varianceI = z0Var2.i()) == null) {
                varianceI = Variance.INVARIANT;
            }
            if (varianceI != varianceB && varianceI != (variance = Variance.INVARIANT)) {
                if (varianceB == variance) {
                    varianceB = variance;
                } else {
                    kotlin.jvm.internal.i.f(typeAlias, "typeAlias");
                }
            }
            a(type.getAnnotations(), s1VarI0.getAnnotations());
            if (s1VarI0 instanceof u) {
                u uVar = (u) s1VarI0;
                c1 newAttributes = b(uVar, type.E0());
                kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
                e0VarD = new u(sw1.c.e(uVar.c), newAttributes);
            } else {
                n0VarI = p1.i(n1.a(s1VarI0), type.G0());
                c1 c1VarE0 = type.E0();
                if (!i0.a(n0VarI)) {
                    e0VarD = n0VarI;
                    e0VarD = n1.d(n0VarI, null, b(n0VarI, c1VarE0), 1);
                }
            }
            e0VarD = n0VarI;
            return new k1(e0VarD, varianceB);
        }
        s1 s1VarI1 = i1Var.getType().I0();
        if (!v.a(s1VarI1)) {
            n0 n0VarA = n1.a(s1VarI1);
            if (!i0.a(n0VarA) && p1.c(n0VarA, sw1.b.a, null)) {
                e1 e1VarF0 = n0VarA.F0();
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = e1VarF0.b();
                e1VarF0.getParameters().size();
                n0VarA.D0().size();
                if (!(fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) {
                    int i2 = 0;
                    if (!(fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.y0)) {
                        n0 n0VarE = e(n0VarA, z0Var, i);
                        TypeSubstitutor.d(n0VarE);
                        for (Object obj : n0VarE.D0()) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            i1 i1Var3 = (i1) obj;
                            if (!i1Var3.a()) {
                                e0 type2 = i1Var3.getType();
                                kotlin.jvm.internal.i.e(type2, "getType(...)");
                                if (!p1.c(type2, sw1.a.a, null)) {
                                    n0VarA.D0().get(i2);
                                    n0VarA.F0().getParameters().get(i2);
                                }
                            }
                            i2 = i3;
                        }
                        return new k1(n0VarE, i1Var.b());
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.y0 y0Var = (kotlin.reflect.jvm.internal.impl.descriptors.y0) fVarB2;
                    if (z0Var.a(y0Var)) {
                        return new k1(qw1.i.c(ErrorTypeKind.RECURSIVE_TYPE_ALIAS, y0Var.getName().a), Variance.INVARIANT);
                    }
                    List<i1> listD0 = n0VarA.D0();
                    ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listD0));
                    for (Object obj2 : listD0) {
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            kotlin.collections.r.l();
                            throw null;
                        }
                        arrayList.add(d((i1) obj2, z0Var, e1VarF0.getParameters().get(i2), i + 1));
                        i2 = i4;
                    }
                    n0 n0VarC = c(z0.a.a(z0Var, y0Var, arrayList), n0VarA.E0(), n0VarA.G0(), i + 1, false);
                    n0 n0VarE2 = e(n0VarA, z0Var, i);
                    if (!v.a(n0VarC)) {
                        n0VarC = r0.c(n0VarC, n0VarE2);
                    }
                    return new k1(n0VarC, i1Var.b());
                }
            }
        }
        return i1Var;
    }

    public final n0 e(n0 n0Var, z0 z0Var, int i) {
        e1 e1VarF0 = n0Var.F0();
        List<i1> listD0 = n0Var.D0();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listD0));
        int i2 = 0;
        for (Object obj : listD0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            i1 i1Var = (i1) obj;
            i1 i1VarD = d(i1Var, z0Var, e1VarF0.getParameters().get(i2), i + 1);
            if (!i1VarD.a()) {
                i1VarD = new k1(p1.h(i1VarD.getType(), i1Var.getType().G0()), i1VarD.b());
            }
            arrayList.add(i1VarD);
            i2 = i3;
        }
        return n1.d(n0Var, arrayList, null, 2);
    }
}
