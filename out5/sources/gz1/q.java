package gz1;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q implements d0 {
    public int a;
    public boolean b;
    public final y c;
    public final Inflater d;

    public q(@NotNull y yVar, @NotNull Inflater inflater) {
        this.c = yVar;
        this.d = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.b) {
            return;
        }
        this.d.end();
        this.b = true;
        this.c.close();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.c.c.d();
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) throws IOException {
        long j2;
        kotlin.jvm.internal.i.f(sink, "sink");
        while (j >= 0) {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            y yVar = this.c;
            Inflater inflater = this.d;
            if (j == 0) {
                j2 = 0;
            } else {
                try {
                    z zVarN0 = sink.n0(1);
                    int iMin = (int) Math.min(j, 8192 - zVarN0.c);
                    if (inflater.needsInput() && !yVar.f()) {
                        z zVar = yVar.a.a;
                        kotlin.jvm.internal.i.c(zVar);
                        int i = zVar.c;
                        int i2 = zVar.b;
                        int i3 = i - i2;
                        this.a = i3;
                        inflater.setInput(zVar.a, i2, i3);
                    }
                    int iInflate = inflater.inflate(zVarN0.a, zVarN0.c, iMin);
                    int i4 = this.a;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.a -= remaining;
                        yVar.E(remaining);
                    }
                    if (iInflate > 0) {
                        zVarN0.c += iInflate;
                        j2 = iInflate;
                        sink.b += j2;
                    } else {
                        if (zVarN0.b == zVarN0.c) {
                            sink.a = zVarN0.a();
                            a0.a(zVarN0);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (yVar.f()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
    }
}
