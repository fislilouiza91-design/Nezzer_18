package ax1;

import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k extends z {

    @NotNull
    public static final k c = new k();

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        b bVar = b.d;
        bVar.c.h(runnable, j.h, false);
    }

    @Override // kotlinx.coroutines.z
    @InternalCoroutinesApi
    public final void k0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        b bVar = b.d;
        bVar.c.h(runnable, j.h, true);
    }
}
