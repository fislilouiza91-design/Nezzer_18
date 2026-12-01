package aj1;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f604a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h2.b f605b = new h2.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h2.a f606c = new h2.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h2.c f607d = new h2.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f608e = new DecelerateInterpolator();

    public static float a(float f12, float f13, float f14) {
        return androidx.appcompat.graphics.drawable.a.a(f13, f12, f14, f12);
    }

    public static float b(float f12, float f13, @FloatRange(from = 0.0d, to = 1.0d) float f14, @FloatRange(from = 0.0d, to = 1.0d) float f15, @FloatRange(from = 0.0d, to = 1.0d) float f16) {
        if (f16 < f14) {
            return f12;
        }
        return f16 > f15 ? f13 : a(f12, f13, (f16 - f14) / (f15 - f14));
    }
}
