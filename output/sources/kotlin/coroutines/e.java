package kotlin.coroutines;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
public interface e<T> {
    @NotNull
    h getContext();

    void resumeWith(@NotNull Object obj);
}
