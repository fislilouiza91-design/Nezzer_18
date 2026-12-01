package kotlinx.coroutines.selects;

import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public interface i<R> {
    void b(@Nullable Object obj);

    void c(@NotNull s0 s0Var);

    boolean d(@NotNull Object obj, @Nullable Object obj2);

    @NotNull
    kotlin.coroutines.h getContext();
}
