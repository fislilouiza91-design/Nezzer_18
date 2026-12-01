package uf1;

import androidx.annotation.GuardedBy;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("POOL")
    public static final ArrayDeque f70603c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclableBufferedInputStream f70604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f70605b;

    static {
        char[] cArr = m.f70617a;
        f70603c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.f70604a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f70604a.close();
    }

    public final void f() {
        this.f70605b = null;
        this.f70604a = null;
        ArrayDeque arrayDeque = f70603c;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i12) {
        this.f70604a.mark(i12);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f70604a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f70604a.read();
        } catch (IOException e12) {
            this.f70605b = e12;
            throw e12;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f70604a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j12) throws IOException {
        try {
            return this.f70604a.skip(j12);
        } catch (IOException e12) {
            this.f70605b = e12;
            throw e12;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f70604a.read(bArr);
        } catch (IOException e12) {
            this.f70605b = e12;
            throw e12;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i12, int i13) throws IOException {
        try {
            return this.f70604a.read(bArr, i12, i13);
        } catch (IOException e12) {
            this.f70605b = e12;
            throw e12;
        }
    }
}
