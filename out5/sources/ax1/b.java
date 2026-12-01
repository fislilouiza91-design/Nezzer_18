package ax1;

import kotlinx.coroutines.scheduling.CoroutineScheduler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends e {

    @NotNull
    public static final b d;

    static {
        int i = j.c;
        int i2 = j.d;
        long j = j.e;
        String str = j.a;
        b bVar = new b();
        bVar.c = new CoroutineScheduler(i, i2, str, j);
        d = bVar;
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
