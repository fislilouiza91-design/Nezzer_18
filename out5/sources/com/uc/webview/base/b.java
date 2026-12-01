package com.uc.webview.base;

import android.util.Base64;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.uc.crashsdk.export.ExitType;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    public static final int[] a = {126, 147, ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE, 241, 101, 198, 215, ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_STOP};

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public static String a(String str) {
        byte[] bArr;
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode == null || bArrDecode.length < 2) {
                bArr = null;
            } else {
                int length = bArrDecode.length;
                int i = length - 2;
                try {
                    bArr = new byte[i];
                    byte b = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        byte b2 = (byte) (bArrDecode[i2] ^ a[i2 % 8]);
                        bArr[i2] = b2;
                        b = (byte) (b ^ b2);
                    }
                    byte b3 = bArrDecode[i];
                    int[] iArr = a;
                    if (b3 != ((byte) ((iArr[0] ^ b) & 255)) || bArrDecode[length - 1] != ((byte) ((iArr[1] ^ b) & 255))) {
                        bArr = null;
                    }
                } catch (Exception unused) {
                }
            }
            return new String(bArr, Charset.forName("UTF-8"));
        } catch (Throwable th) {
            Log.d("c", "decode failed", th);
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
                    byte b = 0;
                    for (int i = 0; i < length; i++) {
                        byte b2 = bytes[i];
                        bArr[i] = (byte) (a[i % 8] ^ b2);
                        b = (byte) (b ^ b2);
                    }
                    int[] iArr = a;
                    bArr[length] = (byte) (iArr[0] ^ b);
                    bArr[length + 1] = (byte) (iArr[1] ^ b);
                } catch (Exception unused) {
                    bArr = null;
                }
                return new String(Base64.encode(bArr, 2), Charset.forName("UTF-8"));
            }
            bArr = null;
            return new String(Base64.encode(bArr, 2), Charset.forName("UTF-8"));
        } catch (Throwable th) {
            Log.d("c", "encode failed", th);
            return null;
        }
    }
}
