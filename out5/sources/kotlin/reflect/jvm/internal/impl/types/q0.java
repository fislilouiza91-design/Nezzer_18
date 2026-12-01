package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q0 extends q implements q1 {

    @NotNull
    public final n0 b;

    @NotNull
    public final e0 c;

    public q0(@NotNull n0 delegate, @NotNull e0 enhancement) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        kotlin.jvm.internal.i.f(enhancement, "enhancement");
        this.b = delegate;
        this.c = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final n0 J0(boolean z) {
        s1 s1VarC = r1.c(this.b.J0(z), this.c.I0().J0(z));
        kotlin.jvm.internal.i.d(s1VarC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (n0) s1VarC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        s1 s1VarC = r1.c(this.b.L0(newAttributes), this.c);
        kotlin.jvm.internal.i.d(s1VarC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (n0) s1VarC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    public final n0 O0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    public final q Q0(n0 n0Var) {
        return new q0(n0Var, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public final q0 H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new q0((n0) kotlinTypeRefiner.a(this.b), kotlinTypeRefiner.a(this.c));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q1
    @NotNull
    public final e0 Z() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.c + ")] " + this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q1
    public final s1 z0() {
        return this.b;
    }
}
