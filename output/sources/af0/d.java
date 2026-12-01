package af0;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.annotation.IntRange;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f524a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static int[] f525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static int[] f526c;

    @JvmStatic
    @NotNull
    public static final synchronized c b(@NotNull Bitmap bitmap, @IntRange(from = 0, to = 255) int i12) throws Throwable {
        Class<d> cls;
        int i13;
        int i14;
        Class<d> cls2 = d.class;
        synchronized (cls2) {
            try {
                try {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-461010561")) {
                        return (c) iSurgeon.surgeon$dispatch("-461010561", new Object[]{bitmap, Integer.valueOf(i12)});
                    }
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    d dVar = f524a;
                    int[] iArrA = dVar.a(width, height, true);
                    int[] iArrA2 = dVar.a(width, height, false);
                    bitmap.getPixels(iArrA, 0, width, 0, 0, width, height);
                    int i15 = width * height;
                    if (i15 > 0) {
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            int i18 = i16 + 1;
                            int i19 = iArrA[i16];
                            int iRed = Color.red(i19);
                            int iGreen = Color.green(i19);
                            int iBlue = Color.blue(i19);
                            int iAlpha = Color.alpha(i19);
                            cls = cls2;
                            if ((((double) iBlue) * 0.11d) + (((double) iGreen) * 0.59d) + (((double) iRed) * 0.3d) >= i12) {
                                i17++;
                                i14 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
                            } else {
                                i14 = 0;
                            }
                            iArrA2[i16] = Color.argb(iAlpha, i14, i14, i14);
                            if (i18 >= i15) {
                                break;
                            }
                            i16 = i18;
                            cls2 = cls;
                        }
                        i13 = i17;
                    } else {
                        cls = cls2;
                        i13 = 0;
                    }
                    bitmapCreateBitmap.setPixels(iArrA2, 0, width, 0, 0, width, height);
                    c cVar = new c(bitmapCreateBitmap, i13 / i15);
                    return cVar;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final synchronized int[] a(int i12, int i13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127380573")) {
            return (int[]) iSurgeon.surgeon$dispatch("2127380573", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z12)});
        }
        int[] iArr = z12 ? f525b : f526c;
        if (iArr == null) {
            int[] iArr2 = new int[i12 * i13];
            if (z12) {
                f525b = iArr2;
            } else {
                f526c = iArr2;
            }
            return iArr2;
        }
        int i14 = i13 * i12;
        if (iArr.length == i14) {
            return iArr;
        }
        int[] iArr3 = new int[i14];
        if (z12) {
            f525b = iArr3;
        } else {
            f526c = iArr3;
        }
        return iArr3;
    }
}
