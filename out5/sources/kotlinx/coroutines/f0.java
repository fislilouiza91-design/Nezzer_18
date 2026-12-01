package kotlinx.coroutines;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 {
    @NotNull
    public static final kotlinx.coroutines.internal.f a(@NotNull kotlin.coroutines.h hVar) {
        if (hVar.get(i1.b.a) == null) {
            hVar = hVar.plus(l1.a());
        }
        return new kotlinx.coroutines.internal.f(hVar);
    }

    public static void b(e0 e0Var) {
        i1 i1Var = (i1) e0Var.z().get(i1.b.a);
        if (i1Var != null) {
            i1Var.f(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + e0Var).toString());
        }
    }

    @Nullable
    public static final <R> Object c(@NotNull kv1.p<? super e0, ? super kotlin.coroutines.e<? super R>, ? extends Object> pVar, @NotNull kotlin.coroutines.e<? super R> eVar) {
        kotlinx.coroutines.internal.z zVar = new kotlinx.coroutines.internal.z(eVar, eVar.getContext());
        Object objA = zw1.b.a(zVar, zVar, pVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objA;
    }
}
