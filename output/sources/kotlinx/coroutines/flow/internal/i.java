package kotlinx.coroutines.flow.internal;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kotlin.coroutines.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final Throwable f59983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.h f59984b;

    public i(@NotNull Throwable th2, @NotNull kotlin.coroutines.h hVar) {
        this.f59983a = th2;
        this.f59984b = hVar;
    }

    @Override // kotlin.coroutines.h
    public final <R> R fold(R r6, @NotNull kv1.p<? super R, ? super kotlin.coroutines.h.a, ? extends R> pVar) {
        return (R) this.f59984b.fold(r6, pVar);
    }

    @Override // kotlin.coroutines.h
    @Nullable
    public final <E extends kotlin.coroutines.h.a> E get(@NotNull kotlin.coroutines.h.b<E> bVar) {
        return (E) this.f59984b.get(bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h minusKey(@NotNull kotlin.coroutines.h.b<?> bVar) {
        return this.f59984b.minusKey(bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h plus(@NotNull kotlin.coroutines.h hVar) {
        return this.f59984b.plus(hVar);
    }
}
