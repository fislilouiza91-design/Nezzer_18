package com.squareup.picasso;

import com.taobao.accs.data.Message;
import gz1.y;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends InputStream {
    public final InputStream a;
    public long b;
    public long c;
    public long d;
    public long e = -1;
    public boolean f = true;
    public final int g;

    public k(y.a aVar) {
        this.g = -1;
        this.a = aVar.markSupported() ? aVar : new BufferedInputStream(aVar, Message.FLAG_ERR);
        this.g = 1024;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final void f(long j) throws IOException {
        if (this.b > this.d || j < this.c) {
            throw new IOException("Cannot reset");
        }
        this.a.reset();
        i(this.c, j);
        this.b = j;
    }

    public final void h(long j) {
        try {
            long j2 = this.c;
            long j3 = this.b;
            InputStream inputStream = this.a;
            if (j2 >= j3 || j3 > this.d) {
                this.c = j3;
                inputStream.mark((int) (j - j3));
            } else {
                inputStream.reset();
                inputStream.mark((int) (j - this.c));
                i(this.c, this.b);
            }
            this.d = j;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to mark: " + e);
        }
    }

    public final void i(long j, long j2) throws IOException {
        while (j < j2) {
            long jSkip = this.a.skip(j2 - j);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j += jSkip;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        long j = this.b + ((long) i);
        if (this.d < j) {
            h(j);
        }
        this.e = this.b;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!this.f) {
            long j = this.b + 1;
            long j2 = this.d;
            if (j > j2) {
                h(j2 + ((long) this.g));
            }
        }
        int i = this.a.read();
        if (i != -1) {
            this.b++;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        f(this.e);
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (!this.f) {
            long j2 = this.b + j;
            if (j2 > this.d) {
                h(j2 + ((long) this.g));
            }
        }
        long jSkip = this.a.skip(j);
        this.b += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        if (!this.f) {
            long j = this.b;
            if (((long) bArr.length) + j > this.d) {
                h(j + ((long) bArr.length) + ((long) this.g));
            }
        }
        int i = this.a.read(bArr);
        if (i != -1) {
            this.b += (long) i;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f) {
            long j = this.b + ((long) i2);
            if (j > this.d) {
                h(j + ((long) this.g));
            }
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += (long) i3;
        }
        return i3;
    }
}
