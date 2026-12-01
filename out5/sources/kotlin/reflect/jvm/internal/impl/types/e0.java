package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e0 implements rv1.a, rw1.d {
    public int a;

    @NotNull
    public abstract List<i1> D0();

    @NotNull
    public abstract c1 E0();

    @NotNull
    public abstract e1 F0();

    public abstract boolean G0();

    @NotNull
    public abstract e0 H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar);

    @NotNull
    public abstract s1 I0();

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (G0() == e0Var.G0()) {
            return d.b(kotlin.reflect.jvm.internal.impl.types.checker.p.a, I0(), e0Var.I0());
        }
        return false;
    }

    @Override // rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        return k.a(E0());
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.a;
        if (i != 0) {
            return i;
        }
        if (i0.a(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (G0() ? 1 : 0) + ((D0().hashCode() + (F0().hashCode() * 31)) * 31);
        }
        this.a = iHashCode;
        return iHashCode;
    }

    @NotNull
    public abstract nw1.j l();
}
