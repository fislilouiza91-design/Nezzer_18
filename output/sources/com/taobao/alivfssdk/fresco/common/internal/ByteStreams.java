package com.taobao.alivfssdk.fresco.common.internal;

import androidx.room.j;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ByteStreams {
    private static final int BUF_SIZE = 4096;

    public static class BytesBuffer {
        private static final int MAX_RECYCLED = 2;
        private static final Object RECYCLER_LOCK = new Object();
        private static BytesBuffer sFirstRecycledEvent;
        private static int sRecycledCount;
        byte[] buf = new byte[4096];
        private BytesBuffer mNextRecycledEvent;

        private BytesBuffer() {
        }

        public static BytesBuffer obtain() {
            synchronized (RECYCLER_LOCK) {
                try {
                    BytesBuffer bytesBuffer = sFirstRecycledEvent;
                    if (bytesBuffer == null) {
                        return new BytesBuffer();
                    }
                    sFirstRecycledEvent = bytesBuffer.mNextRecycledEvent;
                    bytesBuffer.mNextRecycledEvent = null;
                    sRecycledCount--;
                    return bytesBuffer;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        private void reset() {
        }

        public void recycle() {
            synchronized (RECYCLER_LOCK) {
                try {
                    if (sRecycledCount < 2) {
                        reset();
                        sRecycledCount++;
                        BytesBuffer bytesBuffer = sFirstRecycledEvent;
                        if (bytesBuffer != null) {
                            this.mNextRecycledEvent = bytesBuffer;
                        }
                        sFirstRecycledEvent = this;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static final class FastByteArrayOutputStream extends ByteArrayOutputStream {
        private FastByteArrayOutputStream() {
        }

        public void writeTo(byte[] bArr, int i12) {
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr, i12, ((ByteArrayOutputStream) this).count);
        }
    }

    private ByteStreams() {
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(outputStream);
        BytesBuffer bytesBufferObtain = BytesBuffer.obtain();
        try {
            byte[] bArr = bytesBufferObtain.buf;
            long j12 = 0;
            while (true) {
                int i12 = inputStream.read(bArr);
                if (i12 == -1) {
                    bytesBufferObtain.recycle();
                    return j12;
                }
                outputStream.write(bArr, 0, i12);
                j12 += (long) i12;
            }
        } catch (Throwable th2) {
            bytesBufferObtain.recycle();
            throw th2;
        }
    }

    public static int read(InputStream inputStream, byte[] bArr, int i12, int i13) throws IOException {
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(bArr);
        if (i13 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i14 = 0;
        while (i14 < i13) {
            int i15 = inputStream.read(bArr, i12 + i14, i13 - i14);
            if (i15 == -1) {
                break;
            }
            i14 += i15;
        }
        return i14;
    }

    public static void readFully(InputStream inputStream, byte[] bArr, int i12, int i13) throws IOException {
        int i14 = read(inputStream, bArr, i12, i13);
        if (i14 != i13) {
            throw new EOFException(j.d(i14, "reached end of stream after reading ", i13, " bytes; ", " bytes expected"));
        }
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] toByteArray(InputStream inputStream, int i12) throws IOException {
        byte[] bArr = new byte[i12];
        int i13 = i12;
        while (i13 > 0) {
            int i14 = i12 - i13;
            int i15 = inputStream.read(bArr, i14, i13);
            if (i15 == -1) {
                return Arrays.copyOf(bArr, i14);
            }
            i13 -= i15;
        }
        int i16 = inputStream.read();
        if (i16 == -1) {
            return bArr;
        }
        FastByteArrayOutputStream fastByteArrayOutputStream = new FastByteArrayOutputStream();
        fastByteArrayOutputStream.write(i16);
        copy(inputStream, fastByteArrayOutputStream);
        byte[] bArr2 = new byte[fastByteArrayOutputStream.size() + i12];
        System.arraycopy(bArr, 0, bArr2, 0, i12);
        fastByteArrayOutputStream.writeTo(bArr2, i12);
        return bArr2;
    }
}
