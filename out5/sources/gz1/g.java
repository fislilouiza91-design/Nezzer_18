package gz1;

import com.taobao.zcache.global.ZCacheGlobal;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import okio.ByteString;
import okio.SegmentedByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements j, i, Cloneable, ByteChannel {

    @JvmField
    @Nullable
    public z a;
    public long b;

    @JvmName(name = "getByte")
    public final byte A(long j) {
        b.b(this.b, j, 1L);
        z zVar = this.a;
        if (zVar == null) {
            kotlin.jvm.internal.i.c(null);
            throw null;
        }
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                zVar = zVar.g;
                kotlin.jvm.internal.i.c(zVar);
                j2 -= (long) (zVar.c - zVar.b);
            }
            return zVar.a[(int) ((((long) zVar.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = zVar.c;
            int i2 = zVar.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return zVar.a[(int) ((((long) i2) + j) - j3)];
            }
            zVar = zVar.f;
            kotlin.jvm.internal.i.c(zVar);
            j3 = j4;
        }
    }

    public final byte B() throws EOFException {
        if (this.b == 0) {
            throw new EOFException();
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        int i = zVar.b;
        int i2 = zVar.c;
        int i3 = i + 1;
        byte b = zVar.a[i];
        this.b--;
        if (i3 != i2) {
            zVar.b = i3;
            return b;
        }
        this.a = zVar.a();
        a0.a(zVar);
        return b;
    }

    @Override // gz1.i
    public final i D(byte[] source) {
        kotlin.jvm.internal.i.f(source, "source");
        p0(source, 0, source.length);
        return this;
    }

    @NotNull
    public final byte[] F(long j) throws EOFException {
        int i = 0;
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount: ").toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        int i2 = (int) j;
        byte[] bArr = new byte[i2];
        while (i < i2) {
            int i3 = read(bArr, i, i2 - i);
            if (i3 == -1) {
                throw new EOFException();
            }
            i += i3;
        }
        return bArr;
    }

    @NotNull
    public final ByteString G(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount: ").toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(F(j));
        }
        ByteString byteStringM0 = m0((int) j);
        l0(j);
        return byteStringM0;
    }

    @Override // gz1.i
    public final /* bridge */ /* synthetic */ i J(long j) {
        r0(j);
        return this;
    }

    @Override // gz1.i
    public final long K(@NotNull d0 source) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        long j = 0;
        while (true) {
            long jV = source.v(this, 8192);
            if (jV == -1) {
                return j;
            }
            j += jV;
        }
    }

    @Override // gz1.j
    @NotNull
    public final byte[] O() {
        return F(this.b);
    }

    @Override // gz1.j
    public final int P(@NotNull u options) throws EOFException {
        kotlin.jvm.internal.i.f(options, "options");
        int iB = hz1.a.b(this, options, false);
        if (iB == -1) {
            return -1;
        }
        l0(options.a[iB].size());
        return iB;
    }

    @Override // gz1.i
    public final /* bridge */ /* synthetic */ i Q(int i) {
        q0(i);
        return this;
    }

    public final int S() throws EOFException {
        if (this.b < 4) {
            throw new EOFException();
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        int i = zVar.b;
        int i2 = zVar.c;
        if (i2 - i < 4) {
            return ((B() & 255) << 24) | ((B() & 255) << 16) | ((B() & 255) << 8) | (B() & 255);
        }
        byte[] bArr = zVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.b -= 4;
        if (i5 != i2) {
            zVar.b = i5;
            return i6;
        }
        this.a = zVar.a();
        a0.a(zVar);
        return i6;
    }

    @Override // gz1.j
    public final long V(@NotNull g gVar) throws IOException {
        long j = this.b;
        if (j > 0) {
            gVar.a0(this, j);
        }
        return j;
    }

    @Override // gz1.i
    public final /* bridge */ /* synthetic */ i X(int i, byte[] bArr) {
        p0(bArr, 0, i);
        return this;
    }

    @Override // gz1.j
    @NotNull
    public final String Z(@NotNull Charset charset) {
        return h0(this.b, charset);
    }

    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) {
        z zVarB;
        kotlin.jvm.internal.i.f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        b.b(source.b, 0L, j);
        while (j > 0) {
            z zVar = source.a;
            kotlin.jvm.internal.i.c(zVar);
            int i = zVar.c;
            z zVar2 = source.a;
            kotlin.jvm.internal.i.c(zVar2);
            int i2 = 0;
            if (j < i - zVar2.b) {
                z zVar3 = this.a;
                z zVar4 = zVar3 != null ? zVar3.g : null;
                if (zVar4 != null && zVar4.e) {
                    if ((((long) zVar4.c) + j) - ((long) (zVar4.d ? 0 : zVar4.b)) <= 8192) {
                        z zVar5 = source.a;
                        kotlin.jvm.internal.i.c(zVar5);
                        zVar5.d(zVar4, (int) j);
                        source.b -= j;
                        this.b += j;
                        return;
                    }
                }
                z zVar6 = source.a;
                kotlin.jvm.internal.i.c(zVar6);
                int i3 = (int) j;
                if (i3 <= 0 || i3 > zVar6.c - zVar6.b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i3 >= 1024) {
                    zVarB = zVar6.c();
                } else {
                    zVarB = a0.b();
                    int i4 = zVar6.b;
                    kotlin.collections.l.b(zVar6.a, 0, zVarB.a, i4, i4 + i3);
                }
                zVarB.c = zVarB.b + i3;
                zVar6.b += i3;
                z zVar7 = zVar6.g;
                kotlin.jvm.internal.i.c(zVar7);
                zVar7.b(zVarB);
                source.a = zVarB;
            }
            z zVar8 = source.a;
            kotlin.jvm.internal.i.c(zVar8);
            long j2 = zVar8.c - zVar8.b;
            source.a = zVar8.a();
            z zVar9 = this.a;
            if (zVar9 == null) {
                this.a = zVar8;
                zVar8.g = zVar8;
                zVar8.f = zVar8;
            } else {
                z zVar10 = zVar9.g;
                kotlin.jvm.internal.i.c(zVar10);
                zVar10.b(zVar8);
                z zVar11 = zVar8.g;
                if (zVar11 == zVar8) {
                    throw new IllegalStateException("cannot compact");
                }
                kotlin.jvm.internal.i.c(zVar11);
                if (zVar11.e) {
                    int i5 = zVar8.c - zVar8.b;
                    z zVar12 = zVar8.g;
                    kotlin.jvm.internal.i.c(zVar12);
                    int i6 = 8192 - zVar12.c;
                    z zVar13 = zVar8.g;
                    kotlin.jvm.internal.i.c(zVar13);
                    if (!zVar13.d) {
                        z zVar14 = zVar8.g;
                        kotlin.jvm.internal.i.c(zVar14);
                        i2 = zVar14.b;
                    }
                    if (i5 <= i6 + i2) {
                        z zVar15 = zVar8.g;
                        kotlin.jvm.internal.i.c(zVar15);
                        zVar8.d(zVar15, i5);
                        zVar8.a();
                        a0.a(zVar8);
                    }
                }
            }
            source.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return e0.d;
    }

    @Override // gz1.i
    public final /* bridge */ /* synthetic */ i d0(ByteString byteString) {
        o0(byteString);
        return this;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        long j = this.b;
        g gVar = (g) obj;
        if (j != gVar.b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        z zVar2 = gVar.a;
        kotlin.jvm.internal.i.c(zVar2);
        int i = zVar.b;
        int i2 = zVar2.b;
        long j2 = 0;
        while (j2 < this.b) {
            long jMin = Math.min(zVar.c - i, zVar2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                byte b = zVar.a[i];
                int i4 = i2 + 1;
                if (b != zVar2.a[i2]) {
                    return false;
                }
                j3++;
                i2 = i4;
                i = i3;
            }
            if (i == zVar.c) {
                z zVar3 = zVar.f;
                kotlin.jvm.internal.i.c(zVar3);
                i = zVar3.b;
                zVar = zVar3;
            }
            if (i2 == zVar2.c) {
                zVar2 = zVar2.f;
                kotlin.jvm.internal.i.c(zVar2);
                i2 = zVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final void f() throws EOFException {
        l0(this.b);
    }

    public final short f0() throws EOFException {
        if (this.b < 2) {
            throw new EOFException();
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        int i = zVar.b;
        int i2 = zVar.c;
        if (i2 - i < 2) {
            return (short) (((B() & 255) << 8) | (B() & 255));
        }
        int i3 = i + 1;
        byte[] bArr = zVar.a;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 2;
        if (i5 == i2) {
            this.a = zVar.a();
            a0.a(zVar);
        } else {
            zVar.b = i5;
        }
        return (short) i6;
    }

    @NotNull
    public final String h0(long j, @NotNull Charset charset) throws EOFException {
        kotlin.jvm.internal.i.f(charset, "charset");
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount: ").toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        int i = zVar.b;
        if (((long) i) + j > zVar.c) {
            return new String(F(j), charset);
        }
        int i2 = (int) j;
        String str = new String(zVar.a, i, i2, charset);
        int i3 = zVar.b + i2;
        zVar.b = i3;
        this.b -= j;
        if (i3 == zVar.c) {
            this.a = zVar.a();
            a0.a(zVar);
        }
        return str;
    }

    public final int hashCode() {
        z zVar = this.a;
        if (zVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = zVar.c;
            for (int i3 = zVar.b; i3 < i2; i3++) {
                i = (i * 31) + zVar.a[i3];
            }
            zVar = zVar.f;
            kotlin.jvm.internal.i.c(zVar);
        } while (zVar != this.a);
        return i;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final g clone() {
        g gVar = new g();
        if (this.b == 0) {
            return gVar;
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        z zVarC = zVar.c();
        gVar.a = zVarC;
        zVarC.g = zVarC;
        zVarC.f = zVarC;
        for (z zVar2 = zVar.f; zVar2 != zVar; zVar2 = zVar2.f) {
            z zVar3 = zVarC.g;
            kotlin.jvm.internal.i.c(zVar3);
            kotlin.jvm.internal.i.c(zVar2);
            zVar3.b(zVar2.c());
        }
        gVar.b = this.b;
        return gVar;
    }

    @Override // gz1.j
    @NotNull
    public final InputStream i0() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @NotNull
    public final String j0() {
        return h0(this.b, kotlin.text.d.b);
    }

    public final long k() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        z zVar = this.a;
        kotlin.jvm.internal.i.c(zVar);
        z zVar2 = zVar.g;
        kotlin.jvm.internal.i.c(zVar2);
        int i = zVar2.c;
        return (i >= 8192 || !zVar2.e) ? j : j - ((long) (i - zVar2.b));
    }

    public final int k0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            throw new EOFException();
        }
        byte bA = A(0L);
        if ((bA & 128) == 0) {
            i = bA & 127;
            i2 = 1;
            i3 = 0;
        } else if ((bA & 224) == 192) {
            i = bA & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bA & 240) == 224) {
            i = bA & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bA & 248) != 240) {
                l0(1L);
                return 65533;
            }
            i = bA & 7;
            i2 = 4;
            i3 = ZCacheGlobal.ZCacheFeatureDisableIncrement;
        }
        long j = i2;
        if (this.b < j) {
            StringBuilder sbA = androidx.core.app.q.a(i2, "size < ", ": ");
            sbA.append(this.b);
            sbA.append(" (to read code point prefixed 0x");
            sbA.append(b.d(bA));
            sbA.append(')');
            throw new EOFException(sbA.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bA2 = A(j2);
            if ((bA2 & 192) != 128) {
                l0(j2);
                return 65533;
            }
            i = (i << 6) | (bA2 & 63);
        }
        l0(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 <= i && 57343 >= i) || i < i3) {
            return 65533;
        }
        return i;
    }

    public final void l0(long j) throws EOFException {
        while (j > 0) {
            z zVar = this.a;
            if (zVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, zVar.c - zVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i = zVar.b + iMin;
            zVar.b = i;
            if (i == zVar.c) {
                this.a = zVar.a();
                a0.a(zVar);
            }
        }
    }

    @NotNull
    public final ByteString m0(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        b.b(this.b, 0L, i);
        z zVar = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            kotlin.jvm.internal.i.c(zVar);
            int i5 = zVar.c;
            int i6 = zVar.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            zVar = zVar.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        z zVar2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            kotlin.jvm.internal.i.c(zVar2);
            bArr[i7] = zVar2.a;
            i2 += zVar2.c - zVar2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = zVar2.b;
            zVar2.d = true;
            i7++;
            zVar2 = zVar2.f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public final void n(@NotNull g out, long j, long j2) {
        kotlin.jvm.internal.i.f(out, "out");
        long j3 = j;
        b.b(this.b, j3, j2);
        if (j2 == 0) {
            return;
        }
        out.b += j2;
        z zVar = this.a;
        while (true) {
            kotlin.jvm.internal.i.c(zVar);
            long j4 = zVar.c - zVar.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            zVar = zVar.f;
        }
        z zVar2 = zVar;
        long j5 = j2;
        while (j5 > 0) {
            kotlin.jvm.internal.i.c(zVar2);
            z zVarC = zVar2.c();
            int i = zVarC.b + ((int) j3);
            zVarC.b = i;
            zVarC.c = Math.min(i + ((int) j5), zVarC.c);
            z zVar3 = out.a;
            if (zVar3 == null) {
                zVarC.g = zVarC;
                zVarC.f = zVarC;
                out.a = zVarC;
            } else {
                z zVar4 = zVar3.g;
                kotlin.jvm.internal.i.c(zVar4);
                zVar4.b(zVarC);
            }
            j5 -= (long) (zVarC.c - zVarC.b);
            zVar2 = zVar2.f;
            j3 = 0;
        }
    }

    @NotNull
    public final z n0(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        z zVar = this.a;
        if (zVar == null) {
            z zVarB = a0.b();
            this.a = zVarB;
            zVarB.g = zVarB;
            zVarB.f = zVarB;
            return zVarB;
        }
        z zVar2 = zVar.g;
        kotlin.jvm.internal.i.c(zVar2);
        if (zVar2.c + i <= 8192 && zVar2.e) {
            return zVar2;
        }
        z zVarB2 = a0.b();
        zVar2.b(zVarB2);
        return zVarB2;
    }

    @NotNull
    public final void o0(@NotNull ByteString byteString) {
        kotlin.jvm.internal.i.f(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
    }

    @NotNull
    public final void p0(@NotNull byte[] source, int i, int i2) {
        kotlin.jvm.internal.i.f(source, "source");
        long j = i2;
        b.b(source.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            z zVarN0 = n0(1);
            int iMin = Math.min(i3 - i, 8192 - zVarN0.c);
            int i4 = i + iMin;
            kotlin.collections.l.b(source, zVarN0.c, zVarN0.a, i, i4);
            zVarN0.c += iMin;
            i = i4;
        }
        this.b += j;
    }

    @Override // gz1.j
    @NotNull
    public final y peek() {
        return s.b(new w(this));
    }

    @NotNull
    public final void q0(int i) {
        z zVarN0 = n0(1);
        int i2 = zVarN0.c;
        zVarN0.c = i2 + 1;
        zVarN0.a[i2] = (byte) i;
        this.b++;
    }

    @NotNull
    public final void r0(long j) {
        boolean z;
        byte[] bArr;
        if (j == 0) {
            q0(48);
            return;
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                w0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        z zVarN0 = n0(i);
        int i2 = zVarN0.c + i;
        while (true) {
            bArr = zVarN0.a;
            if (j == 0) {
                break;
            }
            long j2 = 10;
            i2--;
            bArr[i2] = hz1.a.a[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = (byte) 45;
        }
        zVarN0.c += i;
        this.b += (long) i;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@NotNull ByteBuffer sink) throws IOException {
        kotlin.jvm.internal.i.f(sink, "sink");
        z zVar = this.a;
        if (zVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), zVar.c - zVar.b);
        sink.put(zVar.a, zVar.b, iMin);
        int i = zVar.b + iMin;
        zVar.b = i;
        this.b -= (long) iMin;
        if (i == zVar.c) {
            this.a = zVar.a();
            a0.a(zVar);
        }
        return iMin;
    }

    @Override // gz1.j
    public final boolean request(long j) {
        return this.b >= j;
    }

    @NotNull
    public final void s0(long j) {
        if (j == 0) {
            q0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        z zVarN0 = n0(i);
        int i2 = zVarN0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            zVarN0.a[i3] = hz1.a.a[(int) (15 & j)];
            j >>>= 4;
        }
        zVarN0.c += i;
        this.b += (long) i;
    }

    @NotNull
    public final void t0(int i) {
        z zVarN0 = n0(4);
        int i2 = zVarN0.c;
        byte[] bArr = zVarN0.a;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        zVarN0.c = i2 + 4;
        this.b += 4;
    }

    @NotNull
    public final String toString() {
        long j = this.b;
        if (j <= Integer.MAX_VALUE) {
            return m0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    @Override // gz1.i
    public final /* bridge */ /* synthetic */ i u(String str) {
        w0(str);
        return this;
    }

    @NotNull
    public final void u0(int i) {
        z zVarN0 = n0(2);
        int i2 = zVarN0.c;
        byte[] bArr = zVarN0.a;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        zVarN0.c = i2 + 2;
        this.b += 2;
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) {
        kotlin.jvm.internal.i.f(sink, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        sink.a0(this, j);
        return j;
    }

    @NotNull
    public final void v0(int i, int i2, @NotNull String string) {
        kotlin.jvm.internal.i.f(string, "string");
        if (i < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "beginIndex < 0: ").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(i2, i, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i2 > string.length()) {
            StringBuilder sbA = androidx.core.app.q.a(i2, "endIndex > string.length: ", " > ");
            sbA.append(string.length());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        while (i < i2) {
            char cCharAt = string.charAt(i);
            if (cCharAt < 128) {
                z zVarN0 = n0(1);
                int i3 = zVarN0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = zVarN0.a;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = string.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = zVarN0.c;
                int i6 = (i3 + i4) - i5;
                zVarN0.c = i5 + i6;
                this.b += (long) i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    z zVarN1 = n0(2);
                    int i7 = zVarN1.c;
                    byte[] bArr2 = zVarN1.a;
                    bArr2[i7] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt & '?') | 128);
                    zVarN1.c = i7 + 2;
                    this.b += 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    z zVarN2 = n0(3);
                    int i8 = zVarN2.c;
                    byte[] bArr3 = zVarN2.a;
                    bArr3[i8] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt & '?') | 128);
                    zVarN2.c = i8 + 3;
                    this.b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? string.charAt(i9) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        q0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + ZCacheGlobal.ZCacheFeatureDisableIncrement;
                        z zVarN3 = n0(4);
                        int i11 = zVarN3.c;
                        byte[] bArr4 = zVarN3.a;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        zVarN3.c = i11 + 4;
                        this.b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @NotNull
    public final void w0(@NotNull String string) {
        kotlin.jvm.internal.i.f(string, "string");
        v0(0, string.length(), string);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@NotNull ByteBuffer source) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        int iRemaining = source.remaining();
        int i = iRemaining;
        while (i > 0) {
            z zVarN0 = n0(1);
            int iMin = Math.min(i, 8192 - zVarN0.c);
            source.get(zVarN0.a, zVarN0.c, iMin);
            i -= iMin;
            zVarN0.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @NotNull
    public final void x0(int i) {
        String str;
        int i2 = 0;
        if (i < 128) {
            q0(i);
            return;
        }
        if (i < 2048) {
            z zVarN0 = n0(2);
            int i3 = zVarN0.c;
            byte[] bArr = zVarN0.a;
            bArr[i3] = (byte) ((i >> 6) | 192);
            bArr[1 + i3] = (byte) ((i & 63) | 128);
            zVarN0.c = i3 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i && 57343 >= i) {
            q0(63);
            return;
        }
        if (i < 65536) {
            z zVarN1 = n0(3);
            int i4 = zVarN1.c;
            byte[] bArr2 = zVarN1.a;
            bArr2[i4] = (byte) ((i >> 12) | 224);
            bArr2[1 + i4] = (byte) (((i >> 6) & 63) | 128);
            bArr2[2 + i4] = (byte) ((i & 63) | 128);
            zVarN1.c = i4 + 3;
            this.b += 3;
            return;
        }
        if (i <= 1114111) {
            z zVarN2 = n0(4);
            int i5 = zVarN2.c;
            byte[] bArr3 = zVarN2.a;
            bArr3[i5] = (byte) ((i >> 18) | 240);
            bArr3[1 + i5] = (byte) (((i >> 12) & 63) | 128);
            bArr3[2 + i5] = (byte) (((i >> 6) & 63) | 128);
            bArr3[3 + i5] = (byte) ((i & 63) | 128);
            zVarN2.c = i5 + 4;
            this.b += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = hz1.b.a;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i2 < 8 && cArr2[i2] == '0') {
                i2++;
            }
            str = new String(cArr2, i2, 8 - i2);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean z() {
        return this.b == 0;
    }

    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(g.this.b, Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public final int read() {
            g gVar = g.this;
            if (gVar.b > 0) {
                return gVar.B() & 255;
            }
            return -1;
        }

        @NotNull
        public final String toString() {
            return g.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] sink, int i, int i2) {
            kotlin.jvm.internal.i.f(sink, "sink");
            return g.this.read(sink, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public final int read(@NotNull byte[] bArr, int i, int i2) {
        b.b(bArr.length, i, i2);
        z zVar = this.a;
        if (zVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, zVar.c - zVar.b);
        int i3 = zVar.b;
        kotlin.collections.l.b(zVar.a, i, bArr, i3, i3 + iMin);
        int i4 = zVar.b + iMin;
        zVar.b = i4;
        this.b -= (long) iMin;
        if (i4 == zVar.c) {
            this.a = zVar.a();
            a0.a(zVar);
        }
        return iMin;
    }

    @Override // gz1.j, gz1.i
    @NotNull
    public final g c() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, gz1.b0
    public final void close() {
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() {
    }
}
