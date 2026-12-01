package gz1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.JvmField;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y implements j {

    @JvmField
    @NotNull
    public final g a;

    @JvmField
    public boolean b;

    @JvmField
    @NotNull
    public final d0 c;

    public y(@NotNull d0 source) {
        kotlin.jvm.internal.i.f(source, "source");
        this.c = source;
        this.a = new g();
    }

    public final short A() throws EOFException {
        C(2L);
        return this.a.f0();
    }

    @NotNull
    public final String B(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "limit < 0: ").toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b = (byte) 10;
        long jH = h(b, 0L, j2);
        g gVar = this.a;
        if (jH != -1) {
            return hz1.a.a(gVar, jH);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && gVar.A(j2 - 1) == ((byte) 13) && request(j2 + 1) && gVar.A(j2) == b) {
            return hz1.a.a(gVar, j2);
        }
        g gVar2 = new g();
        gVar.n(gVar2, 0L, Math.min(32, gVar.b));
        throw new EOFException("\\n not found: limit=" + Math.min(gVar.b, j) + " content=" + gVar2.G(gVar2.b).hex() + "…");
    }

    public final void C(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    public final void E(long j) throws EOFException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            g gVar = this.a;
            if (gVar.b == 0) {
                if (this.c.v(gVar, 8192) == -1) {
                    throw new EOFException();
                }
            }
            long jMin = Math.min(j, gVar.b);
            gVar.l0(jMin);
            j -= jMin;
        }
    }

    @Override // gz1.j
    @NotNull
    public final byte[] O() throws IOException {
        d0 d0Var = this.c;
        g gVar = this.a;
        gVar.K(d0Var);
        return gVar.F(gVar.b);
    }

    @Override // gz1.j
    public final int P(@NotNull u options) throws EOFException {
        g gVar;
        kotlin.jvm.internal.i.f(options, "options");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        do {
            gVar = this.a;
            int iB = hz1.a.b(gVar, options, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                gVar.l0(options.a[iB].size());
                return iB;
            }
        } while (this.c.v(gVar, 8192) != -1);
        return -1;
    }

    @Override // gz1.j
    public final long V(@NotNull g gVar) {
        g gVar2;
        long j = 0;
        while (true) {
            d0 d0Var = this.c;
            gVar2 = this.a;
            if (d0Var.v(gVar2, 8192) == -1) {
                break;
            }
            long jK = gVar2.k();
            if (jK > 0) {
                j += jK;
                gVar.a0(gVar2, jK);
            }
        }
        long j2 = gVar2.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        gVar.a0(gVar2, j2);
        return j3;
    }

    @Override // gz1.j
    @NotNull
    public final String Z(@NotNull Charset charset) throws IOException {
        g gVar = this.a;
        gVar.K(this.c);
        return gVar.h0(gVar.b, charset);
    }

    @Override // gz1.j, gz1.i
    @NotNull
    public final g c() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.close();
        this.a.f();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.c.d();
    }

    public final boolean f() {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.a;
        if (gVar.z()) {
            return this.c.v(gVar, (long) 8192) == -1;
        }
        return false;
    }

    public final long h(byte b, long j, long j2) {
        z zVar;
        long j3;
        long j4;
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        if (j2 < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j2, "fromIndex=0 toIndex=").toString());
        }
        while (jMax < j2) {
            g gVar = this.a;
            gVar.getClass();
            long j5 = 0;
            if (!(0 <= jMax && j2 >= jMax)) {
                throw new IllegalArgumentException(("size=" + gVar.b + " fromIndex=" + jMax + " toIndex=" + j2).toString());
            }
            long j6 = gVar.b;
            long j7 = j2 > j6 ? j6 : j2;
            if (jMax == j7 || (zVar = gVar.a) == null) {
                j3 = -1;
                j4 = -1;
                break;
            }
            if (j6 - jMax >= jMax) {
                j3 = -1;
                while (true) {
                    long j8 = ((long) (zVar.c - zVar.b)) + j5;
                    if (j8 > jMax) {
                        break;
                    }
                    zVar = zVar.f;
                    kotlin.jvm.internal.i.c(zVar);
                    j5 = j8;
                }
                long j9 = jMax;
                while (true) {
                    if (j5 >= j7) {
                        j4 = -1;
                        break;
                    }
                    int iMin = (int) Math.min(zVar.c, (((long) zVar.b) + j7) - j5);
                    for (int i = (int) ((((long) zVar.b) + j9) - j5); i < iMin; i++) {
                        if (zVar.a[i] == b) {
                            j4 = ((long) (i - zVar.b)) + j5;
                            break;
                        }
                    }
                    j9 = ((long) (zVar.c - zVar.b)) + j5;
                    zVar = zVar.f;
                    kotlin.jvm.internal.i.c(zVar);
                    j5 = j9;
                }
            } else {
                while (j6 > jMax) {
                    zVar = zVar.g;
                    kotlin.jvm.internal.i.c(zVar);
                    j6 -= (long) (zVar.c - zVar.b);
                }
                long j10 = jMax;
                while (true) {
                    if (j6 >= j7) {
                        j3 = -1;
                        j4 = -1;
                        break;
                    }
                    j3 = -1;
                    int iMin2 = (int) Math.min(zVar.c, (((long) zVar.b) + j7) - j6);
                    int i2 = (int) ((((long) zVar.b) + j10) - j6);
                    while (true) {
                        if (i2 >= iMin2) {
                            j10 = j6 + ((long) (zVar.c - zVar.b));
                            zVar = zVar.f;
                            kotlin.jvm.internal.i.c(zVar);
                            j6 = j10;
                        } else if (zVar.a[i2] == b) {
                            j4 = ((long) (i2 - zVar.b)) + j6;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (j4 != j3) {
                return j4;
            }
            g gVar2 = this.a;
            long j11 = gVar2.b;
            if (j11 >= j2) {
                return j3;
            }
            if (this.c.v(gVar2, 8192) == j3) {
                return j3;
            }
            jMax = Math.max(jMax, j11);
        }
        return -1L;
    }

    public final long i(@NotNull ByteString targetBytes) {
        long j;
        int i;
        int i2;
        int i3;
        int i4;
        kotlin.jvm.internal.i.f(targetBytes, "targetBytes");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            g gVar = this.a;
            gVar.getClass();
            kotlin.jvm.internal.i.f(targetBytes, "targetBytes");
            if (!(jMax >= 0)) {
                throw new IllegalArgumentException(androidx.credentials.e.b(jMax, "fromIndex < 0: ").toString());
            }
            z zVar = gVar.a;
            if (zVar != null) {
                long j2 = gVar.b;
                if (j2 - jMax < jMax) {
                    while (j2 > jMax) {
                        zVar = zVar.g;
                        kotlin.jvm.internal.i.c(zVar);
                        j2 -= (long) (zVar.c - zVar.b);
                    }
                    if (targetBytes.size() == 2) {
                        byte b = targetBytes.getByte(0);
                        byte b2 = targetBytes.getByte(1);
                        long j3 = jMax;
                        while (true) {
                            if (j2 < gVar.b) {
                                i3 = (int) ((((long) zVar.b) + j3) - j2);
                                int i5 = zVar.c;
                                while (true) {
                                    if (i3 >= i5) {
                                        j3 = ((long) (zVar.c - zVar.b)) + j2;
                                        zVar = zVar.f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j2 = j3;
                                    } else {
                                        byte b3 = zVar.a[i3];
                                        if (b3 == b || b3 == b2) {
                                            i4 = zVar.b;
                                            j = ((long) (i3 - i4)) + j2;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                            } else {
                                j = -1;
                            }
                        }
                    } else {
                        byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                        long j4 = jMax;
                        while (true) {
                            if (j2 < gVar.b) {
                                i3 = (int) ((((long) zVar.b) + j4) - j2);
                                int i6 = zVar.c;
                                while (true) {
                                    if (i3 < i6) {
                                        byte b4 = zVar.a[i3];
                                        int length = bArrInternalArray$okio.length;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= length) {
                                                i3++;
                                            } else if (b4 == bArrInternalArray$okio[i7]) {
                                                i4 = zVar.b;
                                                j = ((long) (i3 - i4)) + j2;
                                            } else {
                                                i7++;
                                            }
                                        }
                                    } else {
                                        j4 = ((long) (zVar.c - zVar.b)) + j2;
                                        zVar = zVar.f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j2 = j4;
                                    }
                                }
                            } else {
                                j = -1;
                            }
                        }
                    }
                } else {
                    long j5 = 0;
                    while (true) {
                        long j6 = j5 + ((long) (zVar.c - zVar.b));
                        if (j6 > jMax) {
                            break;
                        }
                        zVar = zVar.f;
                        kotlin.jvm.internal.i.c(zVar);
                        j5 = j6;
                    }
                    if (targetBytes.size() == 2) {
                        byte b5 = targetBytes.getByte(0);
                        byte b6 = targetBytes.getByte(1);
                        long j7 = jMax;
                        while (true) {
                            if (j5 < gVar.b) {
                                i = (int) ((((long) zVar.b) + j7) - j5);
                                int i8 = zVar.c;
                                while (true) {
                                    if (i >= i8) {
                                        j7 = j5 + ((long) (zVar.c - zVar.b));
                                        zVar = zVar.f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j5 = j7;
                                    } else {
                                        byte b7 = zVar.a[i];
                                        if (b7 == b5 || b7 == b6) {
                                            i2 = zVar.b;
                                            j = ((long) (i - i2)) + j5;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            } else {
                                j = -1;
                            }
                        }
                    } else {
                        byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
                        long j8 = jMax;
                        while (true) {
                            if (j5 < gVar.b) {
                                i = (int) ((((long) zVar.b) + j8) - j5);
                                int i9 = zVar.c;
                                while (true) {
                                    if (i < i9) {
                                        byte b8 = zVar.a[i];
                                        int length2 = bArrInternalArray$okio2.length;
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= length2) {
                                                i++;
                                            } else if (b8 == bArrInternalArray$okio2[i10]) {
                                                i2 = zVar.b;
                                                j = ((long) (i - i2)) + j5;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    } else {
                                        j8 = j5 + ((long) (zVar.c - zVar.b));
                                        zVar = zVar.f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j5 = j8;
                                    }
                                }
                            } else {
                                j = -1;
                            }
                        }
                    }
                }
            } else {
                j = -1;
            }
            if (j != -1) {
                return j;
            }
            long j9 = gVar.b;
            if (this.c.v(gVar, 8192) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j9);
        }
    }

    @Override // gz1.j
    @NotNull
    public final InputStream i0() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.b;
    }

    public final boolean k(long j, @NotNull ByteString bytes) {
        kotlin.jvm.internal.i.f(bytes, "bytes");
        int size = bytes.size();
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        if (j >= 0 && size >= 0 && bytes.size() >= size) {
            for (int i = 0; i < size; i++) {
                long j2 = ((long) i) + j;
                if (request(1 + j2) && this.a.A(j2) == bytes.getByte(i)) {
                }
            }
            return true;
        }
        return false;
    }

    public final byte n() throws EOFException {
        C(1L);
        return this.a.B();
    }

    @Override // gz1.j
    @NotNull
    public final y peek() {
        return s.b(new w(this));
    }

    @NotNull
    public final ByteString r(long j) throws EOFException {
        C(j);
        return this.a.G(j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@NotNull ByteBuffer sink) {
        kotlin.jvm.internal.i.f(sink, "sink");
        g gVar = this.a;
        if (gVar.b == 0) {
            if (this.c.v(gVar, 8192) == -1) {
                return -1;
            }
        }
        return gVar.read(sink);
    }

    @Override // gz1.j
    public final boolean request(long j) {
        g gVar;
        if (j < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
        }
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        do {
            gVar = this.a;
            if (gVar.b >= j) {
                return true;
            }
        } while (this.c.v(gVar, 8192) != -1);
        return false;
    }

    public final long s() throws EOFException {
        g gVar;
        C(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            boolean zRequest = request(j2);
            gVar = this.a;
            if (!zRequest) {
                break;
            }
            byte bA = gVar.A(j);
            if ((bA < ((byte) 48) || bA > ((byte) 57)) && !(j == 0 && bA == ((byte) 45))) {
                if (j != 0) {
                    break;
                }
                kotlin.text.c.a(16);
                kotlin.text.c.a(16);
                String string = Integer.toString(bA, 16);
                kotlin.jvm.internal.i.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x".concat(string));
            }
            j = j2;
        }
        if (gVar.b == 0) {
            throw new EOFException();
        }
        int i = 0;
        long j3 = -7;
        boolean z = false;
        long j4 = 0;
        boolean z2 = false;
        do {
            z zVar = gVar.a;
            kotlin.jvm.internal.i.c(zVar);
            int i2 = zVar.b;
            int i3 = zVar.c;
            while (i2 < i3) {
                byte b = zVar.a[i2];
                byte b2 = (byte) 48;
                if (b >= b2 && b <= ((byte) 57)) {
                    int i4 = b2 - b;
                    if (j4 < -922337203685477580L || (j4 == -922337203685477580L && i4 < j3)) {
                        g gVar2 = new g();
                        gVar2.r0(j4);
                        gVar2.q0(b);
                        if (!z) {
                            gVar2.B();
                        }
                        throw new NumberFormatException("Number too large: ".concat(gVar2.j0()));
                    }
                    j4 = (j4 * 10) + ((long) i4);
                } else {
                    if (b != ((byte) 45) || i != 0) {
                        if (i == 0) {
                            throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x".concat(b.d(b)));
                        }
                        z2 = true;
                        break;
                    }
                    j3--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                gVar.a = zVar.a();
                a0.a(zVar);
            } else {
                zVar.b = i2;
            }
            if (z2) {
                break;
            }
        } while (gVar.a != null);
        gVar.b -= (long) i;
        return z ? j4 : -j4;
    }

    @NotNull
    public final String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) {
        kotlin.jvm.internal.i.f(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
        }
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.a;
        if (gVar.b == 0) {
            if (this.c.v(gVar, 8192) == -1) {
                return -1L;
            }
        }
        return gVar.v(sink, Math.min(j, gVar.b));
    }

    public final long y() throws EOFException {
        g gVar;
        int i;
        C(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            boolean zRequest = request(i3);
            gVar = this.a;
            if (!zRequest) {
                break;
            }
            byte bA = gVar.A(i2);
            if ((bA < ((byte) 48) || bA > ((byte) 57)) && ((bA < ((byte) 97) || bA > ((byte) 102)) && (bA < ((byte) 65) || bA > ((byte) 70)))) {
                if (i2 != 0) {
                    break;
                }
                kotlin.text.c.a(16);
                kotlin.text.c.a(16);
                String string = Integer.toString(bA, 16);
                kotlin.jvm.internal.i.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i2 = i3;
        }
        if (gVar.b == 0) {
            throw new EOFException();
        }
        int i4 = 0;
        long j = 0;
        boolean z = false;
        do {
            z zVar = gVar.a;
            kotlin.jvm.internal.i.c(zVar);
            int i5 = zVar.b;
            int i6 = zVar.c;
            while (i5 < i6) {
                byte b = zVar.a[i5];
                byte b2 = (byte) 48;
                if (b < b2 || b > ((byte) 57)) {
                    byte b3 = (byte) 97;
                    if ((b < b3 || b > ((byte) 102)) && (b < (b3 = (byte) 65) || b > ((byte) 70))) {
                        if (i4 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(b.d(b)));
                        }
                        z = true;
                        break;
                    }
                    i = (b - b3) + 10;
                } else {
                    i = b - b2;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    g gVar2 = new g();
                    gVar2.s0(j);
                    gVar2.q0(b);
                    throw new NumberFormatException("Number too large: ".concat(gVar2.j0()));
                }
                j = (j << 4) | ((long) i);
                i5++;
                i4++;
            }
            if (i5 == i6) {
                gVar.a = zVar.a();
                a0.a(zVar);
            } else {
                zVar.b = i5;
            }
            if (z) {
                break;
            }
        } while (gVar.a != null);
        gVar.b -= (long) i4;
        return j;
    }

    public final int z() throws EOFException {
        C(4L);
        return this.a.S();
    }

    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            y yVar = y.this;
            if (yVar.b) {
                throw new IOException("closed");
            }
            return (int) Math.min(yVar.a.b, Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            y.this.close();
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            y yVar = y.this;
            if (yVar.b) {
                throw new IOException("closed");
            }
            g gVar = yVar.a;
            if (gVar.b == 0) {
                if (yVar.c.v(gVar, 8192) == -1) {
                    return -1;
                }
            }
            return gVar.B() & 255;
        }

        @NotNull
        public final String toString() {
            return y.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] data, int i, int i2) throws IOException {
            kotlin.jvm.internal.i.f(data, "data");
            y yVar = y.this;
            if (!yVar.b) {
                b.b(data.length, i, i2);
                g gVar = yVar.a;
                if (gVar.b == 0) {
                    if (yVar.c.v(gVar, 8192) == -1) {
                        return -1;
                    }
                }
                return gVar.read(data, i, i2);
            }
            throw new IOException("closed");
        }
    }
}
