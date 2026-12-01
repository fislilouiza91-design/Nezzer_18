package gz1;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements d0 {
    public byte a;
    public final y b;
    public final Inflater c;
    public final q d;
    public final CRC32 e;

    public p(@NotNull d0 source) {
        kotlin.jvm.internal.i.f(source, "source");
        y yVar = new y(source);
        this.b = yVar;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new q(yVar, inflater);
        this.e = new CRC32();
    }

    public static void f(int i, int i2, String str) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.b.c.d();
    }

    public final void h(g gVar, long j, long j2) {
        z zVar = gVar.a;
        kotlin.jvm.internal.i.c(zVar);
        while (true) {
            int i = zVar.c;
            int i2 = zVar.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            zVar = zVar.f;
            kotlin.jvm.internal.i.c(zVar);
        }
        while (j2 > 0) {
            int i3 = (int) (((long) zVar.b) + j);
            int iMin = (int) Math.min(zVar.c - i3, j2);
            this.e.update(zVar.a, i3, iMin);
            j2 -= (long) iMin;
            zVar = zVar.f;
            kotlin.jvm.internal.i.c(zVar);
            j = 0;
        }
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) throws IOException {
        long j2;
        long j3;
        g gVar;
        p pVar = this;
        kotlin.jvm.internal.i.f(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = pVar.a;
        CRC32 crc32 = pVar.e;
        y yVar = pVar.b;
        if (b == 0) {
            yVar.C(10L);
            g gVar2 = yVar.a;
            byte bA = gVar2.A(3L);
            boolean z = ((bA >> 1) & 1) == 1;
            if (z) {
                pVar.h(yVar.a, 0L, 10L);
            }
            f(8075, yVar.A(), "ID1ID2");
            yVar.E(8L);
            if (((bA >> 2) & 1) == 1) {
                yVar.C(2L);
                if (z) {
                    j2 = -1;
                    j3 = 2;
                    h(yVar.a, 0L, 2L);
                } else {
                    j3 = 2;
                    j2 = -1;
                }
                short sF0 = gVar2.f0();
                long j4 = (short) (((sF0 & 255) << 8) | ((sF0 & 65280) >>> 8));
                yVar.C(j4);
                if (z) {
                    h(yVar.a, 0L, j4);
                }
                yVar.E(j4);
            } else {
                j3 = 2;
                j2 = -1;
            }
            if (((bA >> 3) & 1) == 1) {
                gVar = gVar2;
                long jH = yVar.h((byte) 0, 0L, Long.MAX_VALUE);
                if (jH == j2) {
                    throw new EOFException();
                }
                if (z) {
                    h(yVar.a, 0L, jH + 1);
                }
                yVar.E(jH + 1);
            } else {
                gVar = gVar2;
            }
            if (((bA >> 4) & 1) == 1) {
                long jH2 = yVar.h((byte) 0, 0L, Long.MAX_VALUE);
                if (jH2 == j2) {
                    throw new EOFException();
                }
                if (z) {
                    pVar = this;
                    pVar.h(yVar.a, 0L, jH2 + 1);
                } else {
                    pVar = this;
                }
                yVar.E(jH2 + 1);
            } else {
                pVar = this;
            }
            if (z) {
                yVar.C(j3);
                short sF1 = gVar.f0();
                f((short) (((sF1 & 255) << 8) | ((sF1 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            pVar.a = (byte) 1;
        } else {
            j2 = -1;
        }
        if (pVar.a == 1) {
            long j5 = sink.b;
            long jV = pVar.d.v(sink, j);
            if (jV != j2) {
                pVar.h(sink, j5, jV);
                return jV;
            }
            pVar.a = (byte) 2;
        }
        if (pVar.a == 2) {
            yVar.C(4L);
            g gVar3 = yVar.a;
            f(b.c(gVar3.S()), (int) crc32.getValue(), "CRC");
            yVar.C(4L);
            f(b.c(gVar3.S()), (int) pVar.c.getBytesWritten(), "ISIZE");
            pVar.a = (byte) 3;
            if (!yVar.f()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return j2;
    }
}
