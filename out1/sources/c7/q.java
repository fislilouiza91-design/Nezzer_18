package c7;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static androidx.collection.i<WeakReference<Interpolator>> f4669b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f4668a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f4670c = JsonReader.a.a("t", "s", "e", "o", "i", AHESnapshotModel.KEY_H, "to", "ti");

    public static <T> e7.a<T> a(JsonReader jsonReader, com.airbnb.lottie.d dVar, float f10, h0<T> h0Var, boolean z10) throws IOException {
        Interpolator interpolatorB;
        Interpolator interpolator;
        WeakReference weakReference;
        if (!z10) {
            return new e7.a<>(h0Var.a(jsonReader, f10));
        }
        jsonReader.h();
        PointF pointFB = null;
        PointF pointFB2 = null;
        T tA = null;
        T tA2 = null;
        PointF pointFB3 = null;
        PointF pointFB4 = null;
        boolean z11 = false;
        float fY = 0.0f;
        while (jsonReader.r()) {
            switch (jsonReader.E(f4670c)) {
                case 0:
                    fY = (float) jsonReader.y();
                    break;
                case 1:
                    tA2 = h0Var.a(jsonReader, f10);
                    break;
                case 2:
                    tA = h0Var.a(jsonReader, f10);
                    break;
                case 3:
                    pointFB = p.b(jsonReader, f10);
                    break;
                case 4:
                    pointFB2 = p.b(jsonReader, f10);
                    break;
                case 5:
                    z11 = jsonReader.z() == 1;
                    break;
                case 6:
                    pointFB4 = p.b(jsonReader, f10);
                    break;
                case 7:
                    pointFB3 = p.b(jsonReader, f10);
                    break;
                default:
                    jsonReader.G();
                    break;
            }
        }
        jsonReader.k();
        if (z11) {
            interpolator = f4668a;
            tA = tA2;
        } else {
            if (pointFB == null || pointFB2 == null) {
                interpolatorB = f4668a;
            } else {
                float f11 = -f10;
                pointFB.x = d7.h.b(pointFB.x, f11, f10);
                pointFB.y = d7.h.b(pointFB.y, -100.0f, 100.0f);
                pointFB2.x = d7.h.b(pointFB2.x, f11, f10);
                float fB = d7.h.b(pointFB2.y, -100.0f, 100.0f);
                pointFB2.y = fB;
                float f12 = pointFB.x;
                float f13 = pointFB.y;
                float f14 = pointFB2.x;
                PathMeasure pathMeasure = d7.i.f12838a;
                int i10 = f12 != 0.0f ? (int) (527 * f12) : 17;
                if (f13 != 0.0f) {
                    i10 = (int) (i10 * 31 * f13);
                }
                if (f14 != 0.0f) {
                    i10 = (int) (i10 * 31 * f14);
                }
                if (fB != 0.0f) {
                    i10 = (int) (i10 * 31 * fB);
                }
                synchronized (q.class) {
                    if (f4669b == null) {
                        f4669b = new androidx.collection.i<>();
                    }
                    weakReference = (WeakReference) f4669b.e(i10, null);
                }
                Interpolator interpolator2 = weakReference != null ? (Interpolator) weakReference.get() : null;
                if (weakReference == null || interpolator2 == null) {
                    pointFB.x /= f10;
                    pointFB.y /= f10;
                    float f15 = pointFB2.x / f10;
                    pointFB2.x = f15;
                    float f16 = pointFB2.y / f10;
                    pointFB2.y = f16;
                    try {
                        interpolatorB = w1.a.b(pointFB.x, pointFB.y, f15, f16);
                    } catch (IllegalArgumentException e10) {
                        interpolatorB = e10.getMessage().equals("The Path cannot loop back on itself.") ? w1.a.b(Math.min(pointFB.x, 1.0f), pointFB.y, Math.max(pointFB2.x, 0.0f), pointFB2.y) : new LinearInterpolator();
                    }
                    try {
                        b(i10, new WeakReference(interpolatorB));
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                } else {
                    interpolatorB = interpolator2;
                }
            }
            interpolator = interpolatorB;
        }
        e7.a<T> aVar = new e7.a<>(dVar, tA2, tA, interpolator, fY, null);
        aVar.f13058m = pointFB4;
        aVar.f13059n = pointFB3;
        return aVar;
    }

    public static void b(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f4669b.g(i10, weakReference);
        }
    }
}
