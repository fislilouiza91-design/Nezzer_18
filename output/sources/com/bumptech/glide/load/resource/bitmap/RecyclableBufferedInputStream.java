package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.zcache.global.ZCacheGlobal;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class RecyclableBufferedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f41706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f41711f;

    public static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        super(inputStream);
        this.f41709d = -1;
        this.f41711f = bVar;
        this.f41706a = (byte[]) bVar.b(ZCacheGlobal.ZCacheFeatureDisableIncrement, byte[].class);
    }

    public static void i() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f41706a == null || inputStream == null) {
            i();
            throw null;
        }
        return (this.f41707b - this.f41710e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f41706a != null) {
            this.f41711f.put(this.f41706a);
            this.f41706a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final int f(InputStream inputStream, byte[] bArr) throws IOException {
        int i12 = this.f41709d;
        if (i12 != -1) {
            int i13 = this.f41710e - i12;
            int i14 = this.f41708c;
            if (i13 < i14) {
                if (i12 == 0 && i14 > bArr.length && this.f41707b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i14) {
                        i14 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f41711f.b(i14, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f41706a = bArr2;
                    this.f41711f.put(bArr);
                    bArr = bArr2;
                } else if (i12 > 0) {
                    System.arraycopy(bArr, i12, bArr, 0, bArr.length - i12);
                }
                int i15 = this.f41710e - this.f41709d;
                this.f41710e = i15;
                this.f41709d = 0;
                this.f41707b = 0;
                int i16 = inputStream.read(bArr, i15, bArr.length - i15);
                int i17 = this.f41710e;
                if (i16 > 0) {
                    i17 += i16;
                }
                this.f41707b = i17;
                return i16;
            }
        }
        int i18 = inputStream.read(bArr);
        if (i18 > 0) {
            this.f41709d = -1;
            this.f41710e = 0;
            this.f41707b = i18;
        }
        return i18;
    }

    public final synchronized void h() {
        if (this.f41706a != null) {
            this.f41711f.put(this.f41706a);
            this.f41706a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i12) {
        this.f41708c = Math.max(this.f41708c, i12);
        this.f41709d = this.f41710e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws IOException {
        byte[] bArr = this.f41706a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            i();
            throw null;
        }
        if (this.f41710e >= this.f41707b && f(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f41706a && (bArr = this.f41706a) == null) {
            i();
            throw null;
        }
        int i12 = this.f41707b;
        int i13 = this.f41710e;
        if (i12 - i13 <= 0) {
            return -1;
        }
        this.f41710e = i13 + 1;
        return bArr[i13] & Draft_75.END_OF_FRAME;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        if (this.f41706a == null) {
            throw new IOException("Stream is closed");
        }
        int i12 = this.f41709d;
        if (-1 == i12) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f41710e + " markLimit: " + this.f41708c);
        }
        this.f41710e = i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j12) throws IOException {
        if (j12 < 1) {
            return 0L;
        }
        byte[] bArr = this.f41706a;
        if (bArr == null) {
            i();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            i();
            throw null;
        }
        int i12 = this.f41707b;
        int i13 = this.f41710e;
        if (i12 - i13 >= j12) {
            this.f41710e = (int) (((long) i13) + j12);
            return j12;
        }
        long j13 = ((long) i12) - ((long) i13);
        this.f41710e = i12;
        if (this.f41709d == -1 || j12 > this.f41708c) {
            long jSkip = inputStream.skip(j12 - j13);
            if (jSkip > 0) {
                this.f41709d = -1;
            }
            return j13 + jSkip;
        }
        if (f(inputStream, bArr) == -1) {
            return j13;
        }
        int i14 = this.f41707b;
        int i15 = this.f41710e;
        if (i14 - i15 >= j12 - j13) {
            this.f41710e = (int) ((((long) i15) + j12) - j13);
            return j12;
        }
        long j14 = (j13 + ((long) i14)) - ((long) i15);
        this.f41710e = i14;
        return j14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(@NonNull byte[] bArr, int i12, int i13) throws IOException {
        int i14;
        int i15;
        byte[] bArr2 = this.f41706a;
        if (bArr2 == null) {
            i();
            throw null;
        }
        if (i13 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i16 = this.f41710e;
            int i17 = this.f41707b;
            if (i16 < i17) {
                int i18 = i17 - i16;
                if (i18 >= i13) {
                    i18 = i13;
                }
                System.arraycopy(bArr2, i16, bArr, i12, i18);
                this.f41710e += i18;
                if (i18 == i13 || inputStream.available() == 0) {
                    return i18;
                }
                i12 += i18;
                i14 = i13 - i18;
            } else {
                i14 = i13;
            }
            while (true) {
                if (this.f41709d == -1 && i14 >= bArr2.length) {
                    i15 = inputStream.read(bArr, i12, i14);
                    if (i15 == -1) {
                        return i14 != i13 ? i13 - i14 : -1;
                    }
                } else {
                    if (f(inputStream, bArr2) == -1) {
                        return i14 != i13 ? i13 - i14 : -1;
                    }
                    if (bArr2 != this.f41706a && (bArr2 = this.f41706a) == null) {
                        i();
                        throw null;
                    }
                    int i19 = this.f41707b;
                    int i22 = this.f41710e;
                    i15 = i19 - i22;
                    if (i15 >= i14) {
                        i15 = i14;
                    }
                    System.arraycopy(bArr2, i22, bArr, i12, i15);
                    this.f41710e += i15;
                }
                i14 -= i15;
                if (i14 == 0) {
                    return i13;
                }
                if (inputStream.available() == 0) {
                    return i13 - i14;
                }
                i12 += i15;
            }
        } else {
            i();
            throw null;
        }
    }
}
