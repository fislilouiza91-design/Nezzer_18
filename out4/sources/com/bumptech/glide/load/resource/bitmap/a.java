package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<DataType> implements ef1.g<DataType, BitmapDrawable> {
    public final ef1.g<DataType, Bitmap> a;
    public final Resources b;

    public a(@NonNull Resources resources, @NonNull ef1.g<DataType, Bitmap> gVar) {
        uf1.l.c(resources, "Argument must not be null");
        this.b = resources;
        this.a = gVar;
    }

    @Override // ef1.g
    public final boolean a(@NonNull DataType datatype, @NonNull ef1.f fVar) throws IOException {
        return this.a.a(datatype, fVar);
    }

    @Override // ef1.g
    public final com.bumptech.glide.load.engine.s<BitmapDrawable> b(@NonNull DataType datatype, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        com.bumptech.glide.load.engine.s<Bitmap> sVarB = this.a.b(datatype, i, i2, fVar);
        if (sVarB == null) {
            return null;
        }
        return new c0(this.b, sVarB);
    }
}
