package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class r extends q {

    @NotNull
    public final n0 b;

    public r(@NotNull n0 n0Var) {
        this.b = n0Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final n0 J0(boolean z) {
        return z == G0() ? this : this.b.J0(z).L0(E0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return newAttributes != E0() ? new p0(this, newAttributes) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    public final n0 O0() {
        return this.b;
    }
}
