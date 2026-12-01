package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l1 {
    public static k1 a() {
        return new k1(null);
    }

    public static final void b(@NotNull kotlin.coroutines.h hVar, @Nullable CancellationException cancellationException) {
        i1 i1Var = (i1) hVar.get(i1.b.f60031a);
        if (i1Var != null) {
            i1Var.f(cancellationException);
        }
    }

    public static final void c(@NotNull kotlin.coroutines.h hVar) {
        i1 i1Var = (i1) hVar.get(i1.b.f60031a);
        if (i1Var != null && !i1Var.isActive()) {
            throw i1Var.r();
        }
    }

    @NotNull
    public static final i1 d(@NotNull kotlin.coroutines.h hVar) {
        i1 i1Var = (i1) hVar.get(i1.b.f60031a);
        if (i1Var != null) {
            return i1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + hVar).toString());
    }
}
