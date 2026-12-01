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
    public final int f16813b;

    public f(int i10) {
        this.f16813b = i10;
    }

    public final Bitmap b(com.bumptech.glide.load.engine.bitmap_recycle.d dVar, Bitmap bitmap, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999019941")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1999019941", new Object[]{this, dVar, bitmap, Integer.valueOf(i10), Integer.valueOf(i11)});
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
        float f10 = this.f16813b;
        path.addRoundRect(rectF, new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206646295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-206646295", new Object[]{this, obj})).booleanValue();
        }
        return (obj instanceof f) && this.f16813b == ((f) obj).f16813b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2009708960") ? ((Integer) iSurgeon.surgeon$dispatch("2009708960", new Object[]{this})).intValue() : (-865778863) + this.f16813b;
    }

    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20187603")) {
            iSurgeon.surgeon$dispatch("20187603", new Object[]{this, messageDigest});
            return;
        }
        messageDigest.update(("com.example.app.TopRoundedCornersTransformation" + this.f16813b).getBytes());
    }
}
