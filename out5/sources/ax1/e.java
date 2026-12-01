package ax1;

import kotlinx.coroutines.scheduling.CoroutineScheduler;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e extends z0 {

    @NotNull
    public CoroutineScheduler c;

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        CoroutineScheduler.i(this.c, runnable, 6);
    }

    @Override // kotlinx.coroutines.z
    public final void k0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        CoroutineScheduler.i(this.c, runnable, 2);
    }
}
