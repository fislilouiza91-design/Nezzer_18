package com.google.protobuf.nano;

import androidx.room.j;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CodedOutputByteBufferNano {
    public final ByteBuffer a;

    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException(int i, int i2) {
            super(j.d(i, "CodedOutputStream was writing to a flat byte array and ran out of space (pos ", i2, " limit ", ")."));
        }
    }

    public CodedOutputByteBufferNano(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        this.a = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int a(int i, int i2, Object obj) {
        switch (i2) {
            case 1:
                return h(i) + 8;
            case 2:
                return h(i) + 4;
            case 3:
                return c(i, ((Long) obj).longValue());
            case 4:
                long jLongValue = ((Long) obj).longValue();
                return f(jLongValue) + h(i);
            case 5:
                return b(i, ((Integer) obj).intValue());
            case 6:
                return h(i) + 8;
            case 7:
                return h(i) + 4;
            case 8:
                return h(i) + 1;
            case 9:
                return g(i, (String) obj);
            case 10:
                return ((c) obj).getSerializedSize() + (h(i) * 2);
            case 11:
                return d(i, (c) obj);
            case 12:
                byte[] bArr = (byte[]) obj;
                return e(bArr.length) + bArr.length + h(i);
            case 13:
                int iIntValue = ((Integer) obj).intValue();
                return e(iIntValue) + h(i);
            case 14:
                int iIntValue2 = ((Integer) obj).intValue();
                return e(iIntValue2) + h(i);
            case 15:
                return h(i) + 4;
            case 16:
                return h(i) + 8;
            case 17:
                int iIntValue3 = ((Integer) obj).intValue();
                return e((iIntValue3 >> 31) ^ (iIntValue3 << 1)) + h(i);
            case 18:
                long jLongValue2 = ((Long) obj).longValue();
                return f((jLongValue2 >> 63) ^ (jLongValue2 << 1)) + h(i);
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i2, "Unknown type: "));
        }
    }

    public static int b(int i, int i2) {
        return h(i) + (i2 >= 0 ? e(i2) : 10);
    }

    public static int c(int i, long j) {
        return f(j) + h(i);
    }

    public static int d(int i, c cVar) {
        int iH = h(i);
        int serializedSize = cVar.getSerializedSize();
        return e(serializedSize) + serializedSize + iH;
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

    public static int g(int i, String str) {
        int iH = h(i);
        int iK = k(str);
        return e(iK) + iK + iH;
    }

    public static int h(int i) {
        return e(i << 3);
    }

    public static int i(int i, int i2, byte[] bArr, String str) {
        int i3;
        char cCharAt;
        int length = str.length();
        int i4 = i2 + i;
        int i5 = 0;
        while (i5 < length && (i3 = i5 + i) < i4 && (cCharAt = str.charAt(i5)) < 128) {
            bArr[i3] = (byte) cCharAt;
            i5++;
        }
        if (i5 == length) {
            return i + length;
        }
        int i6 = i + i5;
        while (i5 < length) {
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 128 && i6 < i4) {
                bArr[i6] = (byte) cCharAt2;
                i6++;
            } else if (cCharAt2 < 2048 && i6 <= i4 - 2) {
                int i7 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                i6 += 2;
                bArr[i7] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i6 > i4 - 3) {
                    if (i6 > i4 - 4) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i6);
                    }
                    int i8 = i5 + 1;
                    if (i8 != str.length()) {
                        char cCharAt3 = str.charAt(i8);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i6] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i6 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i9 = i6 + 3;
                            bArr[i6 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i6 += 4;
                            bArr[i9] = (byte) ((codePoint & 63) | 128);
                            i5 = i8;
                        } else {
                            i5 = i8;
                        }
                    }
                    StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
                    sb.append(i5 - 1);
                    throw new IllegalArgumentException(sb.toString());
                }
                bArr[i6] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i10 = i6 + 2;
                bArr[i6 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i6 += 3;
                bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
            }
            i5++;
        }
        return i6;
    }

    public static void j(String str, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (byteBuffer.hasArray()) {
            try {
                byteBuffer.position(i(byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), byteBuffer.array(), str) - byteBuffer.arrayOffset());
                return;
            } catch (ArrayIndexOutOfBoundsException e) {
                BufferOverflowException bufferOverflowException = new BufferOverflowException();
                bufferOverflowException.initCause(e);
                throw bufferOverflowException;
            }
        }
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                byteBuffer.put((byte) cCharAt);
            } else if (cCharAt < 2048) {
                byteBuffer.put((byte) ((cCharAt >>> 6) | 960));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            } else {
                if (cCharAt >= 55296 && 57343 >= cCharAt) {
                    int i2 = i + 1;
                    if (i2 != str.length()) {
                        char cCharAt2 = str.charAt(i2);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                            i = i2;
                        } else {
                            i = i2;
                        }
                    }
                    StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
                    sb.append(i - 1);
                    throw new IllegalArgumentException(sb.toString());
                }
                byteBuffer.put((byte) ((cCharAt >>> '\f') | 480));
                byteBuffer.put((byte) (((cCharAt >>> 6) & 63) | 128));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            }
            i++;
        }
    }

    public static int k(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i2 < length2) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) < 65536) {
                                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i2, "Unpaired surrogate at index "));
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
                break;
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i3) + 4294967296L));
    }

    public final void l(int i, byte[] bArr) throws IOException {
        w(i, 2);
        t(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer.remaining() < length) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    public final void m(int i, int i2, Object obj) throws IOException {
        switch (i2) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                w(i, 1);
                s(Double.doubleToLongBits(dDoubleValue));
                return;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                w(i, 5);
                r(Float.floatToIntBits(fFloatValue));
                return;
            case 3:
                o(i, ((Long) obj).longValue());
                return;
            case 4:
                long jLongValue = ((Long) obj).longValue();
                w(i, 0);
                u(jLongValue);
                return;
            case 5:
                n(i, ((Integer) obj).intValue());
                return;
            case 6:
                long jLongValue2 = ((Long) obj).longValue();
                w(i, 1);
                s(jLongValue2);
                return;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                w(i, 5);
                r(iIntValue);
                return;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                w(i, 0);
                q(zBooleanValue ? 1 : 0);
                return;
            case 9:
                v(i, (String) obj);
                return;
            case 10:
                w(i, 3);
                ((c) obj).writeTo(this);
                w(i, 4);
                return;
            case 11:
                p(i, (c) obj);
                return;
            case 12:
                l(i, (byte[]) obj);
                return;
            case 13:
                int iIntValue2 = ((Integer) obj).intValue();
                w(i, 0);
                t(iIntValue2);
                return;
            case 14:
                int iIntValue3 = ((Integer) obj).intValue();
                w(i, 0);
                t(iIntValue3);
                return;
            case 15:
                int iIntValue4 = ((Integer) obj).intValue();
                w(i, 5);
                r(iIntValue4);
                return;
            case 16:
                long jLongValue3 = ((Long) obj).longValue();
                w(i, 1);
                s(jLongValue3);
                return;
            case 17:
                int iIntValue5 = ((Integer) obj).intValue();
                w(i, 0);
                t((iIntValue5 << 1) ^ (iIntValue5 >> 31));
                return;
            case 18:
                long jLongValue4 = ((Long) obj).longValue();
                w(i, 0);
                u((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                return;
            default:
                throw new IOException(androidx.appcompat.view.menu.c.a(i2, "Unknown type: "));
        }
    }

    public final void n(int i, int i2) throws IOException {
        w(i, 0);
        if (i2 >= 0) {
            t(i2);
        } else {
            u(i2);
        }
    }

    public final void o(int i, long j) throws IOException {
        w(i, 0);
        u(j);
    }

    public final void p(int i, c cVar) throws IOException {
        w(i, 2);
        t(cVar.getCachedSize());
        cVar.writeTo(this);
    }

    public final void q(int i) throws IOException {
        byte b = (byte) i;
        ByteBuffer byteBuffer = this.a;
        if (!byteBuffer.hasRemaining()) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    public final void r(int i) throws IOException {
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer.remaining() < 4) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.putInt(i);
    }

    public final void s(long j) throws IOException {
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer.remaining() < 8) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.putLong(j);
    }

    public final void t(int i) throws IOException {
        while ((i & (-128)) != 0) {
            q((i & 127) | 128);
            i >>>= 7;
        }
        q(i);
    }

    public final void u(long j) throws IOException {
        while (((-128) & j) != 0) {
            q((((int) j) & 127) | 128);
            j >>>= 7;
        }
        q((int) j);
    }

    public final void v(int i, String str) throws IOException {
        w(i, 2);
        ByteBuffer byteBuffer = this.a;
        try {
            int iE = e(str.length());
            if (iE != e(str.length() * 3)) {
                t(k(str));
                j(str, byteBuffer);
                return;
            }
            int iPosition = byteBuffer.position();
            if (byteBuffer.remaining() < iE) {
                throw new OutOfSpaceException(iPosition + iE, byteBuffer.limit());
            }
            byteBuffer.position(iPosition + iE);
            j(str, byteBuffer);
            int iPosition2 = byteBuffer.position();
            byteBuffer.position(iPosition);
            t((iPosition2 - iPosition) - iE);
            byteBuffer.position(iPosition2);
        } catch (BufferOverflowException e) {
            OutOfSpaceException outOfSpaceException = new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
            outOfSpaceException.initCause(e);
            throw outOfSpaceException;
        }
    }

    public final void w(int i, int i2) throws IOException {
        t((i << 3) | i2);
    }
}
