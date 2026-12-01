package com.aliexpress.android.aeflash.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f17639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double[] f17640b;

    static {
        d dVar = new d();
        f17639a = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414047846")) {
            iSurgeon.surgeon$dispatch("1414047846", new Object[]{dVar});
            return;
        }
        f17640b = new double[32];
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            double[] dArr = f17640b;
            if (dArr == null) {
                kotlin.jvm.internal.i.o("c");
                throw null;
            }
            dArr[i12] = 1.0d;
            if (i13 >= 32) {
                double[] dArr2 = f17640b;
                if (dArr2 != null) {
                    dArr2[0] = ((double) 1) / Math.sqrt(2.0d);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("c");
                    throw null;
                }
            }
            i12 = i13;
        }
    }

    @NotNull
    public final String a(@NotNull Bitmap bitmap) {
        Bitmap bitmapCreateScaledBitmap;
        Bitmap blackAndWhiteBitmap;
        char c12;
        char c13;
        double[][] dArr;
        long j12;
        int pixel;
        int i12 = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897617075")) {
            return (String) iSurgeon.surgeon$dispatch("1897617075", new Object[]{this, bitmap});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        int i13 = 32;
        if (InstrumentAPI.support(iSurgeon2, "-1064304596")) {
            bitmapCreateScaledBitmap = (Bitmap) iSurgeon2.surgeon$dispatch("-1064304596", new Object[]{this, bitmap, 32, 32});
        } else {
            try {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 32, 32, false);
            } catch (NullPointerException e12) {
                e12.printStackTrace();
                bitmapCreateScaledBitmap = null;
            }
        }
        String strL = "";
        if (bitmapCreateScaledBitmap == null) {
            return "";
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1699627139")) {
            blackAndWhiteBitmap = (Bitmap) iSurgeon3.surgeon$dispatch("-1699627139", new Object[]{this, bitmapCreateScaledBitmap});
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
            blackAndWhiteBitmap = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, true);
            Paint paint = new Paint();
            paint.setColorFilter(colorMatrixColorFilter);
            new Canvas(blackAndWhiteBitmap).drawBitmap(blackAndWhiteBitmap, 0.0f, 0.0f, paint);
            kotlin.jvm.internal.i.e(blackAndWhiteBitmap, "blackAndWhiteBitmap");
        }
        double[][] dArr2 = new double[32][];
        for (int i14 = 0; i14 < 32; i14++) {
            dArr2[i14] = new double[32];
        }
        int width = blackAndWhiteBitmap.getWidth();
        if (width > 0) {
            int i15 = 0;
            while (true) {
                int i16 = i15 + 1;
                int height = blackAndWhiteBitmap.getHeight();
                if (height > 0) {
                    int i17 = 0;
                    while (true) {
                        int i18 = i17 + 1;
                        double[] dArr3 = dArr2[i15];
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        c12 = 0;
                        if (InstrumentAPI.support(iSurgeon4, "1034318907")) {
                            Integer numValueOf = Integer.valueOf(i15);
                            Integer numValueOf2 = Integer.valueOf(i17);
                            c13 = 1;
                            Object[] objArr = new Object[i12];
                            objArr[0] = this;
                            objArr[1] = blackAndWhiteBitmap;
                            objArr[2] = numValueOf;
                            objArr[3] = numValueOf2;
                            pixel = ((Integer) iSurgeon4.surgeon$dispatch("1034318907", objArr)).intValue();
                        } else {
                            c13 = 1;
                            pixel = blackAndWhiteBitmap.getPixel(i15, i17) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                        }
                        dArr3[i17] = pixel;
                        if (i18 >= height) {
                            break;
                        }
                        i17 = i18;
                        i12 = 4;
                    }
                } else {
                    c12 = 0;
                    c13 = 1;
                }
                if (i16 >= width) {
                    break;
                }
                i15 = i16;
                i12 = 4;
            }
        } else {
            c12 = 0;
            c13 = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1686758911")) {
            Object[] objArr2 = new Object[2];
            objArr2[c12] = this;
            objArr2[c13] = dArr2;
            dArr = (double[][]) iSurgeon5.surgeon$dispatch("1686758911", objArr2);
            j12 = jCurrentTimeMillis;
        } else {
            dArr = new double[32][];
            for (int i19 = 0; i19 < 32; i19++) {
                dArr[i19] = new double[32];
            }
            int i22 = 0;
            while (true) {
                int i23 = i22 + 1;
                int i24 = 0;
                while (true) {
                    int i25 = i24 + 1;
                    int i26 = 0;
                    double dCos = 0.0d;
                    while (true) {
                        int i27 = i26 + 1;
                        int i28 = 0;
                        while (true) {
                            int i29 = i28 + 1;
                            j12 = jCurrentTimeMillis;
                            double d12 = ((double) i13) * 2.0d;
                            dCos += Math.cos(((double) i24) * (((double) ((i28 * 2) + 1)) / d12) * 3.141592653589793d) * Math.cos((((double) ((i26 * 2) + 1)) / d12) * ((double) i22) * 3.141592653589793d) * dArr2[i26][i28];
                            if (i29 >= 32) {
                                break;
                            }
                            i28 = i29;
                            jCurrentTimeMillis = j12;
                            i13 = 32;
                        }
                        if (i27 >= 32) {
                            break;
                        }
                        i26 = i27;
                        jCurrentTimeMillis = j12;
                        i13 = 32;
                    }
                    double[] dArr4 = f17640b;
                    if (dArr4 == null) {
                        kotlin.jvm.internal.i.o("c");
                        throw null;
                    }
                    dArr[i22][i24] = ((dArr4[i22] * dArr4[i24]) / 4.0d) * dCos;
                    if (i25 >= 32) {
                        break;
                    }
                    i24 = i25;
                    jCurrentTimeMillis = j12;
                    i13 = 32;
                }
                if (i23 >= 32) {
                    break;
                }
                i22 = i23;
                jCurrentTimeMillis = j12;
                i13 = 32;
            }
        }
        double[][] dArr5 = dArr;
        String.valueOf(System.currentTimeMillis() - j12);
        int i32 = 0;
        double d13 = 0.0d;
        while (true) {
            int i33 = i32 + 1;
            int i34 = 0;
            while (true) {
                int i35 = i34 + 1;
                d13 += dArr5[i32][i34];
                if (i35 >= 8) {
                    break;
                }
                i34 = i35;
            }
            if (i33 >= 8) {
                break;
            }
            i32 = i33;
        }
        double d14 = (d13 - dArr5[c12][c12]) / ((double) 63);
        int i36 = 0;
        while (true) {
            int i37 = i36 + 1;
            int i38 = 0;
            while (true) {
                int i39 = i38 + 1;
                if (i36 != 0 && i38 != 0) {
                    strL = kotlin.jvm.internal.i.l(dArr5[i36][i38] > d14 ? "1" : "0", strL);
                }
                if (i39 >= 8) {
                    break;
                }
                i38 = i39;
            }
            if (i37 >= 8) {
                kotlin.jvm.internal.i.l(strL, "HASH result: ");
                return strL;
            }
            i36 = i37;
        }
    }

    public final int b(@Nullable String str, @Nullable String str2) {
        int i12 = 0;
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
        int i13 = 0;
        while (true) {
            int i14 = i12 + 1;
            if (str.charAt(i12) != str2.charAt(i12)) {
                i13++;
            }
            if (i14 > length) {
                return i13;
            }
            i12 = i14;
        }
    }
}
