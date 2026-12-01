package lf1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements ef1.g<Drawable, Drawable> {
    @Override // ef1.g
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Drawable drawable, @NonNull ef1.f fVar) throws IOException {
        return true;
    }

    @Override // ef1.g
    @Nullable
    public final s<Drawable> b(@NonNull Drawable drawable, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new j(drawable2);
        }
        return null;
    }
}
