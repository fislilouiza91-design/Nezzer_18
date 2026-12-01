package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements ef1.g<ByteBuffer, Bitmap> {
    public final u a;

    public k(u uVar) {
        this.a = uVar;
    }

    @Override // ef1.g
    public final boolean a(@NonNull ByteBuffer byteBuffer, @NonNull ef1.f fVar) throws IOException {
        this.a.getClass();
        return true;
    }

    @Override // ef1.g
    public final com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        u uVar = this.a;
        return uVar.a(new a0.a(byteBuffer, uVar.d, uVar.c), i, i2, fVar, u.k);
    }
}
