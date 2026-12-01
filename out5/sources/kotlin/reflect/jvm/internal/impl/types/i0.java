package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 {
    public static final boolean a(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        s1 s1VarI0 = e0Var.I0();
        if (s1VarI0 instanceof qw1.g) {
            return true;
        }
        return (s1VarI0 instanceof x) && (((x) s1VarI0).M0() instanceof qw1.g);
    }
}
