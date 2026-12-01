package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e extends n0 {
    public final boolean b;

    public e(boolean z) {
        kotlin.jvm.internal.i.f(null, "originalTypeVariable");
        this.b = z;
        ErrorScopeKind errorScopeKind = ErrorScopeKind.CAPTURED_TYPE_SCOPE;
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final List<i1> D0() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final c1 E0() {
        c1.b.getClass();
        return c1.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final e0 H0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 K0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0, kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 L0(c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final n0 J0(boolean z) {
        return z == this.b ? this : O0(z);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return this;
    }

    @NotNull
    public abstract x0 O0(boolean z);

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public nw1.j l() {
        return null;
    }
}
