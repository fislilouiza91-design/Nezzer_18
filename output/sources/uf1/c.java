package uf1;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f70602b;

    public c(@NonNull InputStream inputStream, long j12) {
        super(inputStream);
        this.f70601a = j12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() throws IOException {
        return (int) Math.max(this.f70601a - ((long) this.f70602b), ((FilterInputStream) this).in.available());
    }

    public final void f(int i12) throws IOException {
        if (i12 >= 0) {
            this.f70602b += i12;
            return;
        }
        long j12 = this.f70602b;
        long j13 = this.f70601a;
        if (j13 - j12 <= 0) {
            return;
        }
        StringBuilder sbA = androidx.concurrent.futures.a.a(j13, "Failed to read all expected data, expected: ", ", but read: ");
        sbA.append(this.f70602b);
        throw new IOException(sbA.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws IOException {
        int i12;
        i12 = super.read();
        f(i12 >= 0 ? 1 : -1);
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i12, int i13) throws IOException {
        int i14;
        i14 = super.read(bArr, i12, i13);
        f(i14);
        return i14;
    }
}
