package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p0 extends r {

    @NotNull
    public final c1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull n0 n0Var, @NotNull c1 attributes) {
        super(n0Var);
        kotlin.jvm.internal.i.f(attributes, "attributes");
        this.c = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q, kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final c1 E0() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    public final q Q0(n0 n0Var) {
        return new p0(n0Var, this.c);
    }
}
