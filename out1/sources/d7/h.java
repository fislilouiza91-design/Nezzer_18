package d7;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.model.KeyPath;
import java.util.List;
import y6.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f12837a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int c(float f10, float f11) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        if (!((i10 ^ i11) >= 0) && i13 != 0) {
            i12--;
        }
        return i10 - (i11 * i12);
    }

    public static float d(float f10, float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12) {
        return androidx.appcompat.graphics.drawable.a.a(f11, f10, f12, f10);
    }

    public static void e(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2, k kVar) {
        if (keyPath.fullyResolvesTo(kVar.getName(), i10)) {
            list.add(keyPath2.addKey(kVar.getName()).resolve(kVar));
        }
    }
}
