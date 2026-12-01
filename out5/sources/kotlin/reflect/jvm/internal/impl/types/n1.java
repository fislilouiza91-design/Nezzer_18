package kotlin.reflect.jvm.internal.impl.types;

import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n1 {
    @NotNull
    public static final n0 a(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        s1 s1VarI0 = e0Var.I0();
        n0 n0Var = s1VarI0 instanceof n0 ? (n0) s1VarI0 : null;
        if (n0Var != null) {
            return n0Var;
        }
        throw new IllegalStateException(("This is should be simple type: " + e0Var).toString());
    }

    @JvmOverloads
    @NotNull
    public static final n0 b(@NotNull n0 n0Var, @NotNull List<? extends i1> newArguments, @NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(n0Var, "<this>");
        kotlin.jvm.internal.i.f(newArguments, "newArguments");
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == n0Var.E0()) {
            return n0Var;
        }
        if (newArguments.isEmpty()) {
            return n0Var.L0(newAttributes);
        }
        if (!(n0Var instanceof qw1.g)) {
            return h0.c(newAttributes, n0Var.F0(), newArguments, n0Var.G0(), null);
        }
        qw1.g gVar = (qw1.g) n0Var;
        String[] strArr = gVar.g;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new qw1.g(gVar.b, gVar.c, gVar.d, newArguments, gVar.f, strArr2);
    }

    public static e0 c(e0 e0Var, List list, rv1.g gVar, int i) {
        if ((i & 2) != 0) {
            gVar = e0Var.getAnnotations();
        }
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        if ((list.isEmpty() || list == e0Var.D0()) && gVar == e0Var.getAnnotations()) {
            return e0Var;
        }
        c1 c1VarE0 = e0Var.E0();
        if ((gVar instanceof rv1.o) && ((rv1.o) gVar).isEmpty()) {
            gVar = rv1.g.a.a;
        }
        c1 c1VarA = d1.a(c1VarE0, gVar);
        s1 s1VarI0 = e0Var.I0();
        if (s1VarI0 instanceof x) {
            x xVar = (x) s1VarI0;
            return h0.a(b(xVar.b, list, c1VarA), b(xVar.c, list, c1VarA));
        }
        if (s1VarI0 instanceof n0) {
            return b((n0) s1VarI0, list, c1VarA);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ n0 d(n0 n0Var, List list, c1 c1Var, int i) {
        if ((i & 1) != 0) {
            list = n0Var.D0();
        }
        if ((i & 2) != 0) {
            c1Var = n0Var.E0();
        }
        return b(n0Var, list, c1Var);
    }
}
