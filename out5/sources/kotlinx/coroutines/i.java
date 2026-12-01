package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface i<T> extends kotlin.coroutines.e<T> {
    boolean c(@Nullable Throwable th);

    @InternalCoroutinesApi
    @Nullable
    kotlinx.coroutines.internal.c0 e(Object obj, @Nullable kv1.l lVar);

    @ExperimentalCoroutinesApi
    void g(T t, @Nullable kv1.l<? super Throwable, kotlin.l> lVar);

    boolean isActive();

    @InternalCoroutinesApi
    void q(@NotNull Object obj);
}
