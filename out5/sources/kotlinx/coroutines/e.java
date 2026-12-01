package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends w0 {

    @NotNull
    public final Thread j;

    public e(@NotNull Thread thread) {
        this.j = thread;
    }

    @Override // kotlinx.coroutines.x0
    @NotNull
    public final Thread r0() {
        return this.j;
    }
}
