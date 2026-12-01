package gz1;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class m implements d0 {

    @NotNull
    public final d0 a;

    public m(@NotNull d0 delegate) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        this.a = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.a.d();
    }

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '(' + this.a + ')';
    }

    @Override // gz1.d0
    public long v(@NotNull g sink, long j) throws IOException {
        kotlin.jvm.internal.i.f(sink, "sink");
        return this.a.v(sink, j);
    }
}
