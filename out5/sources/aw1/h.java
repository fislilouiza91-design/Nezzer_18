package aw1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.h1;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import qv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nRawSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1563#2:96\n1634#2,3:97\n*S KotlinDebug\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n*L\n73#1:96\n73#1:97,3\n*E\n"})
public final class h extends l1 {

    @NotNull
    public static final a d;

    @NotNull
    public static final a e;

    @NotNull
    public final f b;

    @NotNull
    public final h1 c;

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        d = b.a(typeUsage, false, null, 5).c(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        e = b.a(typeUsage, false, null, 5).c(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    public h() {
        f fVar = new f();
        this.b = fVar;
        this.c = new h1(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final i1 d(e0 e0Var) {
        return new k1(h(e0Var, new a(TypeUsage.COMMON, false, false, null, 62)));
    }

    public final Pair<n0, Boolean> g(n0 n0Var, kotlin.reflect.jvm.internal.impl.descriptors.d dVar, a aVar) {
        if (n0Var.F0().getParameters().isEmpty()) {
            return new Pair<>(n0Var, Boolean.FALSE);
        }
        if (l.y(n0Var)) {
            i1 i1Var = n0Var.D0().get(0);
            Variance varianceB = i1Var.b();
            e0 type = i1Var.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            return new Pair<>(h0.c(n0Var.E0(), n0Var.F0(), q.b(new k1(h(type, aVar), varianceB)), n0Var.G0(), null), Boolean.FALSE);
        }
        if (i0.a(n0Var)) {
            return new Pair<>(qw1.i.c(ErrorTypeKind.ERROR_RAW_TYPE, n0Var.F0().toString()), Boolean.FALSE);
        }
        nw1.j jVarH0 = dVar.h0(this);
        kotlin.jvm.internal.i.e(jVarH0, "getMemberScope(...)");
        c1 c1VarE0 = n0Var.E0();
        e1 e1VarG = dVar.g();
        kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
        List<z0> parameters = dVar.g().getParameters();
        kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
        List<z0> list = parameters;
        ArrayList arrayList = new ArrayList(s.m(list));
        for (z0 z0Var : list) {
            kotlin.jvm.internal.i.c(z0Var);
            h1 h1Var = this.c;
            arrayList.add(this.b.a(z0Var, aVar, h1Var, h1Var.b(z0Var, aVar)));
        }
        return new Pair<>(h0.f(c1VarE0, e1VarG, arrayList, n0Var.G0(), jVarH0, new g(dVar, this, n0Var, aVar)), Boolean.TRUE);
    }

    public final e0 h(e0 e0Var, a aVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (fVarB instanceof z0) {
            aVar.getClass();
            return h(this.c.b((z0) fVarB, a.a(aVar, null, true, null, null, 59)), aVar);
        }
        if (!(fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + fVarB).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = a0.c(e0Var).F0().b();
        if (fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            Pair<n0, Boolean> pairG = g(a0.b(e0Var), (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB, d);
            n0 n0VarComponent1 = pairG.component1();
            boolean zBooleanValue = pairG.component2().booleanValue();
            Pair<n0, Boolean> pairG2 = g(a0.c(e0Var), (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB2, e);
            n0 n0VarComponent2 = pairG2.component1();
            return (zBooleanValue || pairG2.component2().booleanValue()) ? new j(n0VarComponent1, n0VarComponent2) : h0.a(n0VarComponent1, n0VarComponent2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + fVarB2 + "\" while for lower it's \"" + fVarB + '\"').toString());
    }
}
