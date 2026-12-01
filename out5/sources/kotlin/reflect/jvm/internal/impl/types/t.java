package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t extends l1 {
    public static final /* synthetic */ int d = 0;

    @NotNull
    public final l1 b;

    @NotNull
    public final l1 c;

    public t(l1 l1Var, l1 l1Var2) {
        this.b = l1Var;
        this.c = l1Var2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    @NotNull
    public final rv1.g c(@NotNull rv1.g annotations) {
        kotlin.jvm.internal.i.f(annotations, "annotations");
        return this.c.c(this.b.c(annotations));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    @Nullable
    public final i1 d(@NotNull e0 e0Var) {
        i1 i1VarD = this.b.d(e0Var);
        return i1VarD == null ? this.c.d(e0Var) : i1VarD;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    @NotNull
    public final e0 f(@NotNull e0 topLevelType, @NotNull Variance position) {
        kotlin.jvm.internal.i.f(topLevelType, "topLevelType");
        kotlin.jvm.internal.i.f(position, "position");
        return this.c.f(this.b.f(topLevelType, position), position);
    }
}
