package com.taobao.pexode.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.pexode.Pexode;
import com.taobao.tcommon.log.FLog;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NdkCore {
    private static final int LIBRARY_JNI_VERSION = 2;
    private static final String LIBRARY_NAME = "pexcore";
    private static String[] sCpuAbiList;
    private static boolean sIsSoInstalled;

    static {
        try {
            System.loadLibrary(LIBRARY_NAME);
            sIsSoInstalled = nativeLoadedVersionTest() == 2;
            FLog.i(Pexode.TAG, "system load lib%s.so success", LIBRARY_NAME);
        } catch (UnsatisfiedLinkError e12) {
            FLog.e(Pexode.TAG, "system load lib%s.so error=%s", LIBRARY_NAME, e12);
        }
    }

    public static boolean isCpuAbiSupported(String str) {
        if (sCpuAbiList == null) {
            try {
                String strNativeGetCpuAbiList = nativeGetCpuAbiList();
                if (!TextUtils.isEmpty(strNativeGetCpuAbiList)) {
                    sCpuAbiList = strNativeGetCpuAbiList.split(",");
                }
            } catch (UnsatisfiedLinkError e12) {
                FLog.e(Pexode.TAG, "NdkCore.isCpuAbiSupported error=%s", e12);
            }
            if (sCpuAbiList == null) {
                sCpuAbiList = Build.SUPPORTED_ABIS;
            }
        }
        for (String str2 : sCpuAbiList) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isCpuSupportNEON() {
        try {
            return nativeCpuSupportNEON();
        } catch (UnsatisfiedLinkError e12) {
            FLog.e(Pexode.TAG, "NdkCore.isCpuSupportNEON error=%s", e12);
            return false;
        }
    }

    public static boolean isFdSeekable(FileDescriptor fileDescriptor) {
        try {
            return nativeIsSeekable(fileDescriptor);
        } catch (UnsatisfiedLinkError e12) {
            FLog.e(Pexode.TAG, "NdkCore.isFdSeekable error=%s", e12);
            return false;
        }
    }

    public static boolean isSoInstalled() {
        return sIsSoInstalled;
    }

    private static native boolean nativeCpuSupportNEON();

    private static native String nativeGetCpuAbi(String str);

    private static native String nativeGetCpuAbiList();

    private static native boolean nativeIsSeekable(FileDescriptor fileDescriptor);

    private static native int nativeLoadedVersionTest();

    public static native void nativePinBitmap(Bitmap bitmap) throws RuntimeException;

    public static native void nativePinBitmapWithAddr(Bitmap bitmap, long[] jArr) throws Exception;

    public static native void nativeUnpinBitmap(Bitmap bitmap) throws RuntimeException;

    public static void prepare(Context context) {
        if (sIsSoInstalled) {
            return;
        }
        boolean z12 = SoInstallMgrSdk.loadBackup(LIBRARY_NAME, 2) && nativeLoadedVersionTest() == 2;
        sIsSoInstalled = z12;
        FLog.i(Pexode.TAG, "retry load lib%s.so result=%b", LIBRARY_NAME, Boolean.valueOf(z12));
    }
}
