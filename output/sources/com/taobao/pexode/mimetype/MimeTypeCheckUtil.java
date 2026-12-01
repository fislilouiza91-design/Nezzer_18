package com.taobao.pexode.mimetype;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.pexode.Pexode;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MimeTypeCheckUtil {
    public static final int APNG_ACTL_OFFSET = 37;
    public static final int BMP_HEADER_LENGTH = 2;
    private static final int EXIF_MAGIC_NUMBER = 65496;
    public static final int GIF_HEADER_LENGTH = 6;
    public static final int JPEG_HEADER_LENGTH = 2;
    public static final int PNG_HEADER_LENGTH = 41;
    public static final int WEBP_A_HEADER_LENGTH = 21;
    public static final int WEBP_HEADER_LENGTH = 21;
    public static final byte[] PNG_HEADER = {-119, 80, 78, 71, Draft_75.CR, 10, 26, 10};
    public static final byte[] APNG_ACTL_BYTES = {97, 99, 84, 76};
    private static final byte[] WEBP_RIFF_BYTES = asciiBytes("RIFF");
    private static final byte[] WEBP_NAME_BYTES = asciiBytes("WEBP");
    private static final byte[] WEBP_VP8X_BYTES = asciiBytes("VP8X");
    private static final byte[] GIF_HEADER_87A = asciiBytes("GIF87a");
    private static final byte[] GIF_HEADER_89A = asciiBytes("GIF89a");
    private static final byte[] BMP_HEADER = asciiBytes("BM");

    public static byte[] asciiBytes(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (Exception e12) {
            FLog.e(Pexode.TAG, "check image format asciiBytes error=%s", e12);
            return null;
        }
    }

    public static boolean isBmpHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 2 && matchBytePattern(bArr, 0, BMP_HEADER);
    }

    public static boolean isGifHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 6 && (matchBytePattern(bArr, 0, GIF_HEADER_87A) || matchBytePattern(bArr, 0, GIF_HEADER_89A));
    }

    public static boolean isJpegHeader(byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            if (((bArr[1] & Draft_75.END_OF_FRAME) | ((bArr[0] << 8) & 65280)) == EXIF_MAGIC_NUMBER) {
                return true;
            }
        }
        return false;
    }

    public static boolean isPngAHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 41 && matchBytePattern(bArr, 0, PNG_HEADER) && !matchBytePattern(bArr, 37, APNG_ACTL_BYTES) && bArr[25] >= 3;
    }

    public static boolean isPngHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 41 && matchBytePattern(bArr, 0, PNG_HEADER) && !matchBytePattern(bArr, 37, APNG_ACTL_BYTES) && bArr[25] < 3;
    }

    public static boolean isWebPAHeader(byte[] bArr) {
        return bArr != null && isWebPSimpleHeader(bArr) && isWebPAlphaHeader(bArr);
    }

    private static boolean isWebPAlphaHeader(byte[] bArr) {
        return bArr.length >= 21 && matchBytePattern(bArr, 12, WEBP_VP8X_BYTES) && (bArr[20] & 16) == 16;
    }

    public static boolean isWebPHeader(byte[] bArr) {
        return (bArr == null || !isWebPSimpleHeader(bArr) || isWebPAlphaHeader(bArr)) ? false : true;
    }

    private static boolean isWebPSimpleHeader(byte[] bArr) {
        return bArr.length >= 21 && matchBytePattern(bArr, 0, WEBP_RIFF_BYTES) && matchBytePattern(bArr, 8, WEBP_NAME_BYTES);
    }

    public static boolean matchBytePattern(byte[] bArr, int i12, byte[] bArr2) {
        if (bArr == null || bArr2 == null || i12 < 0 || bArr2.length + i12 > bArr.length) {
            return false;
        }
        for (int i13 = 0; i13 < bArr2.length; i13++) {
            if (bArr[i13 + i12] != bArr2[i13]) {
                return false;
            }
        }
        return true;
    }
}
