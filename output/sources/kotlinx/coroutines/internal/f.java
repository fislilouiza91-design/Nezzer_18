package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements kotlinx.coroutines.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlin.coroutines.h f60053a;

    public f(@NotNull kotlin.coroutines.h hVar) {
        this.f60053a = hVar;
    }

    @NotNull
    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f60053a + ')';
    }

    @Override // kotlinx.coroutines.e0
    @NotNull
    public final kotlin.coroutines.h z() {
        return this.f60053a;
    }
}
