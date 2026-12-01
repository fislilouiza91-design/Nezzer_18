package com.bumptech.glide.load.resource.bitmap;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f41758a;

    public m0(ByteBuffer byteBuffer) {
        this.f41758a = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f41758a.limit();
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j12, byte[] bArr, int i12, int i13) {
        if (j12 >= this.f41758a.limit()) {
            return -1;
        }
        this.f41758a.position((int) j12);
        int iMin = Math.min(i13, this.f41758a.remaining());
        this.f41758a.get(bArr, i12, iMin);
        return iMin;
    }
}
