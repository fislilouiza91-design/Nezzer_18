package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.taobao.zcache.global.ZCacheGlobal;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FileOutputStream f41444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f41445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f41446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41447d;

    public c(@NonNull FileOutputStream fileOutputStream, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f41444a = fileOutputStream;
        this.f41446c = bVar;
        this.f41445b = (byte[]) bVar.b(ZCacheGlobal.ZCacheFeatureDisableIncrement, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f41444a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f41445b;
            if (bArr != null) {
                this.f41446c.put(bArr);
                this.f41445b = null;
            }
        } catch (Throwable th2) {
            fileOutputStream.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i12 = this.f41447d;
        FileOutputStream fileOutputStream = this.f41444a;
        if (i12 > 0) {
            fileOutputStream.write(this.f41445b, 0, i12);
            this.f41447d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i12) throws IOException {
        byte[] bArr = this.f41445b;
        int i13 = this.f41447d;
        int i14 = i13 + 1;
        this.f41447d = i14;
        bArr[i13] = (byte) i12;
        if (i14 != bArr.length || i14 <= 0) {
            return;
        }
        this.f41444a.write(bArr, 0, i14);
        this.f41447d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i12, int i13) throws IOException {
        int i14 = 0;
        do {
            int i15 = i13 - i14;
            int i16 = i12 + i14;
            int i17 = this.f41447d;
            FileOutputStream fileOutputStream = this.f41444a;
            if (i17 == 0 && i15 >= this.f41445b.length) {
                fileOutputStream.write(bArr, i16, i15);
                return;
            }
            int iMin = Math.min(i15, this.f41445b.length - i17);
            System.arraycopy(bArr, i16, this.f41445b, this.f41447d, iMin);
            int i18 = this.f41447d + iMin;
            this.f41447d = i18;
            i14 += iMin;
            byte[] bArr2 = this.f41445b;
            if (i18 == bArr2.length && i18 > 0) {
                fileOutputStream.write(bArr2, 0, i18);
                this.f41447d = 0;
            }
        } while (i14 < i13);
    }
}
