package of1;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements e<Drawable, byte[]> {
    public final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    public final a b;
    public final d c;

    public c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar, @NonNull a aVar, @NonNull d dVar2) {
        this.a = dVar;
        this.b = aVar;
        this.c = dVar2;
    }

    @Override // of1.e
    @Nullable
    public final s<byte[]> a(@NonNull s<Drawable> sVar, @NonNull ef1.f fVar) {
        Drawable drawable = sVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(h.a(((BitmapDrawable) drawable).getBitmap(), this.a), fVar);
        }
        if (drawable instanceof nf1.c) {
            return this.c.a(sVar, fVar);
        }
        return null;
    }
}
