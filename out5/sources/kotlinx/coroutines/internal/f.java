package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements kotlinx.coroutines.e0 {

    @NotNull
    public final kotlin.coroutines.h a;

    public f(@NotNull kotlin.coroutines.h hVar) {
        this.a = hVar;
    }

    @NotNull
    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.a + ')';
    }

    @Override // kotlinx.coroutines.e0
    @NotNull
    public final kotlin.coroutines.h z() {
        return this.a;
    }
}
