package gz1;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final g f54260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public boolean f54261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public final d0 f54262c;

    public y(@NotNull d0 source) {
        kotlin.jvm.internal.i.f(source, "source");
        this.f54262c = source;
        this.f54260a = new g();
    }

    public final short A() throws EOFException {
        C(2L);
        return this.f54260a.f0();
    }

    @NotNull
    public final String B(long j12) throws EOFException {
        if (j12 < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j12, "limit < 0: ").toString());
        }
        long j13 = j12 == Long.MAX_VALUE ? Long.MAX_VALUE : j12 + 1;
        byte b12 = (byte) 10;
        long jH = h(b12, 0L, j13);
        g gVar = this.f54260a;
        if (jH != -1) {
            return hz1.a.a(gVar, jH);
        }
        if (j13 < Long.MAX_VALUE && request(j13) && gVar.A(j13 - 1) == ((byte) 13) && request(j13 + 1) && gVar.A(j13) == b12) {
            return hz1.a.a(gVar, j13);
        }
        g gVar2 = new g();
        gVar.n(gVar2, 0L, Math.min(32, gVar.f54220b));
        throw new EOFException("\\n not found: limit=" + Math.min(gVar.f54220b, j12) + " content=" + gVar2.G(gVar2.f54220b).hex() + "…");
    }

    public final void C(long j12) throws EOFException {
        if (!request(j12)) {
            throw new EOFException();
        }
    }

    public final void E(long j12) throws EOFException {
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        while (j12 > 0) {
            g gVar = this.f54260a;
            if (gVar.f54220b == 0) {
                if (this.f54262c.v(gVar, 8192) == -1) {
                    throw new EOFException();
                }
            }
            long jMin = Math.min(j12, gVar.f54220b);
            gVar.l0(jMin);
            j12 -= jMin;
        }
    }

    @Override // gz1.j
    @NotNull
    public final byte[] O() throws IOException {
        d0 d0Var = this.f54262c;
        g gVar = this.f54260a;
        gVar.K(d0Var);
        return gVar.F(gVar.f54220b);
    }

    @Override // gz1.j
    public final int P(@NotNull u options) throws EOFException {
        g gVar;
        kotlin.jvm.internal.i.f(options, "options");
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        do {
            gVar = this.f54260a;
            int iB = hz1.a.b(gVar, options, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                gVar.l0(options.f54247a[iB].size());
                return iB;
            }
        } while (this.f54262c.v(gVar, 8192) != -1);
        return -1;
    }

    @Override // gz1.j
    public final long V(@NotNull g gVar) {
        g gVar2;
        long j12 = 0;
        while (true) {
            d0 d0Var = this.f54262c;
            gVar2 = this.f54260a;
            if (d0Var.v(gVar2, 8192) == -1) {
                break;
            }
            long jK = gVar2.k();
            if (jK > 0) {
                j12 += jK;
                gVar.a0(gVar2, jK);
            }
        }
        long j13 = gVar2.f54220b;
        if (j13 <= 0) {
            return j12;
        }
        long j14 = j12 + j13;
        gVar.a0(gVar2, j13);
        return j14;
    }

    @Override // gz1.j
    @NotNull
    public final String Z(@NotNull Charset charset) throws IOException {
        g gVar = this.f54260a;
        gVar.K(this.f54262c);
        return gVar.h0(gVar.f54220b, charset);
    }

    @Override // gz1.j, gz1.i
    @NotNull
    public final g c() {
        return this.f54260a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f54261b) {
            return;
        }
        this.f54261b = true;
        this.f54262c.close();
        this.f54260a.f();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.f54262c.d();
    }

    public final boolean f() {
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.f54260a;
        if (gVar.z()) {
            return this.f54262c.v(gVar, (long) 8192) == -1;
        }
        return false;
    }

    public final long h(byte b12, long j12, long j13) {
        z zVar;
        long j14;
        long j15;
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        if (j13 < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j13, "fromIndex=0 toIndex=").toString());
        }
        while (jMax < j13) {
            g gVar = this.f54260a;
            gVar.getClass();
            long j16 = 0;
            if (!(0 <= jMax && j13 >= jMax)) {
                throw new IllegalArgumentException(("size=" + gVar.f54220b + " fromIndex=" + jMax + " toIndex=" + j13).toString());
            }
            long j17 = gVar.f54220b;
            long j18 = j13 > j17 ? j17 : j13;
            if (jMax == j18 || (zVar = gVar.f54219a) == null) {
                j14 = -1;
                j15 = -1;
                break;
            }
            if (j17 - jMax >= jMax) {
                j14 = -1;
                while (true) {
                    long j19 = ((long) (zVar.f54266c - zVar.f54265b)) + j16;
                    if (j19 > jMax) {
                        break;
                    }
                    zVar = zVar.f54269f;
                    kotlin.jvm.internal.i.c(zVar);
                    j16 = j19;
                }
                long j22 = jMax;
                while (true) {
                    if (j16 >= j18) {
                        j15 = -1;
                        break;
                    }
                    int iMin = (int) Math.min(zVar.f54266c, (((long) zVar.f54265b) + j18) - j16);
                    for (int i12 = (int) ((((long) zVar.f54265b) + j22) - j16); i12 < iMin; i12++) {
                        if (zVar.f54264a[i12] == b12) {
                            j15 = ((long) (i12 - zVar.f54265b)) + j16;
                            break;
                        }
                    }
                    j22 = ((long) (zVar.f54266c - zVar.f54265b)) + j16;
                    zVar = zVar.f54269f;
                    kotlin.jvm.internal.i.c(zVar);
                    j16 = j22;
                }
            } else {
                while (j17 > jMax) {
                    zVar = zVar.f54270g;
                    kotlin.jvm.internal.i.c(zVar);
                    j17 -= (long) (zVar.f54266c - zVar.f54265b);
                }
                long j23 = jMax;
                while (true) {
                    if (j17 >= j18) {
                        j14 = -1;
                        j15 = -1;
                        break;
                    }
                    j14 = -1;
                    int iMin2 = (int) Math.min(zVar.f54266c, (((long) zVar.f54265b) + j18) - j17);
                    int i13 = (int) ((((long) zVar.f54265b) + j23) - j17);
                    while (true) {
                        if (i13 >= iMin2) {
                            j23 = j17 + ((long) (zVar.f54266c - zVar.f54265b));
                            zVar = zVar.f54269f;
                            kotlin.jvm.internal.i.c(zVar);
                            j17 = j23;
                        } else if (zVar.f54264a[i13] == b12) {
                            j15 = ((long) (i13 - zVar.f54265b)) + j17;
                        } else {
                            i13++;
                        }
                    }
                }
            }
            if (j15 != j14) {
                return j15;
            }
            g gVar2 = this.f54260a;
            long j24 = gVar2.f54220b;
            if (j24 >= j13) {
                return j14;
            }
            if (this.f54262c.v(gVar2, 8192) == j14) {
                return j14;
            }
            jMax = Math.max(jMax, j24);
        }
        return -1L;
    }

    public final long i(@NotNull ByteString targetBytes) {
        long j12;
        int i12;
        int i13;
        int i14;
        int i15;
        kotlin.jvm.internal.i.f(targetBytes, "targetBytes");
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            g gVar = this.f54260a;
            gVar.getClass();
            kotlin.jvm.internal.i.f(targetBytes, "targetBytes");
            if (!(jMax >= 0)) {
                throw new IllegalArgumentException(androidx.credentials.e.b(jMax, "fromIndex < 0: ").toString());
            }
            z zVar = gVar.f54219a;
            if (zVar != null) {
                long j13 = gVar.f54220b;
                if (j13 - jMax < jMax) {
                    while (j13 > jMax) {
                        zVar = zVar.f54270g;
                        kotlin.jvm.internal.i.c(zVar);
                        j13 -= (long) (zVar.f54266c - zVar.f54265b);
                    }
                    if (targetBytes.size() == 2) {
                        byte b12 = targetBytes.getByte(0);
                        byte b13 = targetBytes.getByte(1);
                        long j14 = jMax;
                        while (true) {
                            if (j13 < gVar.f54220b) {
                                i14 = (int) ((((long) zVar.f54265b) + j14) - j13);
                                int i16 = zVar.f54266c;
                                while (true) {
                                    if (i14 >= i16) {
                                        j14 = ((long) (zVar.f54266c - zVar.f54265b)) + j13;
                                        zVar = zVar.f54269f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j13 = j14;
                                    } else {
                                        byte b14 = zVar.f54264a[i14];
                                        if (b14 == b12 || b14 == b13) {
                                            i15 = zVar.f54265b;
                                            j12 = ((long) (i14 - i15)) + j13;
                                        } else {
                                            i14++;
                                        }
                                    }
                                }
                            } else {
                                j12 = -1;
                            }
                        }
                    } else {
                        byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                        long j15 = jMax;
                        while (true) {
                            if (j13 < gVar.f54220b) {
                                i14 = (int) ((((long) zVar.f54265b) + j15) - j13);
                                int i17 = zVar.f54266c;
                                while (true) {
                                    if (i14 < i17) {
                                        byte b15 = zVar.f54264a[i14];
                                        int length = bArrInternalArray$okio.length;
                                        int i18 = 0;
                                        while (true) {
                                            if (i18 >= length) {
                                                i14++;
                                            } else if (b15 == bArrInternalArray$okio[i18]) {
                                                i15 = zVar.f54265b;
                                                j12 = ((long) (i14 - i15)) + j13;
                                            } else {
                                                i18++;
                                            }
                                        }
                                    } else {
                                        j15 = ((long) (zVar.f54266c - zVar.f54265b)) + j13;
                                        zVar = zVar.f54269f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j13 = j15;
                                    }
                                }
                            } else {
                                j12 = -1;
                            }
                        }
                    }
                } else {
                    long j16 = 0;
                    while (true) {
                        long j17 = j16 + ((long) (zVar.f54266c - zVar.f54265b));
                        if (j17 > jMax) {
                            break;
                        }
                        zVar = zVar.f54269f;
                        kotlin.jvm.internal.i.c(zVar);
                        j16 = j17;
                    }
                    if (targetBytes.size() == 2) {
                        byte b16 = targetBytes.getByte(0);
                        byte b17 = targetBytes.getByte(1);
                        long j18 = jMax;
                        while (true) {
                            if (j16 < gVar.f54220b) {
                                i12 = (int) ((((long) zVar.f54265b) + j18) - j16);
                                int i19 = zVar.f54266c;
                                while (true) {
                                    if (i12 >= i19) {
                                        j18 = j16 + ((long) (zVar.f54266c - zVar.f54265b));
                                        zVar = zVar.f54269f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j16 = j18;
                                    } else {
                                        byte b18 = zVar.f54264a[i12];
                                        if (b18 == b16 || b18 == b17) {
                                            i13 = zVar.f54265b;
                                            j12 = ((long) (i12 - i13)) + j16;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            } else {
                                j12 = -1;
                            }
                        }
                    } else {
                        byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
                        long j19 = jMax;
                        while (true) {
                            if (j16 < gVar.f54220b) {
                                i12 = (int) ((((long) zVar.f54265b) + j19) - j16);
                                int i22 = zVar.f54266c;
                                while (true) {
                                    if (i12 < i22) {
                                        byte b19 = zVar.f54264a[i12];
                                        int length2 = bArrInternalArray$okio2.length;
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 >= length2) {
                                                i12++;
                                            } else if (b19 == bArrInternalArray$okio2[i23]) {
                                                i13 = zVar.f54265b;
                                                j12 = ((long) (i12 - i13)) + j16;
                                            } else {
                                                i23++;
                                            }
                                        }
                                    } else {
                                        j19 = j16 + ((long) (zVar.f54266c - zVar.f54265b));
                                        zVar = zVar.f54269f;
                                        kotlin.jvm.internal.i.c(zVar);
                                        j16 = j19;
                                    }
                                }
                            } else {
                                j12 = -1;
                            }
                        }
                    }
                }
            } else {
                j12 = -1;
            }
            if (j12 != -1) {
                return j12;
            }
            long j22 = gVar.f54220b;
            if (this.f54262c.v(gVar, 8192) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j22);
        }
    }

    @Override // gz1.j
    @NotNull
    public final InputStream i0() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f54261b;
    }

    public final boolean k(long j12, @NotNull ByteString bytes) {
        kotlin.jvm.internal.i.f(bytes, "bytes");
        int size = bytes.size();
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        if (j12 >= 0 && size >= 0 && bytes.size() >= size) {
            for (int i12 = 0; i12 < size; i12++) {
                long j13 = ((long) i12) + j12;
                if (request(1 + j13) && this.f54260a.A(j13) == bytes.getByte(i12)) {
                }
            }
            return true;
        }
        return false;
    }

    public final byte n() throws EOFException {
        C(1L);
        return this.f54260a.B();
    }

    @Override // gz1.j
    @NotNull
    public final y peek() {
        return s.b(new w(this));
    }

    @NotNull
    public final ByteString r(long j12) throws EOFException {
        C(j12);
        return this.f54260a.G(j12);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@NotNull ByteBuffer sink) {
        kotlin.jvm.internal.i.f(sink, "sink");
        g gVar = this.f54260a;
        if (gVar.f54220b == 0) {
            if (this.f54262c.v(gVar, 8192) == -1) {
                return -1;
            }
        }
        return gVar.read(sink);
    }

    @Override // gz1.j
    public final boolean request(long j12) {
        g gVar;
        if (j12 < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j12, "byteCount < 0: ").toString());
        }
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        do {
            gVar = this.f54260a;
            if (gVar.f54220b >= j12) {
                return true;
            }
        } while (this.f54262c.v(gVar, 8192) != -1);
        return false;
    }

    public final long s() throws EOFException {
        g gVar;
        C(1L);
        long j12 = 0;
        while (true) {
            long j13 = j12 + 1;
            boolean zRequest = request(j13);
            gVar = this.f54260a;
            if (!zRequest) {
                break;
            }
            byte bA = gVar.A(j12);
            if ((bA < ((byte) 48) || bA > ((byte) 57)) && !(j12 == 0 && bA == ((byte) 45))) {
                if (j12 != 0) {
                    break;
                }
                kotlin.text.c.a(16);
                kotlin.text.c.a(16);
                String string = Integer.toString(bA, 16);
                kotlin.jvm.internal.i.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x".concat(string));
            }
            j12 = j13;
        }
        if (gVar.f54220b == 0) {
            throw new EOFException();
        }
        int i12 = 0;
        long j14 = -7;
        boolean z12 = false;
        long j15 = 0;
        boolean z13 = false;
        do {
            z zVar = gVar.f54219a;
            kotlin.jvm.internal.i.c(zVar);
            int i13 = zVar.f54265b;
            int i14 = zVar.f54266c;
            while (i13 < i14) {
                byte b12 = zVar.f54264a[i13];
                byte b13 = (byte) 48;
                if (b12 >= b13 && b12 <= ((byte) 57)) {
                    int i15 = b13 - b12;
                    if (j15 < -922337203685477580L || (j15 == -922337203685477580L && i15 < j14)) {
                        g gVar2 = new g();
                        gVar2.r0(j15);
                        gVar2.q0(b12);
                        if (!z12) {
                            gVar2.B();
                        }
                        throw new NumberFormatException("Number too large: ".concat(gVar2.j0()));
                    }
                    j15 = (j15 * 10) + ((long) i15);
                } else {
                    if (b12 != ((byte) 45) || i12 != 0) {
                        if (i12 == 0) {
                            throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x".concat(b.d(b12)));
                        }
                        z13 = true;
                        break;
                    }
                    j14--;
                    z12 = true;
                }
                i13++;
                i12++;
            }
            if (i13 == i14) {
                gVar.f54219a = zVar.a();
                a0.a(zVar);
            } else {
                zVar.f54265b = i13;
            }
            if (z13) {
                break;
            }
        } while (gVar.f54219a != null);
        gVar.f54220b -= (long) i12;
        return z12 ? j15 : -j15;
    }

    @NotNull
    public final String toString() {
        return "buffer(" + this.f54262c + ')';
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j12) {
        kotlin.jvm.internal.i.f(sink, "sink");
        if (j12 < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j12, "byteCount < 0: ").toString());
        }
        if (this.f54261b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.f54260a;
        if (gVar.f54220b == 0) {
            if (this.f54262c.v(gVar, 8192) == -1) {
                return -1L;
            }
        }
        return gVar.v(sink, Math.min(j12, gVar.f54220b));
    }

    public final long y() throws EOFException {
        g gVar;
        int i12;
        C(1L);
        int i13 = 0;
        while (true) {
            int i14 = i13 + 1;
            boolean zRequest = request(i14);
            gVar = this.f54260a;
            if (!zRequest) {
                break;
            }
            byte bA = gVar.A(i13);
            if ((bA < ((byte) 48) || bA > ((byte) 57)) && ((bA < ((byte) 97) || bA > ((byte) 102)) && (bA < ((byte) 65) || bA > ((byte) 70)))) {
                if (i13 != 0) {
                    break;
                }
                kotlin.text.c.a(16);
                kotlin.text.c.a(16);
                String string = Integer.toString(bA, 16);
                kotlin.jvm.internal.i.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i13 = i14;
        }
        if (gVar.f54220b == 0) {
            throw new EOFException();
        }
        int i15 = 0;
        long j12 = 0;
        boolean z12 = false;
        do {
            z zVar = gVar.f54219a;
            kotlin.jvm.internal.i.c(zVar);
            int i16 = zVar.f54265b;
            int i17 = zVar.f54266c;
            while (i16 < i17) {
                byte b12 = zVar.f54264a[i16];
                byte b13 = (byte) 48;
                if (b12 < b13 || b12 > ((byte) 57)) {
                    byte b14 = (byte) 97;
                    if ((b12 < b14 || b12 > ((byte) 102)) && (b12 < (b14 = (byte) 65) || b12 > ((byte) 70))) {
                        if (i15 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(b.d(b12)));
                        }
                        z12 = true;
                        break;
                    }
                    i12 = (b12 - b14) + 10;
                } else {
                    i12 = b12 - b13;
                }
                if (((-1152921504606846976L) & j12) != 0) {
                    g gVar2 = new g();
                    gVar2.s0(j12);
                    gVar2.q0(b12);
                    throw new NumberFormatException("Number too large: ".concat(gVar2.j0()));
                }
                j12 = (j12 << 4) | ((long) i12);
                i16++;
                i15++;
            }
            if (i16 == i17) {
                gVar.f54219a = zVar.a();
                a0.a(zVar);
            } else {
                zVar.f54265b = i16;
            }
            if (z12) {
                break;
            }
        } while (gVar.f54219a != null);
        gVar.f54220b -= (long) i15;
        return j12;
    }

    public final int z() throws EOFException {
        C(4L);
        return this.f54260a.S();
    }

    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            y yVar = y.this;
            if (yVar.f54261b) {
                throw new IOException("closed");
            }
            return (int) Math.min(yVar.f54260a.f54220b, Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            y.this.close();
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            y yVar = y.this;
            if (yVar.f54261b) {
                throw new IOException("closed");
            }
            g gVar = yVar.f54260a;
            if (gVar.f54220b == 0) {
                if (yVar.f54262c.v(gVar, 8192) == -1) {
                    return -1;
                }
            }
            return gVar.B() & Draft_75.END_OF_FRAME;
        }

        @NotNull
        public final String toString() {
            return y.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] data, int i12, int i13) throws IOException {
            kotlin.jvm.internal.i.f(data, "data");
            y yVar = y.this;
            if (!yVar.f54261b) {
                b.b(data.length, i12, i13);
                g gVar = yVar.f54260a;
                if (gVar.f54220b == 0) {
                    if (yVar.f54262c.v(gVar, 8192) == -1) {
                        return -1;
                    }
                }
                return gVar.read(data, i12, i13);
            }
            throw new IOException("closed");
        }
    }
}
