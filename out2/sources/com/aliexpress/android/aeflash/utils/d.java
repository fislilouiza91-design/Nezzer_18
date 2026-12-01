package com.aliexpress.android.aeflash.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a;
    public static final double[] b;

    static {
        d dVar = new d();
        a = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414047846")) {
            iSurgeon.surgeon$dispatch("1414047846", new Object[]{dVar});
            return;
        }
        b = new double[32];
        int i = 1;
        while (true) {
            int i2 = i + 1;
            double[] dArr = b;
            if (dArr == null) {
                kotlin.jvm.internal.i.o("c");
                throw null;
            }
            dArr[i] = 1.0d;
            if (i2 >= 32) {
                double[] dArr2 = b;
                if (dArr2 != null) {
                    dArr2[0] = ((double) 1) / Math.sqrt(2.0d);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("c");
                    throw null;
                }
            }
            i = i2;
        }
    }

    @NotNull
    public final String a(@NotNull Bitmap bitmap) {
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmapCopy;
        char c;
        char c2;
        double[][] dArr;
        long j;
        int pixel;
        int i = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897617075")) {
            return (String) iSurgeon.surgeon$dispatch("1897617075", new Object[]{this, bitmap});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        int i2 = 32;
        if (InstrumentAPI.support(iSurgeon2, "-1064304596")) {
            bitmapCreateScaledBitmap = (Bitmap) iSurgeon2.surgeon$dispatch("-1064304596", new Object[]{this, bitmap, 32, 32});
        } else {
            try {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 32, 32, false);
            } catch (NullPointerException e) {
                e.printStackTrace();
                bitmapCreateScaledBitmap = null;
            }
        }
        String strL = InitSecurityBridge.BLANK_STRING;
        if (bitmapCreateScaledBitmap == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1699627139")) {
            bitmapCopy = (Bitmap) iSurgeon3.surgeon$dispatch("-1699627139", new Object[]{this, bitmapCreateScaledBitmap});
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
            bitmapCopy = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, true);
            Paint paint = new Paint();
            paint.setColorFilter(colorMatrixColorFilter);
            new Canvas(bitmapCopy).drawBitmap(bitmapCopy, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, paint);
            kotlin.jvm.internal.i.e(bitmapCopy, "blackAndWhiteBitmap");
        }
        double[][] dArr2 = new double[32][];
        for (int i3 = 0; i3 < 32; i3++) {
            dArr2[i3] = new double[32];
        }
        int width = bitmapCopy.getWidth();
        if (width > 0) {
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                int height = bitmapCopy.getHeight();
                if (height > 0) {
                    int i6 = 0;
                    while (true) {
                        int i7 = i6 + 1;
                        double[] dArr3 = dArr2[i4];
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        c = 0;
                        if (InstrumentAPI.support(iSurgeon4, "1034318907")) {
                            Integer numValueOf = Integer.valueOf(i4);
                            Integer numValueOf2 = Integer.valueOf(i6);
                            c2 = 1;
                            Object[] objArr = new Object[i];
                            objArr[0] = this;
                            objArr[1] = bitmapCopy;
                            objArr[2] = numValueOf;
                            objArr[3] = numValueOf2;
                            pixel = ((Integer) iSurgeon4.surgeon$dispatch("1034318907", objArr)).intValue();
                        } else {
                            c2 = 1;
                            pixel = bitmapCopy.getPixel(i4, i6) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        }
                        dArr3[i6] = pixel;
                        if (i7 >= height) {
                            break;
                        }
                        i6 = i7;
                        i = 4;
                    }
                } else {
                    c = 0;
                    c2 = 1;
                }
                if (i5 >= width) {
                    break;
                }
                i4 = i5;
                i = 4;
            }
        } else {
            c = 0;
            c2 = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1686758911")) {
            Object[] objArr2 = new Object[2];
            objArr2[c] = this;
            objArr2[c2] = dArr2;
            dArr = (double[][]) iSurgeon5.surgeon$dispatch("1686758911", objArr2);
            j = jCurrentTimeMillis;
        } else {
            dArr = new double[32][];
            for (int i8 = 0; i8 < 32; i8++) {
                dArr[i8] = new double[32];
            }
            int i9 = 0;
            while (true) {
                int i11 = i9 + 1;
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    int i14 = 0;
                    double dCos = 0.0d;
                    while (true) {
                        int i15 = i14 + 1;
                        int i16 = 0;
                        while (true) {
                            int i17 = i16 + 1;
                            j = jCurrentTimeMillis;
                            double d = ((double) i2) * 2.0d;
                            dCos += Math.cos(((double) i12) * (((double) ((i16 * 2) + 1)) / d) * 3.141592653589793d) * Math.cos((((double) ((i14 * 2) + 1)) / d) * ((double) i9) * 3.141592653589793d) * dArr2[i14][i16];
                            if (i17 >= 32) {
                                break;
                            }
                            i16 = i17;
                            jCurrentTimeMillis = j;
                            i2 = 32;
                        }
                        if (i15 >= 32) {
                            break;
                        }
                        i14 = i15;
                        jCurrentTimeMillis = j;
                        i2 = 32;
                    }
                    double[] dArr4 = b;
                    if (dArr4 == null) {
                        kotlin.jvm.internal.i.o("c");
                        throw null;
                    }
                    dArr[i9][i12] = ((dArr4[i9] * dArr4[i12]) / 4.0d) * dCos;
                    if (i13 >= 32) {
                        break;
                    }
                    i12 = i13;
                    jCurrentTimeMillis = j;
                    i2 = 32;
                }
                if (i11 >= 32) {
                    break;
                }
                i9 = i11;
                jCurrentTimeMillis = j;
                i2 = 32;
            }
        }
        double[][] dArr5 = dArr;
        String.valueOf(System.currentTimeMillis() - j);
        int i18 = 0;
        double d2 = 0.0d;
        while (true) {
            int i19 = i18 + 1;
            int i21 = 0;
            while (true) {
                int i22 = i21 + 1;
                d2 += dArr5[i18][i21];
                if (i22 >= 8) {
                    break;
                }
                i21 = i22;
            }
            if (i19 >= 8) {
                break;
            }
            i18 = i19;
        }
        double d3 = (d2 - dArr5[c][c]) / ((double) 63);
        int i23 = 0;
        while (true) {
            int i24 = i23 + 1;
            int i25 = 0;
            while (true) {
                int i26 = i25 + 1;
                if (i23 != 0 && i25 != 0) {
                    strL = kotlin.jvm.internal.i.l(dArr5[i23][i25] > d3 ? "1" : "0", strL);
                }
                if (i26 >= 8) {
                    break;
                }
                i25 = i26;
            }
            if (i24 >= 8) {
                kotlin.jvm.internal.i.l(strL, "HASH result: ");
                return strL;
            }
            i23 = i24;
        }
    }

    public final int b(@Nullable String str, @Nullable String str2) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444888230")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1444888230", new Object[]{this, str, str2})).intValue();
        }
        if (str == null || str2 == null || str.length() != str2.length() || str.length() <= 0 || str2.length() <= 0) {
            return -1;
        }
        int length = str.length() - 1;
        if (length < 0) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (str.charAt(i) != str2.charAt(i)) {
                i2++;
            }
            if (i3 > length) {
                return i2;
            }
            i = i3;
        }
    }
}
