package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.i;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
public abstract class a implements h.a {

    @NotNull
    public final h.b<?> a;

    public a(@NotNull h.b<?> bVar) {
        this.a = bVar;
    }

    @Override // kotlin.coroutines.h
    public final <R> R fold(R r, @NotNull p<? super R, ? super h.a, ? extends R> operation) {
        i.f(operation, "operation");
        return operation.invoke(r, this);
    }

    @Override // kotlin.coroutines.h
    @Nullable
    public <E extends h.a> E get(@NotNull h.b<E> key) {
        i.f(key, "key");
        if (i.a(getKey(), key)) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.h.a
    @NotNull
    public final h.b<?> getKey() {
        return this.a;
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public h minusKey(@NotNull h.b<?> bVar) {
        return h.a.C0085a.a(this, bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final h plus(@NotNull h hVar) {
        return h.a.C0085a.b(hVar, this);
    }
}
