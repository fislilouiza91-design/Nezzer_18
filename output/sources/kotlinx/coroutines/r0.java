package kotlinx.coroutines;

import java.util.concurrent.ScheduledFuture;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ScheduledFuture f60134a;

    public r0(@NotNull ScheduledFuture scheduledFuture) {
        this.f60134a = scheduledFuture;
    }

    @Override // kotlinx.coroutines.s0
    public final void dispose() {
        this.f60134a.cancel(false);
    }

    @NotNull
    public final String toString() {
        return "DisposableFutureHandle[" + this.f60134a + ']';
    }
}
