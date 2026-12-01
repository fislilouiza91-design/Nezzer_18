package kotlinx.coroutines.internal;

import java.util.List;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.s1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public interface t {
    @NotNull
    s1 createDispatcher(@NotNull List<? extends t> list);

    int getLoadPriority();

    @Nullable
    String hintOnError();
}
