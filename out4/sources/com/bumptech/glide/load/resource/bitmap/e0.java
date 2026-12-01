package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 implements ef1.g<Uri, Bitmap> {
    public final lf1.k a;
    public final com.bumptech.glide.load.engine.bitmap_recycle.d b;

    public e0(lf1.k kVar, com.bumptech.glide.load.engine.bitmap_recycle.d dVar) {
        this.a = kVar;
        this.b = dVar;
    }

    @Override // ef1.g
    public final boolean a(@NonNull Uri uri, @NonNull ef1.f fVar) throws IOException {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // ef1.g
    @Nullable
    public final com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull Uri uri, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        com.bumptech.glide.load.engine.s sVarC = this.a.c(uri, fVar);
        if (sVarC == null) {
            return null;
        }
        return v.a(this.b, (Drawable) ((lf1.h) sVarC).get(), i, i2);
    }
}
