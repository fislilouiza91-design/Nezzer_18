package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n1<T> implements w1<T>, c, kotlinx.coroutines.flow.internal.k<T> {
    public final /* synthetic */ l1 a;

    public n1(@NotNull l1 l1Var) {
        this.a = l1Var;
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public final c<T> c(@NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return (((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? r1.c(this, hVar, i, bufferOverflow) : this;
    }

    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super T> dVar, @NotNull kotlin.coroutines.e<?> eVar) {
        return this.a.d(dVar, eVar);
    }

    @Override // kotlinx.coroutines.flow.w1
    public final T getValue() {
        return this.a.getValue();
    }
}
