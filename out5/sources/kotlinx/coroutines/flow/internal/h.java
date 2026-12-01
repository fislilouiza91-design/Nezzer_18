package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h<T> extends g<T, T> {
    public h(kotlinx.coroutines.flow.c cVar, int i, BufferOverflow bufferOverflow, int i2) {
        super(cVar, EmptyCoroutineContext.INSTANCE, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @NotNull
    public final d<T> g(@NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return new h(this.d, hVar, i, bufferOverflow);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlinx.coroutines.flow.internal.g
    @Nullable
    public final Object i(@NotNull kotlinx.coroutines.flow.d<? super T> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objD = this.d.d((kotlinx.coroutines.flow.d<? super S>) dVar, eVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
    }
}
