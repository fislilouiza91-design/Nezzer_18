package com.taobao.pexode.entity;

import androidx.annotation.NonNull;
import aq0.a0;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RewindableFileInputStream extends RewindableInputStream {
    private boolean mCanReposition;
    private FileChannel mChannel;
    private FileDescriptor mFD;
    private long mInitialPosition;

    public RewindableFileInputStream(@NonNull FileInputStream fileInputStream, int i) {
        super(fileInputStream, 0);
        this.mChannel = fileInputStream.getChannel();
        try {
            this.mFD = fileInputStream.getFD();
        } catch (IOException unused) {
        }
        this.mInitialPosition = -1L;
        FileChannel fileChannel = this.mChannel;
        if (fileChannel != null) {
            try {
                this.mInitialPosition = fileChannel.position();
            } catch (IOException unused2) {
            }
        }
        boolean zReposition = reposition(null);
        this.mCanReposition = zReposition;
        if (!zReposition) {
            setBufferSize(i);
        } else if (this.mFD != null) {
            resetInputType(2);
        }
    }

    private boolean reposition(IOException[] iOExceptionArr) {
        long j = this.mInitialPosition;
        if (j >= 0) {
            try {
                this.mChannel.position(j);
                return true;
            } catch (IOException e) {
                if (iOExceptionArr != null && iOExceptionArr.length > 0) {
                    iOExceptionArr[0] = e;
                }
            }
        }
        return false;
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public FileDescriptor getFD() {
        return this.mFD;
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.mCanReposition ? this.mHostStream.read(bArr, i, i2) : super.read(bArr, i, i2);
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public void rewind() throws IOException {
        if (!this.mCanReposition) {
            super.rewind();
            return;
        }
        if (this.mClosed) {
            throw new IOException("cannot rewind cause file stream has been closed!");
        }
        IOException[] iOExceptionArr = new IOException[1];
        if (reposition(iOExceptionArr)) {
            return;
        }
        IOException iOException = iOExceptionArr[0];
        StringBuilder sb = new StringBuilder("cannot rewind cause file stream reposition(");
        sb.append(this.mInitialPosition);
        sb.append(":");
        sb.append(this.mFD);
        sb.append(") failed, detail=");
        throw new IOException(a0.b(sb, iOException != null ? iOException.getMessage() : "null", "!"));
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public void rewindAndSetBufferSize(int i) throws IOException {
        rewind();
        setBufferSize(i);
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.mCanReposition) {
            return this.mHostStream.read();
        }
        return super.read();
    }
}
