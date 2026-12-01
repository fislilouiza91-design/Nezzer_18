package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements kotlin.coroutines.e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f59985a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final EmptyCoroutineContext f59986b = EmptyCoroutineContext.INSTANCE;

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return f59986b;
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
    }
}
