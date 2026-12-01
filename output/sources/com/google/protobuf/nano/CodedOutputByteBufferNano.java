package com.google.protobuf.nano;

import androidx.room.j;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.ju.track.csv.CsvReader;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CodedOutputByteBufferNano {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f46611a;

    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException(int i12, int i13) {
            super(j.d(i12, "CodedOutputStream was writing to a flat byte array and ran out of space (pos ", i13, " limit ", ")."));
        }
    }

    public CodedOutputByteBufferNano(byte[] bArr, int i12, int i13) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i12, i13);
        this.f46611a = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int a(int i12, int i13, Object obj) {
        switch (i13) {
            case 1:
                return h(i12) + 8;
            case 2:
                return h(i12) + 4;
            case 3:
                return c(i12, ((Long) obj).longValue());
            case 4:
                long jLongValue = ((Long) obj).longValue();
                return f(jLongValue) + h(i12);
            case 5:
                return b(i12, ((Integer) obj).intValue());
            case 6:
                return h(i12) + 8;
            case 7:
                return h(i12) + 4;
            case 8:
                return h(i12) + 1;
            case 9:
                return g(i12, (String) obj);
            case 10:
                return ((c) obj).getSerializedSize() + (h(i12) * 2);
            case 11:
                return d(i12, (c) obj);
            case 12:
                byte[] bArr = (byte[]) obj;
                return e(bArr.length) + bArr.length + h(i12);
            case 13:
                int iIntValue = ((Integer) obj).intValue();
                return e(iIntValue) + h(i12);
            case 14:
                int iIntValue2 = ((Integer) obj).intValue();
                return e(iIntValue2) + h(i12);
            case 15:
                return h(i12) + 4;
            case 16:
                return h(i12) + 8;
            case 17:
                int iIntValue3 = ((Integer) obj).intValue();
                return e((iIntValue3 >> 31) ^ (iIntValue3 << 1)) + h(i12);
            case 18:
                long jLongValue2 = ((Long) obj).longValue();
                return f((jLongValue2 >> 63) ^ (jLongValue2 << 1)) + h(i12);
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i13, "Unknown type: "));
        }
    }

    public static int b(int i12, int i13) {
        return h(i12) + (i13 >= 0 ? e(i13) : 10);
    }

    public static int c(int i12, long j12) {
        return f(j12) + h(i12);
    }

    public static int d(int i12, c cVar) {
        int iH = h(i12);
        int serializedSize = cVar.getSerializedSize();
        return e(serializedSize) + serializedSize + iH;
    }

    public static int e(int i12) {
        if ((i12 & (-128)) == 0) {
            return 1;
        }
        if ((i12 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i12) == 0) {
            return 3;
        }
        return (i12 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int f(long j12) {
        if (((-128) & j12) == 0) {
            return 1;
        }
        if (((-16384) & j12) == 0) {
            return 2;
        }
        if (((-2097152) & j12) == 0) {
            return 3;
        }
        if (((-268435456) & j12) == 0) {
            return 4;
        }
        if (((-34359738368L) & j12) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j12) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j12) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j12) == 0) {
            return 8;
        }
        return (j12 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int g(int i12, String str) {
        int iH = h(i12);
        int iK = k(str);
        return e(iK) + iK + iH;
    }

    public static int h(int i12) {
        return e(i12 << 3);
    }

    public static int i(int i12, int i13, byte[] bArr, String str) {
        int i14;
        char cCharAt;
        int length = str.length();
        int i15 = i13 + i12;
        int i16 = 0;
        while (i16 < length && (i14 = i16 + i12) < i15 && (cCharAt = str.charAt(i16)) < 128) {
            bArr[i14] = (byte) cCharAt;
            i16++;
        }
        if (i16 == length) {
            return i12 + length;
        }
        int i17 = i12 + i16;
        while (i16 < length) {
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 < 128 && i17 < i15) {
                bArr[i17] = (byte) cCharAt2;
                i17++;
            } else if (cCharAt2 < 2048 && i17 <= i15 - 2) {
                int i18 = i17 + 1;
                bArr[i17] = (byte) ((cCharAt2 >>> 6) | 960);
                i17 += 2;
                bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i17 > i15 - 3) {
                    if (i17 > i15 - 4) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i17);
                    }
                    int i19 = i16 + 1;
                    if (i19 != str.length()) {
                        char cCharAt3 = str.charAt(i19);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i17] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i17 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i22 = i17 + 3;
                            bArr[i17 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i17 += 4;
                            bArr[i22] = (byte) ((codePoint & 63) | 128);
                            i16 = i19;
                        } else {
                            i16 = i19;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder("Unpaired surrogate at index ");
                    sb2.append(i16 - 1);
                    throw new IllegalArgumentException(sb2.toString());
                }
                bArr[i17] = (byte) ((cCharAt2 >>> CsvReader.Letters.FORM_FEED) | 480);
                int i23 = i17 + 2;
                bArr[i17 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i17 += 3;
                bArr[i23] = (byte) ((cCharAt2 & '?') | 128);
            }
            i16++;
        }
        return i17;
    }

    public static void j(String str, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (byteBuffer.hasArray()) {
            try {
                byteBuffer.position(i(byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), byteBuffer.array(), str) - byteBuffer.arrayOffset());
                return;
            } catch (ArrayIndexOutOfBoundsException e12) {
                BufferOverflowException bufferOverflowException = new BufferOverflowException();
                bufferOverflowException.initCause(e12);
                throw bufferOverflowException;
            }
        }
        int length = str.length();
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                byteBuffer.put((byte) cCharAt);
            } else if (cCharAt < 2048) {
                byteBuffer.put((byte) ((cCharAt >>> 6) | 960));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            } else {
                if (cCharAt >= 55296 && 57343 >= cCharAt) {
                    int i13 = i12 + 1;
                    if (i13 != str.length()) {
                        char cCharAt2 = str.charAt(i13);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                            i12 = i13;
                        } else {
                            i12 = i13;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder("Unpaired surrogate at index ");
                    sb2.append(i12 - 1);
                    throw new IllegalArgumentException(sb2.toString());
                }
                byteBuffer.put((byte) ((cCharAt >>> CsvReader.Letters.FORM_FEED) | 480));
                byteBuffer.put((byte) (((cCharAt >>> 6) & 63) | 128));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            }
            i12++;
        }
    }

    public static int k(String str) {
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        while (i13 < length && str.charAt(i13) < 128) {
            i13++;
        }
        int i14 = length;
        while (i13 < length) {
            char cCharAt = str.charAt(i13);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i13 < length2) {
                    char cCharAt2 = str.charAt(i13);
                    if (cCharAt2 < 2048) {
                        i12 += (127 - cCharAt2) >>> 31;
                    } else {
                        i12 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i13) < 65536) {
                                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i13, "Unpaired surrogate at index "));
                            }
                            i13++;
                        }
                    }
                    i13++;
                }
                i14 += i12;
                break;
            }
            i14 += (127 - cCharAt) >>> 31;
            i13++;
        }
        if (i14 >= length) {
            return i14;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i14) + 4294967296L));
    }

    public final void l(int i12, byte[] bArr) throws IOException {
        w(i12, 2);
        t(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = this.f46611a;
        if (byteBuffer.remaining() < length) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    public final void m(int i12, int i13, Object obj) throws IOException {
        switch (i13) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                w(i12, 1);
                s(Double.doubleToLongBits(dDoubleValue));
                return;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                w(i12, 5);
                r(Float.floatToIntBits(fFloatValue));
                return;
            case 3:
                o(i12, ((Long) obj).longValue());
                return;
            case 4:
                long jLongValue = ((Long) obj).longValue();
                w(i12, 0);
                u(jLongValue);
                return;
            case 5:
                n(i12, ((Integer) obj).intValue());
                return;
            case 6:
                long jLongValue2 = ((Long) obj).longValue();
                w(i12, 1);
                s(jLongValue2);
                return;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                w(i12, 5);
                r(iIntValue);
                return;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                w(i12, 0);
                q(zBooleanValue ? 1 : 0);
                return;
            case 9:
                v(i12, (String) obj);
                return;
            case 10:
                w(i12, 3);
                ((c) obj).writeTo(this);
                w(i12, 4);
                return;
            case 11:
                p(i12, (c) obj);
                return;
            case 12:
                l(i12, (byte[]) obj);
                return;
            case 13:
                int iIntValue2 = ((Integer) obj).intValue();
                w(i12, 0);
                t(iIntValue2);
                return;
            case 14:
                int iIntValue3 = ((Integer) obj).intValue();
                w(i12, 0);
                t(iIntValue3);
                return;
            case 15:
                int iIntValue4 = ((Integer) obj).intValue();
                w(i12, 5);
                r(iIntValue4);
                return;
            case 16:
                long jLongValue3 = ((Long) obj).longValue();
                w(i12, 1);
                s(jLongValue3);
                return;
            case 17:
                int iIntValue5 = ((Integer) obj).intValue();
                w(i12, 0);
                t((iIntValue5 << 1) ^ (iIntValue5 >> 31));
                return;
            case 18:
                long jLongValue4 = ((Long) obj).longValue();
                w(i12, 0);
                u((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                return;
            default:
                throw new IOException(androidx.appcompat.view.menu.c.a(i13, "Unknown type: "));
        }
    }

    public final void n(int i12, int i13) throws IOException {
        w(i12, 0);
        if (i13 >= 0) {
            t(i13);
        } else {
            u(i13);
        }
    }

    public final void o(int i12, long j12) throws IOException {
        w(i12, 0);
        u(j12);
    }

    public final void p(int i12, c cVar) throws IOException {
        w(i12, 2);
        t(cVar.getCachedSize());
        cVar.writeTo(this);
    }

    public final void q(int i12) throws IOException {
        byte b12 = (byte) i12;
        ByteBuffer byteBuffer = this.f46611a;
        if (!byteBuffer.hasRemaining()) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b12);
    }

    public final void r(int i12) throws IOException {
        ByteBuffer byteBuffer = this.f46611a;
        if (byteBuffer.remaining() < 4) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.putInt(i12);
    }

    public final void s(long j12) throws IOException {
        ByteBuffer byteBuffer = this.f46611a;
        if (byteBuffer.remaining() < 8) {
            throw new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.putLong(j12);
    }

    public final void t(int i12) throws IOException {
        while ((i12 & (-128)) != 0) {
            q((i12 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) | 128);
            i12 >>>= 7;
        }
        q(i12);
    }

    public final void u(long j12) throws IOException {
        while (((-128) & j12) != 0) {
            q((((int) j12) & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) | 128);
            j12 >>>= 7;
        }
        q((int) j12);
    }

    public final void v(int i12, String str) throws IOException {
        w(i12, 2);
        ByteBuffer byteBuffer = this.f46611a;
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
        } catch (BufferOverflowException e12) {
            OutOfSpaceException outOfSpaceException = new OutOfSpaceException(byteBuffer.position(), byteBuffer.limit());
            outOfSpaceException.initCause(e12);
            throw outOfSpaceException;
        }
    }

    public final void w(int i12, int i13) throws IOException {
        t((i12 << 3) | i13);
    }
}
