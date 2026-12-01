package gz1;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements b0 {
    public final x a;

    @NotNull
    public final Deflater b;
    public final k c;
    public boolean d;
    public final CRC32 e;

    public o(@NotNull i iVar) {
        x xVar = new x(iVar);
        this.a = xVar;
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        this.c = new k(xVar, deflater);
        this.e = new CRC32();
        g gVar = xVar.a;
        gVar.u0(8075);
        gVar.q0(8);
        gVar.q0(0);
        gVar.t0(0);
        gVar.q0(0);
        gVar.q0(0);
    }

    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return;
        }
        z zVar = source.a;
        kotlin.jvm.internal.i.c(zVar);
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, zVar.c - zVar.b);
            this.e.update(zVar.a, zVar.b, iMin);
            j2 -= (long) iMin;
            zVar = zVar.f;
            kotlin.jvm.internal.i.c(zVar);
        }
        this.c.a0(source, j);
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.b;
        x xVar = this.a;
        if (this.d) {
            return;
        }
        try {
            k kVar = this.c;
            kVar.c.finish();
            kVar.f(false);
            int value = (int) this.e.getValue();
            boolean z = xVar.b;
            g gVar = xVar.a;
            if (z) {
                throw new IllegalStateException("closed");
            }
            gVar.t0(b.c(value));
            xVar.f();
            int bytesRead = (int) deflater.getBytesRead();
            if (xVar.b) {
                throw new IllegalStateException("closed");
            }
            gVar.t0(b.c(bytesRead));
            xVar.f();
            th = null;
            try {
                deflater.end();
            } catch (Throwable th) {
                if (th == null) {
                    th = th;
                }
            }
            try {
                xVar.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.d = true;
            if (th != null) {
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // gz1.b0
    @NotNull
    public final e0 d() {
        return this.a.c.d();
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() throws IOException {
        this.c.flush();
    }
}
