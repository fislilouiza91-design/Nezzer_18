package gz1;

import java.io.IOException;
import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v implements b0 {
    public final OutputStream a;
    public final e0 b;

    public v(@NotNull OutputStream outputStream, @NotNull e0 e0Var) {
        this.a = outputStream;
        this.b = e0Var;
    }

    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        b.b(source.b, 0L, j);
        while (j > 0) {
            this.b.f();
            z zVar = source.a;
            kotlin.jvm.internal.i.c(zVar);
            int iMin = (int) Math.min(j, zVar.c - zVar.b);
            this.a.write(zVar.a, zVar.b, iMin);
            int i = zVar.b + iMin;
            zVar.b = i;
            long j2 = iMin;
            j -= j2;
            source.b -= j2;
            if (i == zVar.c) {
                source.a = zVar.a();
                a0.a(zVar);
            }
        }
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // gz1.b0
    @NotNull
    public final e0 d() {
        return this.b;
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() throws IOException {
        this.a.flush();
    }

    @NotNull
    public final String toString() {
        return "sink(" + this.a + ')';
    }
}
