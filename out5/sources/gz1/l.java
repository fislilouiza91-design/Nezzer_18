package gz1;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l implements b0 {

    @NotNull
    public final b0 a;

    public l(@NotNull b0 delegate) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        this.a = delegate;
    }

    @Override // gz1.b0
    public void a0(@NotNull g source, long j) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        this.a.a0(source, j);
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // gz1.b0
    @NotNull
    public final e0 d() {
        return this.a.d();
    }

    @Override // gz1.b0, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '(' + this.a + ')';
    }
}
