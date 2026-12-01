package org.android.spdy;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SpdyByteArray implements Comparable<SpdyByteArray> {
    private byte[] byteArray;
    int dataLength;
    private boolean isDirectBuffer;
    int length;
    private ByteBuffer mByteBuffer;

    public SpdyByteArray() {
        this.mByteBuffer = null;
        this.isDirectBuffer = false;
        this.byteArray = null;
        this.length = 0;
        this.dataLength = 0;
    }

    public byte[] getByteArray() {
        return this.byteArray;
    }

    public ByteBuffer getByteBuffer() {
        return this.mByteBuffer;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public boolean isUseDirectBuffer() {
        return this.isDirectBuffer;
    }

    public void recycle() {
        Arrays.fill(this.byteArray, (byte) 0);
        this.dataLength = 0;
        this.mByteBuffer = null;
        SpdyBytePool.getInstance().recycle(this);
    }

    public void setByteArrayDataLength(int i12) {
        this.dataLength = i12;
    }

    public void setDirectBufferMode(boolean z12) {
        this.isDirectBuffer = z12;
    }

    public void setDirectByteBuffer(ByteBuffer byteBuffer) {
        this.mByteBuffer = byteBuffer;
    }

    @Override // java.lang.Comparable
    public int compareTo(SpdyByteArray spdyByteArray) {
        int i12 = this.length;
        int i13 = spdyByteArray.length;
        if (i12 != i13) {
            return i12 - i13;
        }
        if (this.byteArray == null) {
            return -1;
        }
        if (spdyByteArray.byteArray == null) {
            return 1;
        }
        return hashCode() - spdyByteArray.hashCode();
    }

    public SpdyByteArray(int i12) {
        this.mByteBuffer = null;
        this.isDirectBuffer = false;
        this.byteArray = new byte[i12];
        this.length = i12;
        this.dataLength = 0;
    }
}
