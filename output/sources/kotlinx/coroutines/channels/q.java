package kotlinx.coroutines.channels;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface q<E> {
    void b(@NotNull kv1.l<? super Throwable, kotlin.l> lVar);

    @NotNull
    Object d(E e12);

    boolean o(@Nullable Throwable th2);

    @Nullable
    Object p(E e12, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar);
}
