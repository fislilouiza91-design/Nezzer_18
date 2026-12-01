package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final kotlinx.coroutines.internal.c0 f60237a = new kotlinx.coroutines.internal.c0("REMOVED_TASK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final kotlinx.coroutines.internal.c0 f60238b = new kotlinx.coroutines.internal.c0("CLOSED_EMPTY");

    public static final long a(long j12) {
        if (j12 <= 0) {
            return 0L;
        }
        if (j12 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j12 * 1000000;
    }
}
