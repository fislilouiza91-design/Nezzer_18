package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements kotlin.coroutines.e<Object> {

    @NotNull
    public static final l a = new l();

    @NotNull
    public static final EmptyCoroutineContext b = EmptyCoroutineContext.INSTANCE;

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return b;
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
    }
}
