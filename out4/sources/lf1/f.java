package lf1;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.work.impl.background.systemjob.n;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(28)
public final class f {
    public final ArrayList a;
    public final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    public static final class a implements s<Drawable> {
        public final AnimatedImageDrawable a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.a = animatedImageDrawable;
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public final Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public final Drawable get() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.engine.s
        public final int getSize() {
            return m.d(Bitmap.Config.ARGB_8888) * this.a.getIntrinsicHeight() * this.a.getIntrinsicWidth() * 2;
        }

        @Override // com.bumptech.glide.load.engine.s
        public final void recycle() {
            this.a.stop();
            this.a.clearAnimationCallbacks();
        }
    }

    public static final class b implements ef1.g<ByteBuffer, Drawable> {
        public final f a;

        public b(f fVar) {
            this.a = fVar;
        }

        @Override // ef1.g
        public final boolean a(@NonNull ByteBuffer byteBuffer, @NonNull ef1.f fVar) throws IOException {
            ImageHeaderParser.ImageType imageTypeC = com.bumptech.glide.load.a.c(this.a.a, byteBuffer);
            if (imageTypeC != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                return Build.VERSION.SDK_INT >= 31 && imageTypeC == ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            return true;
        }

        @Override // ef1.g
        public final s<Drawable> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull ef1.f fVar) throws IOException {
            return f.a(n.a(byteBuffer), i, i2, fVar);
        }
    }

    public static final class c implements ef1.g<InputStream, Drawable> {
        public final f a;

        public c(f fVar) {
            this.a = fVar;
        }

        @Override // ef1.g
        public final boolean a(@NonNull InputStream inputStream, @NonNull ef1.f fVar) throws IOException {
            f fVar2 = this.a;
            ImageHeaderParser.ImageType imageTypeB = com.bumptech.glide.load.a.b(fVar2.a, inputStream, fVar2.b);
            if (imageTypeB != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
                return Build.VERSION.SDK_INT >= 31 && imageTypeB == ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            return true;
        }

        @Override // ef1.g
        public final s<Drawable> b(@NonNull InputStream inputStream, int i, int i2, @NonNull ef1.f fVar) throws IOException {
            return f.a(n.a(uf1.a.b(inputStream)), i, i2, fVar);
        }
    }

    public f(ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.a = arrayList;
        this.b = bVar;
    }

    public static a a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new jf1.h(i, i2, fVar));
        if (a10.c.b(drawableDecodeDrawable)) {
            return new a(a10.d.b(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }
}
