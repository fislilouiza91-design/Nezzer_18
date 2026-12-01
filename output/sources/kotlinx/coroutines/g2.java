package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g2 implements kotlin.coroutines.h.a, kotlin.coroutines.h.b<g2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g2 f60026a = new g2();

    @Override // kotlin.coroutines.h
    public final <R> R fold(R r6, @NotNull kv1.p<? super R, ? super kotlin.coroutines.h.a, ? extends R> operation) {
        kotlin.jvm.internal.i.f(operation, "operation");
        return operation.mo0invoke(r6, this);
    }

    @Override // kotlin.coroutines.h
    @Nullable
    public final <E extends kotlin.coroutines.h.a> E get(@NotNull kotlin.coroutines.h.b<E> key) {
        kotlin.jvm.internal.i.f(key, "key");
        if (kotlin.jvm.internal.i.a(this, key)) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.h.a
    @NotNull
    public final kotlin.coroutines.h.b<?> getKey() {
        return this;
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h minusKey(@NotNull kotlin.coroutines.h.b<?> bVar) {
        return kotlin.coroutines.h.a.C0690a.a(this, bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h plus(@NotNull kotlin.coroutines.h hVar) {
        return kotlin.coroutines.h.a.C0690a.b(hVar, this);
    }
}
