package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class q extends n0 {
    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final List<i1> D0() {
        return O0().D0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public c1 E0() {
        return O0().E0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final e1 F0() {
        return O0().F0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public boolean G0() {
        return O0().G0();
    }

    @NotNull
    public abstract n0 O0();

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public n0 K0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return Q0((n0) kotlinTypeRefiner.a(O0()));
    }

    @NotNull
    public abstract q Q0(@NotNull n0 n0Var);

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final nw1.j l() {
        return O0().l();
    }
}
