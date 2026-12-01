package gz1;

import java.io.IOException;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements d0 {
    public final InputStream a;
    public final e0 b;

    public r(@NotNull InputStream input, @NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(input, "input");
        this.a = input;
        this.b = e0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.b;
    }

    @NotNull
    public final String toString() {
        return "source(" + this.a + ')';
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) throws IOException {
        kotlin.jvm.internal.i.f(sink, "sink");
        if (j == 0) {
            return 0L;
        }
        if (!(j >= 0)) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
        }
        try {
            this.b.f();
            z zVarN0 = sink.n0(1);
            int i = this.a.read(zVarN0.a, zVarN0.c, (int) Math.min(j, 8192 - zVarN0.c));
            if (i != -1) {
                zVarN0.c += i;
                long j2 = i;
                sink.b += j2;
                return j2;
            }
            if (zVarN0.b != zVarN0.c) {
                return -1L;
            }
            sink.a = zVarN0.a();
            a0.a(zVarN0);
            return -1L;
        } catch (AssertionError e) {
            if (s.c(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }
}
