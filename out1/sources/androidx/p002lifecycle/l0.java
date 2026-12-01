package androidx.p002lifecycle;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.f0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l0 {
    @Nullable
    public static final Object a(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull p pVar, @NotNull SuspendLambda suspendLambda) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return l.a;
        }
        Object objC = f0.c(new C0247RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, state, pVar, null), suspendLambda);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : l.a;
    }

    @Nullable
    public static final Object b(@NotNull x xVar, @NotNull Lifecycle.State state, @NotNull p pVar, @NotNull SuspendLambda suspendLambda) {
        Object objA = a(xVar.getLifecycle(), state, pVar, suspendLambda);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : l.a;
    }
}
