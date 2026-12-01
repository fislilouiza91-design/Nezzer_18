package f6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(RectF rectF, Path path, int i12, int i13, int i14, int i15, boolean z12, boolean z13, boolean z14, boolean z15, @IntRange(from = 0, to = 7) int i16, @IntRange(from = 0, to = 7) int i17) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146934665")) {
            iSurgeon.surgeon$dispatch("1146934665", new Object[]{rectF, path, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14), Boolean.valueOf(z15), Integer.valueOf(i16), Integer.valueOf(i17)});
            return;
        }
        int i18 = (i17 + 1) % 8;
        int i19 = i16;
        do {
            switch (i19) {
                case 0:
                    int i22 = z14 ? i13 : 0;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1465189349")) {
                        iSurgeon2.surgeon$dispatch("1465189349", new Object[]{path, Integer.valueOf(i22), rectF, Boolean.valueOf(z13)});
                    } else if (!z13) {
                        path.moveTo(rectF.right - i22, rectF.top);
                    } else {
                        path.lineTo(rectF.right - i22, rectF.top);
                    }
                    break;
                case 1:
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1084001004")) {
                        iSurgeon3.surgeon$dispatch("-1084001004", new Object[]{path, Integer.valueOf(i13), rectF, Boolean.valueOf(z13), Boolean.valueOf(z14)});
                    } else if (i13 > 0 && z13 && z14) {
                        float f12 = rectF.right;
                        float f13 = i13 * 2;
                        float f14 = rectF.top;
                        path.arcTo(new RectF(f12 - f13, f14, f12, f13 + f14), -90.0f, 90.0f);
                    } else if (!z13) {
                        path.moveTo(rectF.right, rectF.top);
                    } else {
                        path.lineTo(rectF.right, rectF.top);
                    }
                    break;
                case 2:
                    int i23 = z15 ? i15 : 0;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-532557524")) {
                        iSurgeon4.surgeon$dispatch("-532557524", new Object[]{path, Integer.valueOf(i23), rectF, Boolean.valueOf(z14)});
                    } else if (!z14) {
                        path.moveTo(rectF.right, rectF.bottom - i23);
                    } else {
                        path.lineTo(rectF.right, rectF.bottom - i23);
                    }
                    break;
                case 3:
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "778393660")) {
                        iSurgeon5.surgeon$dispatch("778393660", new Object[]{path, Integer.valueOf(i15), rectF, Boolean.valueOf(z14), Boolean.valueOf(z15)});
                    } else if (i15 > 0 && z14 && z15) {
                        float f15 = rectF.right;
                        float f16 = i15 * 2;
                        float f17 = rectF.bottom;
                        path.arcTo(new RectF(f15 - f16, f17 - f16, f15, f17), 0.0f, 90.0f);
                    } else if (!z14) {
                        path.moveTo(rectF.right, rectF.bottom);
                    } else {
                        path.lineTo(rectF.right, rectF.bottom);
                    }
                    break;
                case 4:
                    int i24 = z12 ? i14 : 0;
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1064008561")) {
                        iSurgeon6.surgeon$dispatch("1064008561", new Object[]{path, Integer.valueOf(i24), rectF, Boolean.valueOf(z15)});
                    } else if (!z15) {
                        path.moveTo(rectF.left + i24, rectF.bottom);
                    } else {
                        path.lineTo(rectF.left + i24, rectF.bottom);
                    }
                    break;
                case 5:
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "1408608123")) {
                        iSurgeon7.surgeon$dispatch("1408608123", new Object[]{path, Integer.valueOf(i14), rectF, Boolean.valueOf(z15), Boolean.valueOf(z12)});
                    } else if (i14 > 0 && z15 && z12) {
                        float f18 = rectF.left;
                        float f19 = rectF.bottom;
                        float f22 = i14 * 2;
                        path.arcTo(new RectF(f18, f19 - f22, f22 + f18, f19), 90.0f, 90.0f);
                    } else if (!z15) {
                        path.moveTo(rectF.left, rectF.bottom);
                    } else {
                        path.lineTo(rectF.left, rectF.bottom);
                    }
                    break;
                case 6:
                    int i25 = z13 ? i12 : 0;
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "398626573")) {
                        iSurgeon8.surgeon$dispatch("398626573", new Object[]{path, Integer.valueOf(i25), rectF, Boolean.valueOf(z12)});
                    } else if (!z12) {
                        path.moveTo(rectF.left, rectF.top + i25);
                    } else {
                        path.lineTo(rectF.left, rectF.top + i25);
                    }
                    break;
                case 7:
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "-822311371")) {
                        iSurgeon9.surgeon$dispatch("-822311371", new Object[]{path, Integer.valueOf(i12), rectF, Boolean.valueOf(z12), Boolean.valueOf(z13)});
                    } else if (i12 > 0 && z12 && z13) {
                        float f23 = rectF.left;
                        float f24 = rectF.top;
                        float f25 = i12 * 2;
                        path.arcTo(new RectF(f23, f24, f23 + f25, f25 + f24), -180.0f, 90.0f);
                    } else if (!z12) {
                        path.moveTo(rectF.left, rectF.top);
                    } else {
                        path.lineTo(rectF.left, rectF.top);
                    }
                    break;
            }
            i19 = (i19 + 1) % 8;
        } while (i19 != i18);
    }

    public static void b(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull RectF rectF, @Nullable int[] iArr, @Nullable int[] iArr2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513939816")) {
            iSurgeon.surgeon$dispatch("-1513939816", new Object[]{canvas, paint, rectF, iArr, iArr2});
            return;
        }
        boolean z12 = i(iArr2) > 0;
        boolean z13 = k(iArr2) > 0;
        boolean z14 = j(iArr2) > 0;
        boolean z15 = g(iArr2) > 0;
        ISurgeon iSurgeon2 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon2, "1775678224") ? ((Integer) iSurgeon2.surgeon$dispatch("1775678224", new Object[]{iArr})).intValue() : h(iArr, 0);
        ISurgeon iSurgeon3 = $surgeonFlag;
        int iIntValue2 = InstrumentAPI.support(iSurgeon3, "-136959833") ? ((Integer) iSurgeon3.surgeon$dispatch("-136959833", new Object[]{iArr})).intValue() : h(iArr, 1);
        ISurgeon iSurgeon4 = $surgeonFlag;
        int iIntValue3 = InstrumentAPI.support(iSurgeon4, "133213710") ? ((Integer) iSurgeon4.surgeon$dispatch("133213710", new Object[]{iArr})).intValue() : h(iArr, 2);
        ISurgeon iSurgeon5 = $surgeonFlag;
        int iIntValue4 = InstrumentAPI.support(iSurgeon5, "2063973655") ? ((Integer) iSurgeon5.surgeon$dispatch("2063973655", new Object[]{iArr})).intValue() : h(iArr, 3);
        Path path = new Path();
        if (z12 || z13 || z14 || z15) {
            if (z12) {
                int i12 = iIntValue3;
                int i13 = iIntValue;
                int i14 = iIntValue2;
                if (!z13) {
                    path.moveTo(rectF.right, rectF.top);
                    a(rectF, path, i13, i14, i12, iIntValue4, true, false, z14, z15, 2, 6);
                } else if (!z14) {
                    path.moveTo(rectF.right, rectF.bottom);
                    a(rectF, path, i13, i14, i12, iIntValue4, true, true, false, z15, 4, 0);
                } else if (z15) {
                    path.moveTo(rectF.left, rectF.top + i13);
                    a(rectF, path, i13, i14, i12, iIntValue4, true, true, true, true, 7, 6);
                    path.close();
                } else {
                    path.moveTo(rectF.left, rectF.bottom);
                    a(rectF, path, i13, i14, i12, iIntValue4, true, true, true, false, 6, 2);
                }
            } else {
                path.moveTo(rectF.left, rectF.top);
                a(rectF, path, iIntValue, iIntValue2, iIntValue3, iIntValue4, false, z13, z14, z15, 0, 4);
            }
            canvas.drawPath(path, paint);
        }
    }

    public static void c(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull RectF rectF, @Nullable int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321044312")) {
            iSurgeon.surgeon$dispatch("1321044312", new Object[]{canvas, paint, rectF, iArr});
            return;
        }
        Paint.Style style = paint.getStyle();
        paint.setStyle(Paint.Style.FILL);
        b(canvas, paint, rectF, iArr, new int[]{1, 1, 1, 1});
        paint.setStyle(style);
    }

    public static void d(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull RectF rectF, @Nullable int[] iArr, @Nullable int[] iArr2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888913308")) {
            iSurgeon.surgeon$dispatch("-1888913308", new Object[]{canvas, paint, rectF, iArr, iArr2});
            return;
        }
        Paint.Style style = paint.getStyle();
        paint.setStyle(Paint.Style.STROKE);
        b(canvas, paint, rectF, iArr, iArr2);
        paint.setStyle(style);
    }

    public static int e(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546330517")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1546330517", new Object[]{iArr})).intValue();
        }
        if (iArr == null) {
            return 0;
        }
        for (int i12 : iArr) {
            if (i12 != 0) {
                return i12;
            }
        }
        return 0;
    }

    public static int f(int[] iArr, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691575938")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-691575938", new Object[]{iArr, Integer.valueOf(i12)})).intValue();
        }
        if (iArr != null && i12 >= 0 && i12 <= iArr.length - 1) {
            return iArr[i12];
        }
        return 0;
    }

    public static int g(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "984651638") ? ((Integer) iSurgeon.surgeon$dispatch("984651638", new Object[]{iArr})).intValue() : f(iArr, 3);
    }

    public static int h(int[] iArr, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936452023")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1936452023", new Object[]{iArr, Integer.valueOf(i12)})).intValue();
        }
        if (iArr != null && i12 >= 0 && i12 <= iArr.length - 1) {
            return iArr[i12];
        }
        return 0;
    }

    public static int i(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "850806034") ? ((Integer) iSurgeon.surgeon$dispatch("850806034", new Object[]{iArr})).intValue() : f(iArr, 0);
    }

    public static int j(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1928978903") ? ((Integer) iSurgeon.surgeon$dispatch("-1928978903", new Object[]{iArr})).intValue() : f(iArr, 2);
    }

    public static int k(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1696183202") ? ((Integer) iSurgeon.surgeon$dispatch("1696183202", new Object[]{iArr})).intValue() : f(iArr, 1);
    }
}
