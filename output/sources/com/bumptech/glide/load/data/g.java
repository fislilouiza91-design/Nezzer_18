package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f41451c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f41452d = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f41453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41454b;

    public g(InputStream inputStream, int i12) {
        super(inputStream);
        if (i12 < -1 || i12 > 8) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Cannot add invalid orientation: "));
        }
        this.f41453a = (byte) i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i12;
        int i13;
        int i14 = this.f41454b;
        if (i14 < 2 || i14 > (i13 = f41452d)) {
            i12 = super.read();
        } else {
            i12 = i14 == i13 ? this.f41453a : f41451c[i14 - 2] & Draft_75.END_OF_FRAME;
        }
        if (i12 != -1) {
            this.f41454b++;
        }
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j12) throws IOException {
        long jSkip = super.skip(j12);
        if (jSkip > 0) {
            this.f41454b = (int) (((long) this.f41454b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(@NonNull byte[] bArr, int i12, int i13) throws IOException {
        int i14;
        int i15 = this.f41454b;
        int i16 = f41452d;
        if (i15 > i16) {
            i14 = super.read(bArr, i12, i13);
        } else if (i15 == i16) {
            bArr[i12] = this.f41453a;
            i14 = 1;
        } else if (i15 < 2) {
            i14 = super.read(bArr, i12, 2 - i15);
        } else {
            int iMin = Math.min(i16 - i15, i13);
            System.arraycopy(f41451c, this.f41454b - 2, bArr, i12, iMin);
            i14 = iMin;
        }
        if (i14 > 0) {
            this.f41454b += i14;
        }
        return i14;
    }
}
