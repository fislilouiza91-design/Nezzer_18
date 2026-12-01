package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends x implements q1 {

    @NotNull
    public final x d;

    @NotNull
    public final e0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull x origin, @NotNull e0 enhancement) {
        super(origin.b, origin.c);
        kotlin.jvm.internal.i.f(origin, "origin");
        kotlin.jvm.internal.i.f(enhancement, "enhancement");
        this.d = origin;
        this.e = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final e0 H0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new z((x) kotlinTypeRefiner.a(this.d), kotlinTypeRefiner.a(this.e));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    public final s1 J0(boolean z) {
        return r1.c(this.d.J0(z), this.e.I0().J0(z));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    /* JADX INFO: renamed from: K0 */
    public final s1 H0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new z((x) kotlinTypeRefiner.a(this.d), kotlinTypeRefiner.a(this.e));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    public final s1 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return r1.c(this.d.L0(newAttributes), this.e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final n0 M0() {
        return this.d.M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final String N0(@NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar, @NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar2) {
        kotlin.reflect.jvm.internal.impl.renderer.x xVar = sVar2.d;
        xVar.getClass();
        return ((Boolean) xVar.m.b(xVar, kotlin.reflect.jvm.internal.impl.renderer.x.Y[11])).booleanValue() ? sVar.Y(this.e) : this.d.N0(sVar, sVar2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q1
    @NotNull
    public final e0 Z() {
        return this.e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.e + ")] " + this.d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q1
    public final s1 z0() {
        return this.d;
    }
}
