package uf1;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70613a;

    public j(@NonNull d dVar) {
        super(dVar);
        this.f70613a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        int i12 = this.f70613a;
        return i12 == Integer.MIN_VALUE ? super.available() : Math.min(i12, super.available());
    }

    public final long f(long j12) {
        int i12 = this.f70613a;
        if (i12 == 0) {
            return -1L;
        }
        return (i12 == Integer.MIN_VALUE || j12 <= ((long) i12)) ? j12 : i12;
    }

    public final void h(long j12) {
        int i12 = this.f70613a;
        if (i12 == Integer.MIN_VALUE || j12 == -1) {
            return;
        }
        this.f70613a = (int) (((long) i12) - j12);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i12) {
        super.mark(i12);
        this.f70613a = i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (f(1L) == -1) {
            return -1;
        }
        int i12 = super.read();
        h(1L);
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        super.reset();
        this.f70613a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j12) throws IOException {
        long jF = f(j12);
        if (jF == -1) {
            return 0L;
        }
        long jSkip = super.skip(jF);
        h(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(@NonNull byte[] bArr, int i12, int i13) throws IOException {
        int iF = (int) f(i13);
        if (iF == -1) {
            return -1;
        }
        int i14 = super.read(bArr, i12, iF);
        h(i14);
        return i14;
    }
}
