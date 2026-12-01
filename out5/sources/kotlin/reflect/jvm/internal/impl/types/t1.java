package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class t1 extends e0 {
    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final List<i1> D0() {
        return J0().D0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final c1 E0() {
        return J0().E0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final e1 F0() {
        return J0().F0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return J0().G0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final s1 I0() {
        e0 e0VarJ0 = J0();
        while (e0VarJ0 instanceof t1) {
            e0VarJ0 = ((t1) e0VarJ0).J0();
        }
        kotlin.jvm.internal.i.d(e0VarJ0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (s1) e0VarJ0;
    }

    @NotNull
    public abstract e0 J0();

    public boolean K0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final nw1.j l() {
        return J0().l();
    }

    @NotNull
    public final String toString() {
        return K0() ? J0().toString() : "<Not computed yet>";
    }
}
