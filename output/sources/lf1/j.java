package lf1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends h<Drawable> {
    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<Drawable> b() {
        return this.f60727a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        T t7 = this.f60727a;
        return Math.max(1, t7.getIntrinsicHeight() * t7.getIntrinsicWidth() * 4);
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
    }
}
