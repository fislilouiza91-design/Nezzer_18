package com.squareup.picasso;

import gz1.y;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f48784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f48785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f48786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f48787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f48788e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48789f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f48790g;

    public k(y.a aVar) {
        this.f48790g = -1;
        this.f48784a = aVar.markSupported() ? aVar : new BufferedInputStream(aVar, 4096);
        this.f48790g = 1024;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.f48784a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f48784a.close();
    }

    public final void f(long j12) throws IOException {
        if (this.f48785b > this.f48787d || j12 < this.f48786c) {
            throw new IOException("Cannot reset");
        }
        this.f48784a.reset();
        i(this.f48786c, j12);
        this.f48785b = j12;
    }

    public final void h(long j12) {
        try {
            long j13 = this.f48786c;
            long j14 = this.f48785b;
            InputStream inputStream = this.f48784a;
            if (j13 >= j14 || j14 > this.f48787d) {
                this.f48786c = j14;
                inputStream.mark((int) (j12 - j14));
            } else {
                inputStream.reset();
                inputStream.mark((int) (j12 - this.f48786c));
                i(this.f48786c, this.f48785b);
            }
            this.f48787d = j12;
        } catch (IOException e12) {
            throw new IllegalStateException("Unable to mark: " + e12);
        }
    }

    public final void i(long j12, long j13) throws IOException {
        while (j12 < j13) {
            long jSkip = this.f48784a.skip(j13 - j12);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j12 += jSkip;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i12) {
        long j12 = this.f48785b + ((long) i12);
        if (this.f48787d < j12) {
            h(j12);
        }
        this.f48788e = this.f48785b;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f48784a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!this.f48789f) {
            long j12 = this.f48785b + 1;
            long j13 = this.f48787d;
            if (j12 > j13) {
                h(j13 + ((long) this.f48790g));
            }
        }
        int i12 = this.f48784a.read();
        if (i12 != -1) {
            this.f48785b++;
        }
        return i12;
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        f(this.f48788e);
    }

    @Override // java.io.InputStream
    public final long skip(long j12) throws IOException {
        if (!this.f48789f) {
            long j13 = this.f48785b + j12;
            if (j13 > this.f48787d) {
                h(j13 + ((long) this.f48790g));
            }
        }
        long jSkip = this.f48784a.skip(j12);
        this.f48785b += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        if (!this.f48789f) {
            long j12 = this.f48785b;
            if (((long) bArr.length) + j12 > this.f48787d) {
                h(j12 + ((long) bArr.length) + ((long) this.f48790g));
            }
        }
        int i12 = this.f48784a.read(bArr);
        if (i12 != -1) {
            this.f48785b += (long) i12;
        }
        return i12;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i12, int i13) throws IOException {
        if (!this.f48789f) {
            long j12 = this.f48785b + ((long) i13);
            if (j12 > this.f48787d) {
                h(j12 + ((long) this.f48790g));
            }
        }
        int i14 = this.f48784a.read(bArr, i12, i13);
        if (i14 != -1) {
            this.f48785b += (long) i14;
        }
        return i14;
    }
}
