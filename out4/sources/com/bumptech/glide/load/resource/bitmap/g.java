package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(api = 28)
public final class g implements ef1.g<ImageDecoder.Source, Bitmap> {
    public final com.bumptech.glide.load.engine.bitmap_recycle.e a = new com.bumptech.glide.load.engine.bitmap_recycle.e();

    @Override // ef1.g
    public final /* bridge */ /* synthetic */ boolean a(@NonNull ImageDecoder.Source source, @NonNull ef1.f fVar) throws IOException {
        e.b(source);
        return true;
    }

    @Override // ef1.g
    public final /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        return c(d.a(source), i, i2, fVar);
    }

    public final h c(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new jf1.h(i, i2, fVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new h(bitmapDecodeBitmap, this.a);
    }
}
