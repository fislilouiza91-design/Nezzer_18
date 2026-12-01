package dw1;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends kotlin.reflect.jvm.internal.impl.types.q implements kotlin.reflect.jvm.internal.impl.types.n {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 b;

    public i(@NotNull kotlin.reflect.jvm.internal.impl.types.n0 delegate) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        this.b = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q, kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0, kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 L0(kotlin.reflect.jvm.internal.impl.types.c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new i(this.b.L0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final kotlin.reflect.jvm.internal.impl.types.n0 J0(boolean z) {
        return z ? this.b.J0(true) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    /* JADX INFO: renamed from: N0 */
    public final kotlin.reflect.jvm.internal.impl.types.n0 L0(kotlin.reflect.jvm.internal.impl.types.c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new i(this.b.L0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 O0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    public final kotlin.reflect.jvm.internal.impl.types.q Q0(kotlin.reflect.jvm.internal.impl.types.n0 n0Var) {
        return new i(n0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n
    @NotNull
    public final s1 a0(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 replacement) {
        kotlin.jvm.internal.i.f(replacement, "replacement");
        s1 s1VarI0 = replacement.I0();
        if (!p1.f(s1VarI0) && !p1.e(s1VarI0)) {
            return s1VarI0;
        }
        if (s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.n0) {
            kotlin.reflect.jvm.internal.impl.types.n0 n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) s1VarI0;
            kotlin.reflect.jvm.internal.impl.types.n0 n0VarJ0 = n0Var.J0(false);
            return !p1.f(n0Var) ? n0VarJ0 : new i(n0VarJ0);
        }
        if (!(s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.x)) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.reflect.jvm.internal.impl.types.x xVar = (kotlin.reflect.jvm.internal.impl.types.x) s1VarI0;
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var2 = xVar.b;
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarJ1 = n0Var2.J0(false);
        if (p1.f(n0Var2)) {
            n0VarJ1 = new i(n0VarJ1);
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var3 = xVar.c;
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarJ2 = n0Var3.J0(false);
        if (p1.f(n0Var3)) {
            n0VarJ2 = new i(n0VarJ2);
        }
        return r1.c(kotlin.reflect.jvm.internal.impl.types.h0.a(n0VarJ1, n0VarJ2), r1.a(s1VarI0));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n
    public final boolean w0() {
        return true;
    }
}
