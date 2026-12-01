package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements ef1.h<BitmapDrawable> {
    public final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    public final c b;

    public b(com.bumptech.glide.load.engine.bitmap_recycle.d dVar, c cVar) {
        this.a = dVar;
        this.b = cVar;
    }

    @Override // ef1.h
    @NonNull
    public final EncodeStrategy a(@NonNull ef1.f fVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // ef1.b
    public final boolean encode(@NonNull Object obj, @NonNull File file, @NonNull ef1.f fVar) {
        return this.b.encode(new h(((BitmapDrawable) ((com.bumptech.glide.load.engine.s) obj).get()).getBitmap(), this.a), file, fVar);
    }
}
