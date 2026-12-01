package aj1;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final h2.b b = new h2.b();
    public static final h2.a c = new h2.a();
    public static final h2.c d = new h2.c();
    public static final DecelerateInterpolator e = new DecelerateInterpolator();

    public static float a(float f, float f2, float f3) {
        return androidx.appcompat.graphics.drawable.a.a(f2, f, f3, f);
    }

    public static float b(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, @FloatRange(from = 0.0d, to = 1.0d) float f4, @FloatRange(from = 0.0d, to = 1.0d) float f5) {
        if (f5 < f3) {
            return f;
        }
        return f5 > f4 ? f2 : a(f, f2, (f5 - f3) / (f4 - f3));
    }
}
