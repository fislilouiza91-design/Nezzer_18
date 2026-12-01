package o1;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<double[]> f63592a = new ThreadLocal<>();

    @ColorInt
    public static int a(@FloatRange(from = 0.0d, to = 95.047d) double d12, @FloatRange(from = 0.0d, to = 100.0d) double d13, @FloatRange(from = 0.0d, to = 108.883d) double d14) {
        double d15 = (((-0.4986d) * d14) + (((-1.5372d) * d13) + (3.2406d * d12))) / 100.0d;
        double d16 = ((0.0415d * d14) + ((1.8758d * d13) + ((-0.9689d) * d12))) / 100.0d;
        double d17 = ((1.057d * d14) + (((-0.204d) * d13) + (0.0557d * d12))) / 100.0d;
        double dPow = d15 > 0.0031308d ? (Math.pow(d15, 0.4166666666666667d) * 1.055d) - 0.055d : d15 * 12.92d;
        double dPow2 = d16 > 0.0031308d ? (Math.pow(d16, 0.4166666666666667d) * 1.055d) - 0.055d : d16 * 12.92d;
        double dPow3 = d17 > 0.0031308d ? (Math.pow(d17, 0.4166666666666667d) * 1.055d) - 0.055d : 12.92d * d17;
        int iRound = (int) Math.round(dPow * 255.0d);
        int iMin = iRound < 0 ? 0 : Math.min(iRound, CommonSearchBar.STROKE_ALPHA_OPAQUE);
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        int iMin2 = iRound2 < 0 ? 0 : Math.min(iRound2, CommonSearchBar.STROKE_ALPHA_OPAQUE);
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        return Color.rgb(iMin, iMin2, iRound3 >= 0 ? Math.min(iRound3, CommonSearchBar.STROKE_ALPHA_OPAQUE) : 0);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public static double b(@ColorInt int i12) {
        ThreadLocal<double[]> threadLocal = f63592a;
        double[] dArr = threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i12);
        int iGreen = Color.green(i12);
        int iBlue = Color.blue(i12);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d12 = ((double) iRed) / 255.0d;
        double dPow = d12 < 0.04045d ? d12 / 12.92d : Math.pow((d12 + 0.055d) / 1.055d, 2.4d);
        double d13 = ((double) iGreen) / 255.0d;
        double dPow2 = d13 < 0.04045d ? d13 / 12.92d : Math.pow((d13 + 0.055d) / 1.055d, 2.4d);
        double d14 = ((double) iBlue) / 255.0d;
        double dPow3 = d14 < 0.04045d ? d14 / 12.92d : Math.pow((d14 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d15 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d15;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d15 / 100.0d;
    }

    public static int c(@ColorInt int i12, @ColorInt int i13) {
        int iAlpha = Color.alpha(i13);
        int iAlpha2 = Color.alpha(i12);
        int i14 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / CommonSearchBar.STROKE_ALPHA_OPAQUE);
        return Color.argb(i14, d(Color.red(i12), iAlpha2, Color.red(i13), iAlpha, i14), d(Color.green(i12), iAlpha2, Color.green(i13), iAlpha, i14), d(Color.blue(i12), iAlpha2, Color.blue(i13), iAlpha, i14));
    }

    public static int d(int i12, int i13, int i14, int i15, int i16) {
        if (i16 == 0) {
            return 0;
        }
        return (((255 - i13) * (i14 * i15)) + ((i12 * CommonSearchBar.STROKE_ALPHA_OPAQUE) * i13)) / (i16 * CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    @ColorInt
    public static int e(@ColorInt int i12, @IntRange(from = 0, to = 255) int i13) {
        if (i13 < 0 || i13 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i12 & AHEWidgetNode.MEASURED_SIZE_MASK) | (i13 << 24);
    }
}
