package com.taobao.pexode.entity;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RewindableByteArrayStream extends RewindableStream {
    private byte[] buf;
    private int count;
    private final int mInitialOffset;
    private int mark;
    private int pos;

    public RewindableByteArrayStream(byte[] bArr, int i12, int i13) {
        super(1);
        this.buf = bArr;
        this.pos = i12;
        this.mark = i12;
        int i14 = i13 + i12;
        this.count = i14 > bArr.length ? bArr.length : i14;
        this.mInitialOffset = i12;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.count - this.pos;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public byte[] getBuffer() {
        return this.buf;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferLength() {
        return this.count;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferOffset() {
        return this.mInitialOffset;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public FileDescriptor getFD() {
        return null;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i12) {
        this.mark = this.pos;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        int i12;
        int i13 = this.pos;
        if (i13 < this.count) {
            byte[] bArr = this.buf;
            this.pos = i13 + 1;
            i12 = bArr[i13] & Draft_75.END_OF_FRAME;
        } else {
            i12 = -1;
        }
        return i12;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.pos = this.mark;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public void rewind() {
        this.pos = this.mInitialOffset;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public void rewindAndSetBufferSize(int i12) {
        rewind();
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j12) {
        if (j12 <= 0) {
            return 0L;
        }
        int i12 = this.pos;
        int i13 = this.count;
        if (i13 - i12 >= j12) {
            i13 = (int) (((long) i12) + j12);
        }
        this.pos = i13;
        return i13 - i12;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i12, int i13) {
        int i14 = this.pos;
        int i15 = this.count;
        if (i14 >= i15) {
            return -1;
        }
        if (i13 == 0) {
            return 0;
        }
        if (i15 - i14 < i13) {
            i13 = i15 - i14;
        }
        System.arraycopy(this.buf, i14, bArr, i12, i13);
        this.pos += i13;
        return i13;
    }
}
