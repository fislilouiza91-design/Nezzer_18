package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSpecialTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n+ 2 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n102#2,2:217\n104#2,6:222\n112#2,7:229\n1563#3:219\n1634#3,2:220\n1636#3:228\n*S KotlinDebug\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n*L\n214#1:217,2\n214#1:222,6\n214#1:229,7\n214#1:219\n214#1:220,2\n214#1:228\n*E\n"})
public final class r0 {
    @NotNull
    public static final s1 a(@NotNull s1 s1Var, boolean z) {
        kotlin.jvm.internal.i.f(s1Var, "<this>");
        p pVarA = p.a.a(s1Var, z);
        if (pVarA != null) {
            return pVarA;
        }
        n0 n0VarB = b(s1Var);
        return n0VarB != null ? n0VarB : s1Var.J0(false);
    }

    public static final n0 b(s1 s1Var) {
        d0 d0Var;
        e1 e1VarF0 = s1Var.F0();
        d0 d0Var2 = e1VarF0 instanceof d0 ? (d0) e1VarF0 : null;
        if (d0Var2 != null) {
            LinkedHashSet<e0> linkedHashSet = d0Var2.b;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(linkedHashSet));
            boolean z = false;
            for (e0 e0VarA : linkedHashSet) {
                if (p1.e(e0VarA)) {
                    e0VarA = a(e0VarA.I0(), false);
                    z = true;
                }
                arrayList.add(e0VarA);
            }
            if (z) {
                e0 e0VarA2 = d0Var2.a;
                if (e0VarA2 == null) {
                    e0VarA2 = null;
                } else if (p1.e(e0VarA2)) {
                    e0VarA2 = a(e0VarA2.I0(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                d0Var = new d0(linkedHashSet2);
                d0Var.a = e0VarA2;
            } else {
                d0Var = null;
            }
            if (d0Var != null) {
                return d0Var.d();
            }
        }
        return null;
    }

    @NotNull
    public static final n0 c(@NotNull n0 n0Var, @NotNull n0 abbreviatedType) {
        kotlin.jvm.internal.i.f(n0Var, "<this>");
        kotlin.jvm.internal.i.f(abbreviatedType, "abbreviatedType");
        return i0.a(n0Var) ? n0Var : new a(n0Var, abbreviatedType);
    }
}
