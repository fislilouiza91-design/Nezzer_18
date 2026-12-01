package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends q {

    @NotNull
    public final n0 b;

    @NotNull
    public final n0 c;

    public a(@NotNull n0 delegate, @NotNull n0 abbreviation) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        kotlin.jvm.internal.i.f(abbreviation, "abbreviation");
        this.b = delegate;
        this.c = abbreviation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new a(this.b.L0(newAttributes), this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    public final n0 O0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    public final q Q0(n0 n0Var) {
        return new a(n0Var, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public final a J0(boolean z) {
        return new a(this.b.J0(z), this.c.J0(z));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final a H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a((n0) kotlinTypeRefiner.a(this.b), (n0) kotlinTypeRefiner.a(this.c));
    }
}
