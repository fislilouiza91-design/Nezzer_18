package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u extends x {

    @NotNull
    public final c1 d;

    /* JADX WARN: Illegal instructions before constructor call */
    public u(@NotNull qv1.l lVar, @NotNull c1 attributes) {
        kotlin.jvm.internal.i.f(attributes, "attributes");
        n0 n0VarN = lVar.n();
        n0 n0VarO = lVar.o();
        kotlin.jvm.internal.i.e(n0VarO, "getNullableAnyType(...)");
        super(n0VarN, n0VarO);
        this.d = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x, kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final c1 E0() {
        return this.d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x, kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    /* JADX INFO: renamed from: H0 */
    public final e0 K0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 J0(boolean z) {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 K0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 L0(c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new u(sw1.c.e(this.c), newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final n0 M0() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final String N0(@NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar, @NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar2) {
        return "dynamic";
    }
}
