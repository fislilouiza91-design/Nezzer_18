package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public interface l0 {

    @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,162:1\n314#2,11:163\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n*L\n30#1:163,11\n*E\n"})
    public static final class a {
        @NotNull
        public static s0 a(long j, @NotNull Runnable runnable, @NotNull kotlin.coroutines.h hVar) {
            return i0.a.z(j, runnable, hVar);
        }
    }

    void S(long j, @NotNull j jVar);

    @NotNull
    s0 z(long j, @NotNull Runnable runnable, @NotNull kotlin.coroutines.h hVar);
}
