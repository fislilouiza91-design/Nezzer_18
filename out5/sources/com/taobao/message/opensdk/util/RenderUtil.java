package com.taobao.message.opensdk.util;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.UCExtension;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RenderUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int SCALE = 8;

    public static Bitmap fastBlur(Bitmap bitmap, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87903131")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-87903131", new Object[]{bitmap, Float.valueOf(f)});
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 8, bitmap.getHeight() / 8, false);
        int i = (int) f;
        if (i < 1) {
            return null;
        }
        int width = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = width - 1;
        int i4 = height - 1;
        int i5 = i + i;
        int i6 = i5 + 1;
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        int[] iArr4 = new int[i2];
        int[] iArr5 = new int[Math.max(width, height)];
        int i7 = (i5 + 2) >> 1;
        int i8 = i7 * i7;
        int i9 = i8 * 256;
        int[] iArr6 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr6[i10] = i10 / i8;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i6, 3);
        int i11 = i + 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < height) {
            int i15 = i12;
            int i16 = -i;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (i16 <= i) {
                int[] iArr8 = iArr5;
                Bitmap bitmap2 = bitmapCreateScaledBitmap;
                int i26 = iArr[Math.min(i3, Math.max(i16, 0)) + i13];
                int[] iArr9 = iArr7[i16 + i];
                iArr9[0] = (i26 & 16711680) >> 16;
                iArr9[1] = (i26 & 65280) >> 8;
                iArr9[2] = i26 & 255;
                int iAbs = i11 - Math.abs(i16);
                int i27 = iArr9[0];
                i17 = (i27 * iAbs) + i17;
                int i28 = iArr9[1];
                i18 = (i28 * iAbs) + i18;
                int i29 = iArr9[2];
                i19 = (iAbs * i29) + i19;
                if (i16 > 0) {
                    i23 += i27;
                    i24 += i28;
                    i25 += i29;
                } else {
                    i20 += i27;
                    i21 += i28;
                    i22 += i29;
                }
                i16++;
                iArr5 = iArr8;
                bitmapCreateScaledBitmap = bitmap2;
            }
            int[] iArr10 = iArr5;
            Bitmap bitmap3 = bitmapCreateScaledBitmap;
            int i30 = i17;
            int i31 = i18;
            int i32 = 0;
            int i33 = i;
            int[] iArr11 = iArr;
            int i34 = i19;
            while (true) {
                if (i32 >= width) {
                    i9 = i9;
                    break;
                }
                if (i30 >= i9) {
                    i30 = i9 - 1;
                }
                if (i31 >= i9) {
                    i31 = i9 - 1;
                }
                if (i34 >= i9) {
                    i34 = i9 - 1;
                }
                iArr2[i13] = iArr6[i30];
                iArr3[i13] = iArr6[i31];
                iArr4[i13] = iArr6[i34];
                int i35 = i30 - i20;
                int i36 = i31 - i21;
                int i37 = i34 - i22;
                int[] iArr12 = iArr7[((i33 - i) + i6) % i6];
                int i38 = i20 - iArr12[0];
                int i39 = i21 - iArr12[1];
                int i40 = i22 - iArr12[2];
                if (i15 == 0) {
                    iArr10[i32] = Math.min(i32 + i + 1, i3);
                }
                int i41 = iArr11[i14 + iArr10[i32]];
                int i42 = (i41 & 16711680) >> 16;
                iArr12[0] = i42;
                int i43 = (i41 & 65280) >> 8;
                iArr12[1] = i43;
                int i44 = i41 & 255;
                iArr12[2] = i44;
                int i45 = i23 + i42;
                int i46 = i24 + i43;
                int i47 = i25 + i44;
                i30 = i35 + i45;
                i31 = i36 + i46;
                i34 = i37 + i47;
                i33 = (i33 + 1) % i6;
                int[] iArr13 = iArr7[i33 % i6];
                int i48 = iArr13[0];
                i20 = i38 + i48;
                int i49 = iArr13[1];
                i21 = i39 + i49;
                int i50 = iArr13[2];
                i22 = i40 + i50;
                i23 = i45 - i48;
                i24 = i46 - i49;
                i25 = i47 - i50;
                int i51 = i13 + 1;
                if (i51 >= i2) {
                    i13 = i51;
                    break;
                }
                i32++;
                i13 = i51;
                i9 = i9;
            }
            i14 += width;
            i12 = i15 + 1;
            iArr = iArr11;
            iArr5 = iArr10;
            bitmapCreateScaledBitmap = bitmap3;
            i9 = i9;
        }
        int[] iArr14 = iArr5;
        Bitmap bitmap4 = bitmapCreateScaledBitmap;
        int[] iArr15 = iArr;
        int i52 = 0;
        while (i52 < width) {
            int i53 = -i;
            int i54 = i53 * width;
            int i55 = 0;
            int i56 = 0;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = 0;
            while (i53 <= i) {
                int i64 = i;
                int iMax = Math.max(0, i54) + i52;
                int[] iArr16 = iArr7[i53 + i64];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr4[iMax];
                int iAbs2 = i11 - Math.abs(i53);
                i55 = (iArr2[iMax] * iAbs2) + i55;
                i56 = (iArr3[iMax] * iAbs2) + i56;
                i57 = (iArr4[iMax] * iAbs2) + i57;
                if (i53 > 0) {
                    i61 += iArr16[0];
                    i62 += iArr16[1];
                    i63 += iArr16[2];
                } else {
                    i58 += iArr16[0];
                    i59 += iArr16[1];
                    i60 += iArr16[2];
                }
                if (i53 < i4) {
                    i54 += width;
                }
                i53++;
                i = i64;
            }
            int i65 = i;
            int i66 = i52;
            int i67 = i65;
            int i68 = 0;
            while (i68 < height) {
                iArr15[i66] = (iArr15[i66] & UCExtension.EXTEND_INPUT_TYPE_MASK) | (iArr6[i55] << 16) | (iArr6[i56] << 8) | iArr6[i57];
                int i69 = i55 - i58;
                int i70 = i56 - i59;
                int i71 = i57 - i60;
                int[] iArr17 = iArr7[((i67 - i65) + i6) % i6];
                int i72 = i58 - iArr17[0];
                int i73 = i59 - iArr17[1];
                int i74 = i60 - iArr17[2];
                int i75 = i68;
                if (i52 == 0) {
                    iArr14[i75] = Math.min(i75 + i11, i4) * width;
                }
                int i76 = iArr14[i75] + i52;
                int i77 = iArr2[i76];
                iArr17[0] = i77;
                int i78 = iArr3[i76];
                iArr17[1] = i78;
                int i79 = iArr4[i76];
                iArr17[2] = i79;
                int i80 = i61 + i77;
                int i81 = i62 + i78;
                int i82 = i63 + i79;
                i55 = i69 + i80;
                i56 = i70 + i81;
                i57 = i71 + i82;
                i67 = (i67 + 1) % i6;
                int[] iArr18 = iArr7[i67];
                int i83 = iArr18[0];
                i58 = i72 + i83;
                int i84 = iArr18[1];
                i59 = i73 + i84;
                int i85 = iArr18[2];
                i60 = i74 + i85;
                i61 = i80 - i83;
                i62 = i81 - i84;
                i63 = i82 - i85;
                i66 += width;
                i68 = i75 + 1;
            }
            i52++;
            i = i65;
        }
        bitmap4.setPixels(iArr15, 0, width, 0, 0, width, height);
        return bitmap4;
    }
}
