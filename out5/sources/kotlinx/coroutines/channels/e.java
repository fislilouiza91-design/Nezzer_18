package kotlinx.coroutines.channels;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface e<E> {
    @Nullable
    Object b(@NotNull kotlin.coroutines.e<? super Boolean> eVar);

    E next();
}
