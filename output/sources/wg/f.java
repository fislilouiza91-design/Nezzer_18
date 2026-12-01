package wg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.resource.bitmap.i;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72051b;

    public f(int i12) {
        this.f72051b = i12;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.i
    public final Bitmap b(com.bumptech.glide.load.engine.bitmap_recycle.d dVar, Bitmap bitmap, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999019941")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1999019941", new Object[]{this, dVar, bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "494408742")) {
            return (Bitmap) iSurgeon2.surgeon$dispatch("494408742", new Object[]{this, dVar, bitmap});
        }
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = dVar.get(width, height, config);
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        float f12 = this.f72051b;
        path.addRoundRect(rectF, new float[]{f12, f12, f12, f12, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206646295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-206646295", new Object[]{this, obj})).booleanValue();
        }
        return (obj instanceof f) && this.f72051b == ((f) obj).f72051b;
    }

    @Override // ef1.c
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2009708960") ? ((Integer) iSurgeon.surgeon$dispatch("2009708960", new Object[]{this})).intValue() : (-865778863) + this.f72051b;
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20187603")) {
            iSurgeon.surgeon$dispatch("20187603", new Object[]{this, messageDigest});
            return;
        }
        messageDigest.update(("com.example.app.TopRoundedCornersTransformation" + this.f72051b).getBytes());
    }
}
