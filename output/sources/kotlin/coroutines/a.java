package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.i;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
public abstract class a implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h.b<?> f57953a;

    public a(@NotNull h.b<?> bVar) {
        this.f57953a = bVar;
    }

    @Override // kotlin.coroutines.h
    public final <R> R fold(R r6, @NotNull p<? super R, ? super h.a, ? extends R> operation) {
        i.f(operation, "operation");
        return operation.mo0invoke(r6, this);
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
        return this.f57953a;
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public h minusKey(@NotNull h.b<?> bVar) {
        return h.a.C0690a.a(this, bVar);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final h plus(@NotNull h hVar) {
        return h.a.C0690a.b(hVar, this);
    }
}
