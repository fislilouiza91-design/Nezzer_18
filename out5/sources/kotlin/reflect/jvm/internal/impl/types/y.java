package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nflexibleTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
public final class y extends x implements n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull n0 lowerBound, @NotNull n0 upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.i.f(upperBound, "upperBound");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    public final s1 J0(boolean z) {
        return h0.a(this.b.J0(z), this.c.J0(z));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    public final s1 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return h0.a(this.b.L0(newAttributes), this.c.L0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final n0 M0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final String N0(@NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar, @NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar2) {
        boolean zN = sVar2.d.n();
        n0 n0Var = this.c;
        n0 n0Var2 = this.b;
        if (!zN) {
            return sVar.F(sVar.Y(n0Var2), sVar.Y(n0Var), sw1.c.e(this));
        }
        return "(" + sVar.Y(n0Var2) + ".." + sVar.Y(n0Var) + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public final x H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new y((n0) kotlinTypeRefiner.a(this.b), (n0) kotlinTypeRefiner.a(this.c));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n
    @NotNull
    public final s1 a0(@NotNull e0 replacement) {
        s1 s1VarA;
        kotlin.jvm.internal.i.f(replacement, "replacement");
        s1 s1VarI0 = replacement.I0();
        if (s1VarI0 instanceof x) {
            s1VarA = s1VarI0;
        } else {
            if (!(s1VarI0 instanceof n0)) {
                throw new NoWhenBranchMatchedException();
            }
            n0 n0Var = (n0) s1VarI0;
            s1VarA = h0.a(n0Var, n0Var.J0(true));
        }
        return r1.b(s1VarA, s1VarI0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final String toString() {
        return "(" + this.b + ".." + this.c + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n
    public final boolean w0() {
        n0 n0Var = this.b;
        return (n0Var.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) && kotlin.jvm.internal.i.a(n0Var.F0(), this.c.F0());
    }
}
