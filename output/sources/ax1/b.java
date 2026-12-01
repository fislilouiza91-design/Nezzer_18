package ax1;

import kotlinx.coroutines.scheduling.CoroutineScheduler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f5308d;

    static {
        int i12 = j.f5317c;
        int i13 = j.f5318d;
        long j12 = j.f5319e;
        String str = j.f5315a;
        b bVar = new b();
        bVar.f5310c = new CoroutineScheduler(i12, i13, str, j12);
        f5308d = bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.z
    @NotNull
    public final String toString() {
        return "Dispatchers.Default";
    }
}
