package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.x;
import kotlin.reflect.jvm.internal.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKotlinTypePreparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,76:1\n1#2:77\n1563#3:78\n1634#3,3:79\n1563#3:82\n1634#3,3:83\n1563#3:92\n1634#3,2:93\n1636#3:102\n98#4,6:86\n104#4:95\n105#4,5:97\n112#4,7:103\n99#5:96\n*S KotlinDebug\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n*L\n27#1:78\n27#1:79,3\n37#1:82\n37#1:83,3\n48#1:92\n48#1:93,2\n48#1:102\n48#1:86,6\n48#1:95\n48#1:97,5\n48#1:103,7\n48#1:96\n*E\n"})
public abstract class e extends cu.a {

    public static final class a extends e {

        @NotNull
        public static final a a = new a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.jvm.internal.impl.types.d0] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.reflect.jvm.internal.impl.types.d0] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.z0] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static n0 l(n0 n0Var) {
        e0 type;
        e1 e1VarF0 = n0Var.F0();
        ?? r2 = 0;
        if (e1VarF0 instanceof jw1.c) {
            jw1.c cVar = (jw1.c) e1VarF0;
            i1 i1Var = cVar.a;
            if (i1Var.b() != Variance.IN_VARIANCE) {
                i1Var = null;
            }
            s1 s1VarI0 = (i1Var == null || (type = i1Var.getType()) == null) ? null : type.I0();
            if (cVar.b == null) {
                Collection<e0> supertypes = cVar.getSupertypes();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(supertypes));
                Iterator it = supertypes.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e0) it.next()).I0());
                }
                i1 projection = cVar.a;
                kotlin.jvm.internal.i.f(projection, "projection");
                cVar.b = new k(projection, new v(arrayList, 2), (z0) r2, 8);
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            k kVar = cVar.b;
            kotlin.jvm.internal.i.c(kVar);
            return new h(captureStatus, kVar, s1VarI0, n0Var.E0(), n0Var.G0(), 32);
        }
        if (e1VarF0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.q) {
            ((kotlin.reflect.jvm.internal.impl.resolve.constants.q) e1VarF0).getClass();
            kotlin.collections.s.m(null);
            throw null;
        }
        if (!(e1VarF0 instanceof d0) || !n0Var.G0()) {
            return n0Var;
        }
        ?? r0 = (d0) e1VarF0;
        LinkedHashSet<e0> linkedHashSet = r0.b;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(linkedHashSet));
        Iterator it2 = linkedHashSet.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            arrayList2.add(sw1.c.j((e0) it2.next()));
            z = true;
        }
        if (z) {
            e0 e0Var = r0.a;
            s1 s1VarJ = e0Var != null ? sw1.c.j(e0Var) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            d0 d0Var = new d0(linkedHashSet2);
            d0Var.a = s1VarJ;
            r2 = d0Var;
        }
        if (r2 != 0) {
            r0 = r2;
        }
        return r0.d();
    }

    @NotNull
    public final s1 k(@NotNull rw1.d type) {
        s1 s1VarA;
        kotlin.jvm.internal.i.f(type, "type");
        if (!(type instanceof e0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        s1 s1VarI0 = ((e0) type).I0();
        if (s1VarI0 instanceof n0) {
            s1VarA = l((n0) s1VarI0);
        } else {
            if (!(s1VarI0 instanceof x)) {
                throw new NoWhenBranchMatchedException();
            }
            x xVar = (x) s1VarI0;
            n0 n0Var = xVar.b;
            n0 n0VarL = l(n0Var);
            n0 n0Var2 = xVar.c;
            n0 n0VarL2 = l(n0Var2);
            s1VarA = (n0VarL == n0Var && n0VarL2 == n0Var2) ? s1VarI0 : h0.a(n0VarL, n0VarL2);
        }
        KotlinTypePreparator$prepareType$1 kotlinTypePreparator$prepareType$1 = new KotlinTypePreparator$prepareType$1(this);
        e0 e0VarA = r1.a(s1VarI0);
        return r1.c(s1VarA, e0VarA != null ? kotlinTypePreparator$prepareType$1.invoke(e0VarA) : null);
    }
}
