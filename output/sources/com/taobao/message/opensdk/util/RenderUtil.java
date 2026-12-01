package com.taobao.message.opensdk.util;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RenderUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int SCALE = 8;

    public static Bitmap fastBlur(Bitmap bitmap, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87903131")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-87903131", new Object[]{bitmap, Float.valueOf(f12)});
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 8, bitmap.getHeight() / 8, false);
        int i12 = (int) f12;
        if (i12 < 1) {
            return null;
        }
        int width = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        int i13 = width * height;
        int[] iArr = new int[i13];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i14 = width - 1;
        int i15 = height - 1;
        int i16 = i12 + i12;
        int i17 = i16 + 1;
        int[] iArr2 = new int[i13];
        int[] iArr3 = new int[i13];
        int[] iArr4 = new int[i13];
        int[] iArr5 = new int[Math.max(width, height)];
        int i18 = (i16 + 2) >> 1;
        int i19 = i18 * i18;
        int i22 = i19 * 256;
        int[] iArr6 = new int[i22];
        for (int i23 = 0; i23 < i22; i23++) {
            iArr6[i23] = i23 / i19;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i17, 3);
        int i24 = i12 + 1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i25 < height) {
            int i28 = i25;
            int i29 = -i12;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            int i38 = 0;
            int i39 = 0;
            int i42 = 0;
            while (i29 <= i12) {
                int[] iArr8 = iArr5;
                Bitmap bitmap2 = bitmapCreateScaledBitmap;
                int i43 = iArr[Math.min(i14, Math.max(i29, 0)) + i26];
                int[] iArr9 = iArr7[i29 + i12];
                iArr9[0] = (i43 & 16711680) >> 16;
                iArr9[1] = (i43 & 65280) >> 8;
                iArr9[2] = i43 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                int iAbs = i24 - Math.abs(i29);
                int i44 = iArr9[0];
                i32 = (i44 * iAbs) + i32;
                int i45 = iArr9[1];
                i33 = (i45 * iAbs) + i33;
                int i46 = iArr9[2];
                i34 = (iAbs * i46) + i34;
                if (i29 > 0) {
                    i38 += i44;
                    i39 += i45;
                    i42 += i46;
                } else {
                    i35 += i44;
                    i36 += i45;
                    i37 += i46;
                }
                i29++;
                iArr5 = iArr8;
                bitmapCreateScaledBitmap = bitmap2;
            }
            int[] iArr10 = iArr5;
            Bitmap bitmap3 = bitmapCreateScaledBitmap;
            int i47 = i32;
            int i48 = i33;
            int i49 = 0;
            int i51 = i12;
            int[] iArr11 = iArr;
            int i52 = i34;
            while (true) {
                if (i49 >= width) {
                    i22 = i22;
                    break;
                }
                if (i47 >= i22) {
                    i47 = i22 - 1;
                }
                if (i48 >= i22) {
                    i48 = i22 - 1;
                }
                if (i52 >= i22) {
                    i52 = i22 - 1;
                }
                iArr2[i26] = iArr6[i47];
                iArr3[i26] = iArr6[i48];
                iArr4[i26] = iArr6[i52];
                int i53 = i47 - i35;
                int i54 = i48 - i36;
                int i55 = i52 - i37;
                int[] iArr12 = iArr7[((i51 - i12) + i17) % i17];
                int i56 = i35 - iArr12[0];
                int i57 = i36 - iArr12[1];
                int i58 = i37 - iArr12[2];
                if (i28 == 0) {
                    iArr10[i49] = Math.min(i49 + i12 + 1, i14);
                }
                int i59 = iArr11[i27 + iArr10[i49]];
                int i60 = (i59 & 16711680) >> 16;
                iArr12[0] = i60;
                int i62 = (i59 & 65280) >> 8;
                iArr12[1] = i62;
                int i63 = i59 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                iArr12[2] = i63;
                int i64 = i38 + i60;
                int i65 = i39 + i62;
                int i66 = i42 + i63;
                i47 = i53 + i64;
                i48 = i54 + i65;
                i52 = i55 + i66;
                i51 = (i51 + 1) % i17;
                int[] iArr13 = iArr7[i51 % i17];
                int i67 = iArr13[0];
                i35 = i56 + i67;
                int i68 = iArr13[1];
                i36 = i57 + i68;
                int i69 = iArr13[2];
                i37 = i58 + i69;
                i38 = i64 - i67;
                i39 = i65 - i68;
                i42 = i66 - i69;
                int i72 = i26 + 1;
                if (i72 >= i13) {
                    i26 = i72;
                    break;
                }
                i49++;
                i26 = i72;
                i22 = i22;
            }
            i27 += width;
            i25 = i28 + 1;
            iArr = iArr11;
            iArr5 = iArr10;
            bitmapCreateScaledBitmap = bitmap3;
            i22 = i22;
        }
        int[] iArr14 = iArr5;
        Bitmap bitmap4 = bitmapCreateScaledBitmap;
        int[] iArr15 = iArr;
        int i73 = 0;
        while (i73 < width) {
            int i74 = -i12;
            int i75 = i74 * width;
            int i76 = 0;
            int i77 = 0;
            int i78 = 0;
            int i79 = 0;
            int i81 = 0;
            int i82 = 0;
            int i83 = 0;
            int i84 = 0;
            int i85 = 0;
            while (i74 <= i12) {
                int i86 = i12;
                int iMax = Math.max(0, i75) + i73;
                int[] iArr16 = iArr7[i74 + i86];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr4[iMax];
                int iAbs2 = i24 - Math.abs(i74);
                i76 = (iArr2[iMax] * iAbs2) + i76;
                i77 = (iArr3[iMax] * iAbs2) + i77;
                i78 = (iArr4[iMax] * iAbs2) + i78;
                if (i74 > 0) {
                    i83 += iArr16[0];
                    i84 += iArr16[1];
                    i85 += iArr16[2];
                } else {
                    i79 += iArr16[0];
                    i81 += iArr16[1];
                    i82 += iArr16[2];
                }
                if (i74 < i15) {
                    i75 += width;
                }
                i74++;
                i12 = i86;
            }
            int i87 = i12;
            int i88 = i73;
            int i89 = i87;
            int i91 = 0;
            while (i91 < height) {
                iArr15[i88] = (iArr15[i88] & (-16777216)) | (iArr6[i76] << 16) | (iArr6[i77] << 8) | iArr6[i78];
                int i92 = i76 - i79;
                int i93 = i77 - i81;
                int i94 = i78 - i82;
                int[] iArr17 = iArr7[((i89 - i87) + i17) % i17];
                int i95 = i79 - iArr17[0];
                int i96 = i81 - iArr17[1];
                int i97 = i82 - iArr17[2];
                int i98 = i91;
                if (i73 == 0) {
                    iArr14[i98] = Math.min(i98 + i24, i15) * width;
                }
                int i99 = iArr14[i98] + i73;
                int i100 = iArr2[i99];
                iArr17[0] = i100;
                int i101 = iArr3[i99];
                iArr17[1] = i101;
                int i102 = iArr4[i99];
                iArr17[2] = i102;
                int i103 = i83 + i100;
                int i104 = i84 + i101;
                int i105 = i85 + i102;
                i76 = i92 + i103;
                i77 = i93 + i104;
                i78 = i94 + i105;
                i89 = (i89 + 1) % i17;
                int[] iArr18 = iArr7[i89];
                int i106 = iArr18[0];
                i79 = i95 + i106;
                int i107 = iArr18[1];
                i81 = i96 + i107;
                int i108 = iArr18[2];
                i82 = i97 + i108;
                i83 = i103 - i106;
                i84 = i104 - i107;
                i85 = i105 - i108;
                i88 += width;
                i91 = i98 + 1;
            }
            i73++;
            i12 = i87;
        }
        bitmap4.setPixels(iArr15, 0, width, 0, 0, width, height);
        return bitmap4;
    }
}
