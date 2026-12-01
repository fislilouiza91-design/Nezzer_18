package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(api = 28)
public final class b0 implements ef1.g<InputStream, Bitmap> {
    public final g a = new g();

    @Override // ef1.g
    public final /* bridge */ /* synthetic */ boolean a(@NonNull InputStream inputStream, @NonNull ef1.f fVar) throws IOException {
        return true;
    }

    @Override // ef1.g
    public final com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull InputStream inputStream, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        return this.a.c(androidx.work.impl.background.systemjob.n.a(uf1.a.b(inputStream)), i, i2, fVar);
    }
}
