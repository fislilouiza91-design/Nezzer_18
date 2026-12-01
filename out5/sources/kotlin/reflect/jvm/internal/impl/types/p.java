package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p extends q implements n, rw1.e {

    @NotNull
    public final n0 b;
    public final boolean c;

    public static final class a {
        public static p a(s1 type, boolean z) {
            boolean zE;
            kotlin.jvm.internal.i.f(type, "type");
            if (type instanceof p) {
                return (p) type;
            }
            if (!(type.F0() instanceof kotlin.reflect.jvm.internal.impl.types.checker.n) && !(type.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) && !(type instanceof kotlin.reflect.jvm.internal.impl.types.checker.h) && !(type instanceof x0)) {
                zE = false;
            } else if (type instanceof x0) {
                zE = p1.e(type);
            } else {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = type.F0().b();
                tv1.v0 v0Var = fVarB instanceof tv1.v0 ? (tv1.v0) fVarB : null;
                if (v0Var == null || v0Var.l) {
                    zE = (z && (type.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) ? p1.e(type) : !c.a(kotlin.reflect.jvm.internal.impl.types.checker.p.a.r0(), a0.b(type), TypeCheckerState.a.b.a);
                } else {
                    zE = true;
                }
            }
            if (!zE) {
                return null;
            }
            if (type instanceof x) {
                x xVar = (x) type;
                kotlin.jvm.internal.i.a(xVar.b.F0(), xVar.c.F0());
            }
            return new p(a0.b(type).J0(false), z);
        }
    }

    public p(n0 n0Var, boolean z) {
        this.b = n0Var;
        this.c = z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q, kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final n0 J0(boolean z) {
        return z ? this.b.J0(z) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new p(this.b.L0(newAttributes), this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    @NotNull
    public final n0 O0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.q
    public final q Q0(n0 n0Var) {
        return new p(n0Var, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n
    @NotNull
    public final s1 a0(@NotNull e0 replacement) {
        kotlin.jvm.internal.i.f(replacement, "replacement");
        return r0.a(replacement.I0(), this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    public final String toString() {
        return this.b + " & Any";
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n
    public final boolean w0() {
        n0 n0Var = this.b;
        return (n0Var.F0() instanceof kotlin.reflect.jvm.internal.impl.types.checker.n) || (n0Var.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0);
    }
}
