package com.taobao.phenix.common;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NdkCore {
    private static String sCpuType;
    private static boolean sLoadedSuccess;

    static {
        try {
            System.loadLibrary("phxcore");
            sLoadedSuccess = true;
        } catch (UnsatisfiedLinkError e12) {
            UnitedLog.e("JNI", "loadLibrary phxcore error=%s", e12);
        }
    }

    public static String getCpuType() {
        if (sCpuType == null) {
            try {
                if (isLoadedSuccess()) {
                    sCpuType = nativeGetCpuAbi(Build.CPU_ABI);
                }
            } catch (UnsatisfiedLinkError e12) {
                UnitedLog.e("JNI", "NdkCore.nativeGetCpuAbi error=%s", e12);
            }
            if (TextUtils.isEmpty(sCpuType)) {
                sCpuType = Build.CPU_ABI;
            }
        }
        return sCpuType;
    }

    public static boolean isCpuSupportNEON() {
        try {
            return nativeCpuSupportNEON();
        } catch (UnsatisfiedLinkError e12) {
            UnitedLog.e("JNI", "NdkCore.nativeCpuSupportNEON error=%s", e12);
            return false;
        }
    }

    public static boolean isLoadedSuccess() {
        return sLoadedSuccess;
    }

    public static native boolean nativeCpuSupportNEON();

    public static native String nativeGetCpuAbi(String str);

    public static native void nativePinBitmap(Bitmap bitmap) throws RuntimeException;

    public static native void nativePinBitmapWithAddr(Bitmap bitmap, long[] jArr) throws Exception;

    public static native void nativeUnpinBitmap(Bitmap bitmap) throws RuntimeException;
}
