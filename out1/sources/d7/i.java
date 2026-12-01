package d7;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.os.Build;
import java.io.Closeable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathMeasure f12838a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f12839b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Path f12840c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f12841d = new float[4];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f12842e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f12843f = -1.0f;

    public static void a(Path path, float f10, float f11, float f12) {
        PathMeasure pathMeasure = f12838a;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            com.airbnb.lottie.c.a();
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            com.airbnb.lottie.c.a();
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = h.c(fMin, length);
            fMax = h.c(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = h.c(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = h.c(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            com.airbnb.lottie.c.a();
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        Path path2 = f12839b;
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        Path path3 = f12840c;
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        com.airbnb.lottie.c.a();
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static float c() {
        if (f12843f == -1.0f) {
            f12843f = Resources.getSystem().getDisplayMetrics().density;
        }
        return f12843f;
    }

    public static float d(Matrix matrix) {
        float[] fArr = f12841d;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f12842e;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static void e(Canvas canvas, RectF rectF, Paint paint) {
        f(canvas, rectF, paint, 31);
    }

    public static void f(Canvas canvas, RectF rectF, Paint paint, int i10) {
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i10);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        com.airbnb.lottie.c.a();
    }
}
