package kotlinx.coroutines;

import java.util.concurrent.ScheduledFuture;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ScheduledFuture f60023a;

    public g(@NotNull ScheduledFuture scheduledFuture) {
        this.f60023a = scheduledFuture;
    }

    @Override // kotlinx.coroutines.h
    public final void e(@Nullable Throwable th2) {
        if (th2 != null) {
            this.f60023a.cancel(false);
        }
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((Throwable) obj);
        return kotlin.l.f58020a;
    }

    @NotNull
    public final String toString() {
        return "CancelFutureOnCancel[" + this.f60023a + ']';
    }
}
