package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface p<E> {
    @Nullable
    Object a(@NotNull ContinuationImpl continuationImpl);

    void f(@Nullable CancellationException cancellationException);

    @NotNull
    e<E> iterator();

    @NotNull
    kotlinx.coroutines.selects.e j();

    @NotNull
    kotlinx.coroutines.selects.e l();

    @NotNull
    Object m();
}
