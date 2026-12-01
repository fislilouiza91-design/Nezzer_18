package iw1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.v;
import kotlin.reflect.jvm.internal.impl.types.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements kotlin.reflect.jvm.internal.impl.types.checker.b {

    @Nullable
    public final HashMap a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.d.a b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.f.a c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.e.a d;

    public p(@Nullable HashMap map, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.d.a equalityAxioms, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.f.a kotlinTypeRefiner, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.e.a kotlinTypePreparator) {
        kotlin.jvm.internal.i.f(equalityAxioms, "equalityAxioms");
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.i.f(kotlinTypePreparator, "kotlinTypePreparator");
        this.a = map;
        this.b = equalityAxioms;
        this.c = kotlinTypeRefiner;
        this.d = kotlinTypePreparator;
    }

    @Override // rw1.k
    public final boolean A(@NotNull rw1.i c1, @NotNull rw1.i c2) {
        kotlin.jvm.internal.i.f(c1, "c1");
        kotlin.jvm.internal.i.f(c2, "c2");
        if (!(c1 instanceof e1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c2 instanceof e1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.a(c1, c2)) {
            return true;
        }
        e1 e1Var = (e1) c1;
        e1 e1Var2 = (e1) c2;
        if (this.b.a(e1Var, e1Var2)) {
            return true;
        }
        HashMap map = this.a;
        if (map == null) {
            return false;
        }
        e1 e1Var3 = (e1) map.get(e1Var);
        e1 e1Var4 = (e1) map.get(e1Var2);
        if (e1Var3 == null || !e1Var3.equals(e1Var2)) {
            return e1Var4 != null && e1Var4.equals(e1Var);
        }
        return true;
    }

    @Override // rw1.m
    public final boolean B(@NotNull rw1.e eVar, @NotNull rw1.e eVar2) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.v(eVar, eVar2);
    }

    @Override // rw1.k
    public final boolean C(@NotNull rw1.d receiver) {
        kotlin.jvm.internal.i.f(receiver, "$receiver");
        return receiver instanceof dw1.i;
    }

    @Override // rw1.k
    public final boolean D(rw1.e eVar) {
        kotlin.jvm.internal.i.f(eVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.F(i(eVar)) && !kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(eVar);
    }

    @Override // rw1.k
    @NotNull
    public final rw1.h E(@NotNull rw1.d dVar, int i) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.m(dVar, i);
    }

    @Override // rw1.k
    public final boolean F(rw1.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(z(dVar)) != kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(d0(dVar));
    }

    @Override // rw1.k
    public final boolean G(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.x(iVar);
    }

    @Override // rw1.k
    @NotNull
    public final rw1.g H(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.c(eVar);
    }

    @Override // rw1.k
    @NotNull
    public final rw1.j I(@NotNull rw1.i iVar, int i) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.n(iVar, i);
    }

    @Override // rw1.k
    public final int J(@NotNull rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.b(dVar);
    }

    @Override // rw1.k
    public final boolean K(rw1.e eVar) {
        kotlin.jvm.internal.i.f(eVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.e(eVar) != null;
    }

    @Override // rw1.k
    public final n0 L(rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
    }

    @Override // rw1.k
    public final boolean M(rw1.e eVar) {
        kotlin.jvm.internal.i.f(eVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.x(kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(eVar));
    }

    @Override // rw1.k
    public final int N(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.P(iVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final s1 O(@NotNull rw1.f fVar, @NotNull rw1.f fVar2) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.l(this, fVar, fVar2);
    }

    @Override // rw1.k
    @Nullable
    public final z0 P(@NotNull rw1.n nVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.p(nVar);
    }

    @Override // rw1.k
    public final boolean Q(rw1.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        return !kotlin.jvm.internal.i.a(kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(z(dVar)), kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(d0(dVar)));
    }

    @Override // rw1.k
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.k R(@NotNull rw1.a aVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.V(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final n0 S(@NotNull rw1.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.W(bVar);
    }

    @Override // rw1.k
    public final boolean T(@NotNull rw1.h hVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.J(hVar);
    }

    @Override // rw1.k
    public final boolean U(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.D(iVar);
    }

    @Override // rw1.k
    public final boolean V(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.F(iVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final n0 W(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.X(eVar, true);
    }

    @Override // rw1.k
    @NotNull
    public final s1 X(rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.O(dVar);
    }

    @Override // rw1.k
    @Nullable
    public final rw1.a Y(@NotNull n0 n0Var) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.d(this, n0Var);
    }

    @Override // rw1.k
    @NotNull
    public final Collection<rw1.d> Z(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.T(iVar);
    }

    @Override // rw1.k
    public final boolean a(rw1.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        x xVarG = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(dVar);
        return (xVarG != null ? kotlin.reflect.jvm.internal.impl.types.checker.b.a.f(xVarG) : null) != null;
    }

    @Override // rw1.k
    public final boolean a0(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.z(iVar);
    }

    @Override // rw1.k
    public final n0 b(rw1.e eVar, CaptureStatus captureStatus) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.j(eVar, captureStatus);
    }

    @Override // rw1.k
    @NotNull
    public final CaptureStatus b0(@NotNull rw1.a aVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.k(aVar);
    }

    @Override // rw1.k
    @Nullable
    public final rw1.a c(rw1.e eVar) {
        rw1.f fVar;
        kotlin.jvm.internal.i.f(eVar, "<this>");
        kotlin.jvm.internal.i.f(eVar, "<this>");
        kotlin.reflect.jvm.internal.impl.types.p pVarE = kotlin.reflect.jvm.internal.impl.types.checker.b.a.e(eVar);
        if (pVarE == null || (fVar = pVarE.b) == null) {
            fVar = (rw1.f) eVar;
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.d(this, fVar);
    }

    @Override // rw1.k
    @Nullable
    public final s1 c0(@NotNull rw1.a aVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.N(aVar);
    }

    @Override // rw1.k
    @NotNull
    public final i1 d(@NotNull jw1.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.R(bVar);
    }

    @Override // rw1.k
    @NotNull
    public final n0 d0(rw1.d dVar) {
        n0 n0VarW;
        kotlin.jvm.internal.i.f(dVar, "<this>");
        x xVarG = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(dVar);
        if (xVarG != null && (n0VarW = kotlin.reflect.jvm.internal.impl.types.checker.b.a.W(xVarG)) != null) {
            return n0VarW;
        }
        n0 n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
        kotlin.jvm.internal.i.c(n0VarH);
        return n0VarH;
    }

    @Override // rw1.k
    public final n0 e0(rw1.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.W(bVar);
    }

    @Override // rw1.k
    @Nullable
    public final rw1.h f(rw1.e eVar, int i) {
        kotlin.jvm.internal.i.f(eVar, "<this>");
        if (i < 0 || i >= kotlin.reflect.jvm.internal.impl.types.checker.b.a.b(eVar)) {
            return null;
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.m(eVar, i);
    }

    @Override // rw1.k
    public final boolean f0(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.C(iVar);
    }

    @Override // rw1.k
    public final boolean g(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.A(eVar);
    }

    @Override // rw1.k
    @Nullable
    public final x g0(@NotNull rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(dVar);
    }

    @Override // rw1.k
    @Nullable
    public final s1 h(@NotNull rw1.h hVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.o(this, hVar);
    }

    @Override // rw1.k
    @NotNull
    public final TypeVariance h0(@NotNull rw1.h hVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.r(hVar);
    }

    @Override // rw1.k
    @NotNull
    public final e1 i(rw1.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        n0 n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
        if (n0VarH == null) {
            n0VarH = z(dVar);
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(n0VarH);
    }

    @Override // rw1.k
    @NotNull
    public final TypeVariance i0(@NotNull rw1.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.s(jVar);
    }

    @Override // rw1.k
    public final boolean j(@NotNull rw1.j jVar, @Nullable rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.u(jVar, iVar);
    }

    @Override // rw1.k
    @NotNull
    public final k1 j0(@NotNull rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.i(dVar);
    }

    @Override // rw1.k
    public final boolean k(rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.C(kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(eVar));
    }

    @Override // rw1.k
    public final boolean k0(rw1.e eVar) {
        kotlin.jvm.internal.i.f(eVar, "<this>");
        n0 n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(eVar);
        return (n0VarH != null ? c(n0VarH) : null) != null;
    }

    @Override // rw1.k
    public final boolean l(@NotNull rw1.a receiver) {
        kotlin.jvm.internal.i.f(receiver, "$receiver");
        return receiver instanceof jw1.a;
    }

    @Override // rw1.k
    public final boolean l0(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.w(iVar);
    }

    @Override // rw1.k
    @NotNull
    public final Set m(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.Q(this, eVar);
    }

    @Override // rw1.k
    public final int m0(rw1.g gVar) {
        kotlin.jvm.internal.i.f(gVar, "<this>");
        if (gVar instanceof rw1.e) {
            return kotlin.reflect.jvm.internal.impl.types.checker.b.a.b((rw1.d) gVar);
        }
        if (gVar instanceof ArgumentList) {
            return ((ArgumentList) gVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + gVar + ", " + kotlin.jvm.internal.l.a.getOrCreateKotlinClass(gVar.getClass())).toString());
    }

    @Override // rw1.k
    @NotNull
    public final e1 n(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(eVar);
    }

    @Override // rw1.k
    public final boolean n0(rw1.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        n0 n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
        return (n0VarH != null ? kotlin.reflect.jvm.internal.impl.types.checker.b.a.e(n0VarH) : null) != null;
    }

    @Override // rw1.k
    @NotNull
    public final rw1.d o(@NotNull rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(this, dVar);
    }

    @Override // rw1.k
    public final n0 o0(rw1.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.M(bVar);
    }

    @Override // rw1.k
    public final boolean p(@NotNull rw1.d dVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(dVar);
    }

    @Override // rw1.k
    public final boolean p0(@NotNull rw1.a aVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.I(aVar);
    }

    @Override // rw1.k
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.c q(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.S(this, eVar);
    }

    @NotNull
    public final TypeCheckerState q0() {
        kotlin.reflect.jvm.internal.impl.types.checker.e.a kotlinTypePreparator = this.d;
        kotlin.jvm.internal.i.f(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.reflect.jvm.internal.impl.types.checker.f.a kotlinTypeRefiner = this.c;
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(true, true, this, kotlinTypePreparator, kotlinTypeRefiner);
    }

    @Override // rw1.k
    public final n0 r(rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.X(eVar, false);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    @Nullable
    public final n0 s(@NotNull e0 e0Var) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(e0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final n0 t(@NotNull rw1.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.M(bVar);
    }

    @Override // rw1.k
    public final boolean u(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.K(eVar);
    }

    @Override // rw1.k
    @NotNull
    public final rw1.h v(rw1.g gVar, int i) {
        kotlin.jvm.internal.i.f(gVar, "<this>");
        if (gVar instanceof rw1.f) {
            return kotlin.reflect.jvm.internal.impl.types.checker.b.a.m((rw1.d) gVar, i);
        }
        if (gVar instanceof ArgumentList) {
            rw1.h hVar = ((ArgumentList) gVar).get(i);
            kotlin.jvm.internal.i.e(hVar, "get(...)");
            return hVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + gVar + ", " + kotlin.jvm.internal.l.a.getOrCreateKotlinClass(gVar.getClass())).toString());
    }

    @Override // rw1.k
    public final boolean w(@NotNull rw1.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.y(iVar);
    }

    @Override // rw1.k
    @NotNull
    public final s1 x(@NotNull ArrayList arrayList) {
        n0 n0Var;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (s1) y.Y(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            s1 s1Var = (s1) it.next();
            z = z || i0.a(s1Var);
            if (s1Var instanceof n0) {
                n0Var = (n0) s1Var;
            } else {
                if (!(s1Var instanceof x)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (v.a(s1Var)) {
                    return s1Var;
                }
                n0Var = ((x) s1Var).b;
                z2 = true;
            }
            arrayList2.add(n0Var);
        }
        if (z) {
            return qw1.i.c(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        if (!z2) {
            return TypeIntersector.a.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(a0.c((s1) it2.next()));
        }
        TypeIntersector typeIntersector = TypeIntersector.a;
        return h0.a(typeIntersector.b(arrayList2), typeIntersector.b(arrayList3));
    }

    @Override // rw1.k
    public final boolean y(@NotNull rw1.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.L(eVar);
    }

    @Override // rw1.k
    @NotNull
    public final n0 z(rw1.d dVar) {
        n0 n0VarM;
        kotlin.jvm.internal.i.f(dVar, "<this>");
        x xVarG = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(dVar);
        if (xVarG != null && (n0VarM = kotlin.reflect.jvm.internal.impl.types.checker.b.a.M(xVarG)) != null) {
            return n0VarM;
        }
        n0 n0VarH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(dVar);
        kotlin.jvm.internal.i.c(n0VarH);
        return n0VarH;
    }

    @Override // rw1.k
    @Nullable
    public final void e(rw1.e eVar, rw1.i iVar) {
    }
}
