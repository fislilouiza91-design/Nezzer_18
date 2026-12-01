package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements a<byte[]> {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final int a() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final String getTag() {
        return "ByteArrayPool";
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final byte[] newArray(int i12) {
        return new byte[i12];
    }
}
