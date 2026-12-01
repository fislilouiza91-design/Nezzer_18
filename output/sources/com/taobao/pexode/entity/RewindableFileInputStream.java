package com.taobao.pexode.entity;

import androidx.annotation.NonNull;
import aq0.a0;
import com.taobao.analysis.v3.Constants;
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

    public RewindableFileInputStream(@NonNull FileInputStream fileInputStream, int i12) {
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
            setBufferSize(i12);
        } else if (this.mFD != null) {
            resetInputType(2);
        }
    }

    private boolean reposition(IOException[] iOExceptionArr) {
        long j12 = this.mInitialPosition;
        if (j12 >= 0) {
            try {
                this.mChannel.position(j12);
                return true;
            } catch (IOException e12) {
                if (iOExceptionArr != null && iOExceptionArr.length > 0) {
                    iOExceptionArr[0] = e12;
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
    public int read(byte[] bArr, int i12, int i13) throws IOException {
        return this.mCanReposition ? this.mHostStream.read(bArr, i12, i13) : super.read(bArr, i12, i13);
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
        StringBuilder sb2 = new StringBuilder("cannot rewind cause file stream reposition(");
        sb2.append(this.mInitialPosition);
        sb2.append(Constants.Symbol.COLON);
        sb2.append(this.mFD);
        sb2.append(") failed, detail=");
        throw new IOException(a0.b(sb2, iOException != null ? iOException.getMessage() : "null", "!"));
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public void rewindAndSetBufferSize(int i12) throws IOException {
        rewind();
        setBufferSize(i12);
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.mCanReposition) {
            return this.mHostStream.read();
        }
        return super.read();
    }
}
