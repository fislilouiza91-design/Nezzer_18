package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w implements ef1.i<Drawable> {
    public final ef1.i<Bitmap> b;
    public final boolean c;

    public w(ef1.i<Bitmap> iVar, boolean z) {
        this.b = iVar;
        this.c = z;
    }

    @Override // ef1.i
    @NonNull
    public final com.bumptech.glide.load.engine.s<Drawable> a(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.s<Drawable> sVar, int i, int i2) {
        com.bumptech.glide.load.engine.bitmap_recycle.d bitmapPool = Glide.get(context).getBitmapPool();
        Drawable drawable = sVar.get();
        h hVarA = v.a(bitmapPool, drawable, i, i2);
        if (hVarA != null) {
            com.bumptech.glide.load.engine.s<Bitmap> sVarA = this.b.a(context, hVarA, i, i2);
            if (!sVarA.equals(hVarA)) {
                return new c0(context.getResources(), sVarA);
            }
            sVarA.recycle();
            return sVar;
        }
        if (!this.c) {
            return sVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.b.equals(((w) obj).b);
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
    }
}
