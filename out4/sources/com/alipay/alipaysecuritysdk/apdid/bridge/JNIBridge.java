package com.alipay.alipaysecuritysdk.apdid.bridge;

import android.content.Context;
import android.os.Process;
import com.alipay.alipaysecuritysdk.apdid.attack.ScanAttack;
import com.taobao.analysis.v3.FalcoSpanStatus;
import d.d;
import o.a;
import o.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JNIBridge {
    private static final String SO_NAME = "APSE_";
    private static final String SO_VERSION = "5.0.6";

    static {
        try {
            System.loadLibrary("APSE_5.0.6");
            a.a("library_load", "success", "");
        } catch (Throwable th) {
            b.d("SEC_SDK-apdid", "load libAPSE_5.0.6.so failed", th);
            a.a("library_load", FalcoSpanStatus.FAILED, th.getMessage());
        }
    }

    public static native String aesEncrypt(String str);

    private static native String getAA13(Context context);

    private static native String getAD102();

    private static native String[] getAD104(Context context, int i, int i2, int i3, int i4, int i5, String str);

    private static native long getAD107(Object obj);

    private static native String getAD108();

    private static native boolean getAE20();

    private static native String getDynData(Context context, int i);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    public static String getNativeProp(Context context, String str, String str2) {
        try {
            int i = 0;
            switch (str) {
                case "AA13":
                    return getAA13(context);
                case "AE20":
                    return getAE20() + "";
                case "AD102":
                    return getAD102();
                case "AD104":
                    String[] ad104 = getAD104(context, ScanAttack.MODE_DETAIL, Process.myUid(), ScanAttack.CHECK_ALL, 0, 5, str2);
                    if (ad104 != null && ad104.length == 2) {
                        String str3 = ad104[0];
                        if (d.A(ad104[1])) {
                            return ad104[1];
                        }
                    }
                    return "";
                case "AD107":
                    return getAD107(context) + "";
                case "AD108":
                    return getAD108();
                case "dynData":
                    if (str2 != null) {
                        try {
                            i = Integer.parseInt(str2);
                            break;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return getDynData(context, i);
                default:
                    return "";
            }
        } catch (Throwable th) {
            b.d("SEC_SDK-apdid", th.getMessage(), th);
        }
    }

    public static native byte[] zipAndEncryptData(Object obj, String str);
}
