package nf1;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements ef1.i<c> {
    public final ef1.i<Bitmap> b;

    public f(ef1.i<Bitmap> iVar) {
        l.c(iVar, "Argument must not be null");
        this.b = iVar;
    }

    @Override // ef1.i
    @NonNull
    public final s<c> a(@NonNull Context context, @NonNull s<c> sVar, int i, int i2) {
        c cVar = sVar.get();
        s<Bitmap> hVar = new com.bumptech.glide.load.resource.bitmap.h(cVar.getFirstFrame(), Glide.get(context).getBitmapPool());
        ef1.i<Bitmap> iVar = this.b;
        s<Bitmap> sVarA = iVar.a(context, hVar, i, i2);
        if (!hVar.equals(sVarA)) {
            hVar.recycle();
        }
        cVar.a.a.c(iVar, sVarA.get());
        return sVar;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.b.equals(((f) obj).b);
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
