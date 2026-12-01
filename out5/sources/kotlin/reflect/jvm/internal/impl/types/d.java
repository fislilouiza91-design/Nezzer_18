package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static boolean a(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, rw1.e eVar, rw1.e eVar2) {
        if (bVar.J(eVar) == bVar.J(eVar2) && bVar.p(eVar) == bVar.p(eVar2) && bVar.K(eVar) == bVar.K(eVar2) && bVar.A(bVar.n(eVar), bVar.n(eVar2))) {
            if (bVar.B(eVar, eVar2)) {
                return true;
            }
            int iJ = bVar.J(eVar);
            for (int i = 0; i < iJ; i++) {
                rw1.h hVarE = bVar.E(eVar, i);
                rw1.h hVarE2 = bVar.E(eVar2, i);
                if (bVar.T(hVarE) == bVar.T(hVarE2)) {
                    if (!bVar.T(hVarE)) {
                        if (bVar.h0(hVarE) == bVar.h0(hVarE2)) {
                            s1 s1VarH = bVar.h(hVarE);
                            kotlin.jvm.internal.i.c(s1VarH);
                            s1 s1VarH2 = bVar.h(hVarE2);
                            kotlin.jvm.internal.i.c(s1VarH2);
                            if (!b(bVar, s1VarH, s1VarH2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, rw1.d dVar, rw1.d dVar2) {
        if (dVar == dVar2) {
            return true;
        }
        n0 n0VarL = bVar.L(dVar);
        n0 n0VarL2 = bVar.L(dVar2);
        if (n0VarL != null && n0VarL2 != null) {
            return a(bVar, n0VarL, n0VarL2);
        }
        x xVarG0 = bVar.g0(dVar);
        x xVarG1 = bVar.g0(dVar2);
        return xVarG0 != null && xVarG1 != null && a(bVar, bVar.o0(xVarG0), bVar.o0(xVarG1)) && a(bVar, bVar.e0(xVarG0), bVar.e0(xVarG1));
    }
}
