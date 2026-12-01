package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public final class u1 implements s0, o {

    @NotNull
    public static final u1 a = new u1();

    @Override // kotlinx.coroutines.o
    public final boolean a(@NotNull Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.s0
    public final void dispose() {
    }

    @Override // kotlinx.coroutines.o
    @Nullable
    public final i1 getParent() {
        return null;
    }

    @NotNull
    public final String toString() {
        return "NonDisposableHandle";
    }
}
