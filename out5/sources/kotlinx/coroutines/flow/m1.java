package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m1<T> implements p1<T>, c, kotlinx.coroutines.flow.internal.k<T> {
    public final /* synthetic */ k1 a;

    public m1(@NotNull k1 k1Var) {
        this.a = k1Var;
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public final c<T> c(@NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return r1.c(this, hVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super T> dVar, @NotNull kotlin.coroutines.e<?> eVar) {
        return this.a.d(dVar, eVar);
    }
}
