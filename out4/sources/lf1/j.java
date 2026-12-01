package lf1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends h<Drawable> {
    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<Drawable> b() {
        return this.a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        T t = this.a;
        return Math.max(1, t.getIntrinsicHeight() * t.getIntrinsicWidth() * 4);
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
    }
}
