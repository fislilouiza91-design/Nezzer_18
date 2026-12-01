package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CodedOutputStream {
    public final byte[] a;
    public final int b;
    public int c = 0;
    public final OutputStream d;

    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.d = outputStream;
        this.a = bArr;
        this.b = bArr.length;
    }

    public static int a(int i, int i2) {
        return c(i2) + g(i);
    }

    public static int b(int i, int i2) {
        return c(i2) + g(i);
    }

    public static int c(int i) {
        if (i >= 0) {
            return e(i);
        }
        return 10;
    }

    public static int d(int i, m mVar) {
        int iG = g(i);
        int serializedSize = mVar.getSerializedSize();
        return e(serializedSize) + serializedSize + iG;
    }

    public static int e(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int f(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int g(int i) {
        return e(i << 3);
    }

    public static CodedOutputStream i(OutputStream outputStream, int i) {
        return new CodedOutputStream(outputStream, new byte[i]);
    }

    public final void h() throws IOException {
        if (this.d != null) {
            j();
        }
    }

    public final void j() throws IOException {
        OutputStream outputStream = this.d;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.a, 0, this.c);
        this.c = 0;
    }

    public final void k(int i, int i2) throws IOException {
        v(i, 0);
        m(i2);
    }

    public final void l(int i, int i2) throws IOException {
        v(i, 0);
        m(i2);
    }

    public final void m(int i) throws IOException {
        if (i >= 0) {
            t(i);
        } else {
            u(i);
        }
    }

    public final void n(int i, m mVar) throws IOException {
        v(i, 2);
        t(mVar.getSerializedSize());
        mVar.writeTo(this);
    }

    public final void o(int i) throws IOException {
        byte b = (byte) i;
        if (this.c == this.b) {
            j();
        }
        int i2 = this.c;
        this.c = i2 + 1;
        this.a[i2] = b;
    }

    public final void p(c cVar) throws IOException {
        int size = cVar.size();
        int i = this.c;
        int i2 = this.b;
        int i3 = i2 - i;
        byte[] bArr = this.a;
        if (i3 >= size) {
            cVar.c(bArr, 0, i, size);
            this.c += size;
            return;
        }
        cVar.c(bArr, 0, i, i3);
        int i4 = size - i3;
        this.c = i2;
        j();
        if (i4 <= i2) {
            cVar.c(bArr, i3, 0, i4);
            this.c = i4;
            return;
        }
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i4 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i4);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i5 = i3 + i4;
        if (i5 <= cVar.size()) {
            if (i4 > 0) {
                cVar.s(this.d, i3, i4);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i5);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    public final void q(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = this.c;
        int i2 = this.b;
        int i3 = i2 - i;
        byte[] bArr2 = this.a;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i, length);
            this.c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i, i3);
        int i4 = length - i3;
        this.c = i2;
        j();
        if (i4 > i2) {
            this.d.write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.c = i4;
        }
    }

    public final void r(int i) throws IOException {
        o(i & 255);
        o((i >> 8) & 255);
        o((i >> 16) & 255);
        o((i >> 24) & 255);
    }

    public final void s(long j) throws IOException {
        o(((int) j) & 255);
        o(((int) (j >> 8)) & 255);
        o(((int) (j >> 16)) & 255);
        o(((int) (j >> 24)) & 255);
        o(((int) (j >> 32)) & 255);
        o(((int) (j >> 40)) & 255);
        o(((int) (j >> 48)) & 255);
        o(((int) (j >> 56)) & 255);
    }

    public final void t(int i) throws IOException {
        while ((i & (-128)) != 0) {
            o((i & 127) | 128);
            i >>>= 7;
        }
        o(i);
    }

    public final void u(long j) throws IOException {
        while (((-128) & j) != 0) {
            o((((int) j) & 127) | 128);
            j >>>= 7;
        }
        o((int) j);
    }

    public final void v(int i, int i2) throws IOException {
        t((i << 3) | i2);
    }
}
