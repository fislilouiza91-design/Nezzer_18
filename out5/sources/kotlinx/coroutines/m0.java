package kotlinx.coroutines;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/DelayKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,162:1\n314#2,11:163\n314#2,11:174\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/DelayKt\n*L\n106#1:163,11\n127#1:174,11\n*E\n"})
public final class m0 {
    @Nullable
    public static final Object a(long j, @NotNull ContinuationImpl continuationImpl) {
        if (j <= 0) {
            return kotlin.l.a;
        }
        j jVar = new j(1, IntrinsicsKt__IntrinsicsJvmKt.c(continuationImpl));
        jVar.r();
        if (j < Long.MAX_VALUE) {
            b(jVar.e).S(j, jVar);
        }
        Object objP = jVar.p();
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : kotlin.l.a;
    }

    @NotNull
    public static final l0 b(@NotNull kotlin.coroutines.h hVar) {
        kotlin.coroutines.h.a aVar = hVar.get(kotlin.coroutines.f.a.a);
        l0 l0Var = aVar instanceof l0 ? (l0) aVar : null;
        return l0Var == null ? i0.a : l0Var;
    }

    public static final long c(long j) {
        if (kotlin.time.b.d(j) <= 0) {
            return 0L;
        }
        long j2 = ((((int) j) & 1) != 1 || kotlin.time.b.i(j)) ? kotlin.time.b.j(j, DurationUnit.MILLISECONDS) : j >> 1;
        if (j2 < 1) {
            return 1L;
        }
        return j2;
    }
}
