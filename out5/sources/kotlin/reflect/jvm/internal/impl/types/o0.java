package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o0 extends n0 {

    @NotNull
    public final e1 b;

    @NotNull
    public final List<i1> c;
    public final boolean d;

    @NotNull
    public final nw1.j e;

    @NotNull
    public final kv1.l<kotlin.reflect.jvm.internal.impl.types.checker.f, n0> f;

    /* JADX WARN: Multi-variable type inference failed */
    public o0(@NotNull e1 constructor, @NotNull List<? extends i1> arguments, boolean z, @NotNull nw1.j memberScope, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.types.checker.f, ? extends n0> lVar) {
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        kotlin.jvm.internal.i.f(memberScope, "memberScope");
        this.b = constructor;
        this.c = arguments;
        this.d = z;
        this.e = memberScope;
        this.f = lVar;
        if (!(memberScope instanceof qw1.f) || (memberScope instanceof qw1.j)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final List<i1> D0() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final c1 E0() {
        c1.b.getClass();
        return c1.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final e1 F0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return this.d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final e0 H0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        n0 n0VarInvoke = this.f.invoke(kotlinTypeRefiner);
        return n0VarInvoke == null ? this : n0VarInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    /* JADX INFO: renamed from: K0 */
    public final s1 H0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        n0 n0VarInvoke = this.f.invoke(kotlinTypeRefiner);
        return n0VarInvoke == null ? this : n0VarInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final n0 J0(boolean z) {
        if (z == this.d) {
            return this;
        }
        return z ? new m0(this) : new l0(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new p0(this, newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final nw1.j l() {
        return this.e;
    }
}
