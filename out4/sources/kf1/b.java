package kf1;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements s<byte[]> {
    public final byte[] a;

    public b(byte[] bArr) {
        l.c(bArr, "Argument must not be null");
        this.a = bArr;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<byte[]> b() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final byte[] get() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return this.a.length;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
    }
}
