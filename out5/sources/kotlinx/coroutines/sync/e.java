package kotlinx.coroutines.sync;

import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static final int a = d0.b(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");

    @NotNull
    public static final c0 b = new c0("PERMIT");

    @NotNull
    public static final c0 c = new c0("TAKEN");

    @NotNull
    public static final c0 d = new c0("BROKEN");

    @NotNull
    public static final c0 e = new c0("CANCELLED");
    public static final int f = d0.b(16, 12, "kotlinx.coroutines.semaphore.segmentSize");
}
