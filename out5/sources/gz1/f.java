package gz1;

import java.io.EOFException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements b0 {
    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) throws EOFException {
        kotlin.jvm.internal.i.f(source, "source");
        source.l0(j);
    }

    @Override // gz1.b0
    @NotNull
    public final e0 d() {
        return e0.d;
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() {
    }
}
