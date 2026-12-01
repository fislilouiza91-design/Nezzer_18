package com.uc.webview.base;

import android.util.Base64;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f49156a = {SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, 147, 115, 241, 101, 198, 215, 134};

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public static String a(String str) {
        byte[] bArr;
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode == null || bArrDecode.length < 2) {
                bArr = null;
            } else {
                int length = bArrDecode.length;
                int i12 = length - 2;
                try {
                    bArr = new byte[i12];
                    byte b12 = 0;
                    for (int i13 = 0; i13 < i12; i13++) {
                        byte b13 = (byte) (bArrDecode[i13] ^ f49156a[i13 % 8]);
                        bArr[i13] = b13;
                        b12 = (byte) (b12 ^ b13);
                    }
                    byte b14 = bArrDecode[i12];
                    int[] iArr = f49156a;
                    if (b14 != ((byte) ((iArr[0] ^ b12) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) || bArrDecode[length - 1] != ((byte) ((iArr[1] ^ b12) & CommonSearchBar.STROKE_ALPHA_OPAQUE))) {
                        bArr = null;
                    }
                } catch (Exception unused) {
                }
            }
            return new String(bArr, Charset.forName("UTF-8"));
        } catch (Throwable th2) {
            Log.d("c", "decode failed", th2);
            return null;
        }
    }

    public static String b(String str) {
        byte[] bArr;
        try {
            byte[] bytes = str.getBytes();
            if (bytes != null) {
                int length = bytes.length;
                try {
                    bArr = new byte[length + 2];
                    byte b12 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        byte b13 = bytes[i12];
                        bArr[i12] = (byte) (f49156a[i12 % 8] ^ b13);
                        b12 = (byte) (b12 ^ b13);
                    }
                    int[] iArr = f49156a;
                    bArr[length] = (byte) (iArr[0] ^ b12);
                    bArr[length + 1] = (byte) (iArr[1] ^ b12);
                } catch (Exception unused) {
                    bArr = null;
                }
                return new String(Base64.encode(bArr, 2), Charset.forName("UTF-8"));
            }
            bArr = null;
            return new String(Base64.encode(bArr, 2), Charset.forName("UTF-8"));
        } catch (Throwable th2) {
            Log.d("c", "encode failed", th2);
            return null;
        }
    }
}
