package com.taobao.pexode.entity;

import com.taobao.pexode.DecodeHelper;
import com.taobao.pexode.Pexode;
import com.taobao.tcommon.log.FLog;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RewindableInputStream extends RewindableStream {
    private byte[] mBuffer;
    private int mBufferSize;
    private int mBufferedSoFar;
    protected boolean mClosed;
    protected final InputStream mHostStream;
    private final boolean mMarkSupported;
    private int mOffset;
    private boolean mReachedEOF;

    public RewindableInputStream(InputStream inputStream, int i12) {
        this(3, inputStream, i12);
    }

    private int bufferAndWriteTo(byte[] bArr, int i12, int i13) throws IOException {
        int iMin = Math.min(i13, this.mBufferSize - this.mBufferedSoFar);
        int i14 = this.mBufferedSoFar + iMin;
        byte[] bArr2 = this.mBuffer;
        if (bArr2 == null || i14 > bArr2.length) {
            byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(Math.min(i14 + iMin, this.mBufferSize));
            byte[] bArr3 = this.mBuffer;
            if (bArr3 != null) {
                System.arraycopy(bArr3, 0, bArrOfferBytes, 0, this.mBufferedSoFar);
                DecodeHelper.instance().releaseBytes(this.mBuffer);
            }
            this.mBuffer = bArrOfferBytes;
        }
        int i15 = -1;
        int i16 = 0;
        while (true) {
            int i17 = this.mOffset;
            int i18 = this.mHostStream.read(this.mBuffer, i17, iMin - i16);
            if (i18 < 0) {
                this.mReachedEOF = true;
                FLog.d(Pexode.TAG, "bufferAndWriteTo() read stream end -1 now", new Object[0]);
                return i15;
            }
            if (i18 > 0) {
                int i19 = this.mBufferedSoFar + i18;
                this.mBufferedSoFar = i19;
                this.mOffset = i19;
                System.arraycopy(this.mBuffer, i17, bArr, i12 + i16, i18);
            }
            i16 += i18;
            if (i16 == iMin) {
                return i16;
            }
            i15 = i16;
        }
    }

    private int readDirectlyFromStream(byte[] bArr, int i12, int i13) throws IOException {
        int i14 = this.mHostStream.read(bArr, i12, i13);
        if (i14 < 0) {
            this.mReachedEOF = true;
            return -1;
        }
        if (i14 > 0) {
            this.mOffset += i14;
            DecodeHelper.instance().releaseBytes(this.mBuffer);
            this.mBuffer = null;
        }
        return i14;
    }

    private int readFromBuffer(byte[] bArr, int i12, int i13) {
        int iMin = Math.min(i13, this.mBufferedSoFar - this.mOffset);
        System.arraycopy(this.mBuffer, this.mOffset, bArr, i12, iMin);
        this.mOffset += iMin;
        return iMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mHostStream.close();
        this.mClosed = true;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public byte[] getBuffer() {
        return this.mBuffer;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferLength() {
        return this.mBufferedSoFar;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferOffset() {
        return 0;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public FileDescriptor getFD() {
        return null;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i12, int i13) throws IOException {
        int i14;
        int directlyFromStream;
        int iBufferAndWriteTo;
        if (bArr == null || i12 < 0 || i13 <= 0) {
            throw new IOException("read parameters illegal");
        }
        int fromBuffer = -1;
        if (this.mReachedEOF) {
            return -1;
        }
        if (this.mMarkSupported) {
            i14 = i13;
        } else {
            if (this.mOffset < this.mBufferedSoFar) {
                fromBuffer = readFromBuffer(bArr, i12, i13);
                i14 = i13 - fromBuffer;
            } else {
                i14 = i13;
            }
            if (i14 > 0 && this.mBufferedSoFar < this.mBufferSize && (iBufferAndWriteTo = bufferAndWriteTo(bArr, (i12 + i13) - i14, i14)) >= 0) {
                i14 -= iBufferAndWriteTo;
                fromBuffer = fromBuffer < 0 ? iBufferAndWriteTo : fromBuffer + iBufferAndWriteTo;
            }
        }
        if (this.mReachedEOF || i14 <= 0 || (directlyFromStream = readDirectlyFromStream(bArr, (i12 + i13) - i14, i14)) < 0) {
            return fromBuffer;
        }
        return fromBuffer < 0 ? directlyFromStream : fromBuffer + directlyFromStream;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public void rewind() throws IOException {
        if (this.mMarkSupported) {
            this.mHostStream.reset();
        } else if (this.mOffset > this.mBufferedSoFar) {
            throw new IOException("cannot rewind cause input stream offset too far");
        }
        this.mOffset = 0;
        this.mReachedEOF = false;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public void rewindAndSetBufferSize(int i12) throws IOException {
        rewind();
        setBufferSize(i12);
    }

    public void setBufferSize(int i12) {
        this.mBufferSize = i12;
        if (this.mMarkSupported) {
            this.mHostStream.mark(i12);
        }
    }

    public RewindableInputStream(int i12, InputStream inputStream, int i13) {
        super(i12);
        this.mHostStream = inputStream;
        this.mMarkSupported = inputStream.markSupported();
        setBufferSize(i13);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) > 0) {
            return bArr[0];
        }
        return -1;
    }
}
