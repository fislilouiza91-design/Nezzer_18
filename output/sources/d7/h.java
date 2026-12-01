package d7;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.model.KeyPath;
import java.util.List;
import y6.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f50967a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f12, float f13, float f14) {
        return Math.max(f13, Math.min(f14, f12));
    }

    public static int c(float f12, float f13) {
        int i12 = (int) f12;
        int i13 = (int) f13;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (!((i12 ^ i13) >= 0) && i15 != 0) {
            i14--;
        }
        return i12 - (i13 * i14);
    }

    public static float d(float f12, float f13, @FloatRange(from = 0.0d, to = 1.0d) float f14) {
        return androidx.appcompat.graphics.drawable.a.a(f13, f12, f14, f12);
    }

    public static void e(KeyPath keyPath, int i12, List<KeyPath> list, KeyPath keyPath2, k kVar) {
        if (keyPath.fullyResolvesTo(kVar.getName(), i12)) {
            list.add(keyPath2.addKey(kVar.getName()).resolve(kVar));
        }
    }
}
