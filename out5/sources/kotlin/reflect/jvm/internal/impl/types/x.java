package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class x extends s1 implements rw1.b {

    @NotNull
    public final n0 b;

    @NotNull
    public final n0 c;

    public x(@NotNull n0 lowerBound, @NotNull n0 upperBound) {
        kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.i.f(upperBound, "upperBound");
        this.b = lowerBound;
        this.c = upperBound;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final List<i1> D0() {
        return M0().D0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public c1 E0() {
        return M0().E0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final e1 F0() {
        return M0().F0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public boolean G0() {
        return M0().G0();
    }

    @NotNull
    public abstract n0 M0();

    @NotNull
    public abstract String N0(@NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar, @NotNull kotlin.reflect.jvm.internal.impl.renderer.s sVar2);

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public nw1.j l() {
        return M0().l();
    }

    @NotNull
    public String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.m.c.Y(this);
    }
}
