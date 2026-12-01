package gz1;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements b0 {
    public boolean a;
    public final x b;
    public final Deflater c;

    public k(@NotNull x xVar, @NotNull Deflater deflater) {
        this.b = xVar;
        this.c = deflater;
    }

    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        b.b(source.b, 0L, j);
        while (j > 0) {
            z zVar = source.a;
            kotlin.jvm.internal.i.c(zVar);
            int iMin = (int) Math.min(j, zVar.c - zVar.b);
            this.c.setInput(zVar.a, zVar.b, iMin);
            f(false);
            long j2 = iMin;
            source.b -= j2;
            int i = zVar.b + iMin;
            zVar.b = i;
            if (i == zVar.c) {
                source.a = zVar.a();
                a0.a(zVar);
            }
            j -= j2;
        }
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.c;
        if (this.a) {
            return;
        }
        deflater.finish();
        f(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.a = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // gz1.b0
    @NotNull
    public final e0 d() {
        return this.b.c.d();
    }

    @IgnoreJRERequirement
    public final void f(boolean z) throws IOException {
        g gVar;
        z zVarN0;
        int iDeflate;
        x xVar = this.b;
        while (true) {
            gVar = xVar.a;
            zVarN0 = gVar.n0(1);
            Deflater deflater = this.c;
            byte[] bArr = zVarN0.a;
            if (z) {
                int i = zVarN0.c;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                int i2 = zVarN0.c;
                iDeflate = deflater.deflate(bArr, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                zVarN0.c += iDeflate;
                gVar.b += (long) iDeflate;
                xVar.f();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (zVarN0.b == zVarN0.c) {
            gVar.a = zVarN0.a();
            a0.a(zVarN0);
        }
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() throws IOException {
        f(true);
        this.b.flush();
    }

    @NotNull
    public final String toString() {
        return "DeflaterSink(" + this.b + ')';
    }
}
