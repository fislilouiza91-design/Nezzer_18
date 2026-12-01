package kotlinx.coroutines;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p1 {

    @NotNull
    public static final kotlinx.coroutines.internal.c0 a = new kotlinx.coroutines.internal.c0("COMPLETING_ALREADY");

    @JvmField
    @NotNull
    public static final kotlinx.coroutines.internal.c0 b = new kotlinx.coroutines.internal.c0("COMPLETING_WAITING_CHILDREN");

    @NotNull
    public static final kotlinx.coroutines.internal.c0 c = new kotlinx.coroutines.internal.c0("COMPLETING_RETRY");

    @NotNull
    public static final kotlinx.coroutines.internal.c0 d = new kotlinx.coroutines.internal.c0("TOO_LATE_TO_CANCEL");

    @NotNull
    public static final kotlinx.coroutines.internal.c0 e = new kotlinx.coroutines.internal.c0("SEALED");

    @NotNull
    public static final u0 f = new u0(false);

    @NotNull
    public static final u0 g = new u0(true);

    @Nullable
    public static final Object a(@Nullable Object obj) {
        d1 d1Var;
        e1 e1Var = obj instanceof e1 ? (e1) obj : null;
        return (e1Var == null || (d1Var = e1Var.a) == null) ? obj : d1Var;
    }
}
