package kotlinx.coroutines.flow.internal;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kotlin.coroutines.h {

    @JvmField
    @NotNull
    public final Throwable a;
    public final /* synthetic */ kotlin.coroutines.h b;

    public i(@NotNull Throwable th, @NotNull kotlin.coroutines.h hVar) {
        this.a = th;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.h
    public final <R> R fold(R r, @NotNull kv1.p<? super R, ? super kotlin.coroutines.h.a, ? extends R> pVar) {
        return (R) this.b.fold(r, pVar);
    }

    @Override // kotlin.coroutines.h
    @Nullable
    public final <E extends kotlin.coroutines.h.a> E get(@NotNull kotlin.coroutines.h.b<E> bVar) {
        return (E) this.b.get(bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h minusKey(@NotNull kotlin.coroutines.h.b<?> bVar) {
        return this.b.minusKey(bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h plus(@NotNull kotlin.coroutines.h hVar) {
        return this.b.plus(hVar);
    }
}
