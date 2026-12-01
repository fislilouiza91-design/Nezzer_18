package w1;

import android.graphics.Path;
import android.view.animation.PathInterpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(21)
public final class a {
    @DoNotInline
    public static PathInterpolator a(float f12, float f13) {
        return new PathInterpolator(f12, f13);
    }

    @DoNotInline
    public static PathInterpolator b(float f12, float f13, float f14, float f15) {
        return new PathInterpolator(f12, f13, f14, f15);
    }

    @DoNotInline
    public static PathInterpolator c(Path path) {
        return new PathInterpolator(path);
    }
}
