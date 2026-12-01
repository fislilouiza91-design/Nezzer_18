package kotlin.sequences;

import java.util.Iterator;
import kotlin.SinceKotlin;
import kotlin.coroutines.RestrictsSuspension;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
@RestrictsSuspension
public abstract class k<T> {
    @Nullable
    public abstract CoroutineSingletons d(Object obj, @NotNull kotlin.coroutines.e eVar);

    @Nullable
    public abstract Object f(@NotNull Iterator it, @NotNull RestrictedSuspendLambda restrictedSuspendLambda);
}
