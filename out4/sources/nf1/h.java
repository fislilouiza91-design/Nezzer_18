package nf1;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements ef1.g<GifDecoder, Bitmap> {
    public final com.bumptech.glide.load.engine.bitmap_recycle.d a;

    public h(com.bumptech.glide.load.engine.bitmap_recycle.d dVar) {
        this.a = dVar;
    }

    @Override // ef1.g
    public final /* bridge */ /* synthetic */ boolean a(@NonNull GifDecoder gifDecoder, @NonNull ef1.f fVar) throws IOException {
        return true;
    }

    @Override // ef1.g
    public final s<Bitmap> b(@NonNull GifDecoder gifDecoder, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        return com.bumptech.glide.load.resource.bitmap.h.a(gifDecoder.a(), this.a);
    }
}
