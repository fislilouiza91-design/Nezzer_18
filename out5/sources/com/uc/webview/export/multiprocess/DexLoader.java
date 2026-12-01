package com.uc.webview.export.multiprocess;

import android.os.Build;
import com.uc.webview.base.cyclone.Errno;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
class DexLoader {
    private static final String TAG = "DexLoader";
    private static final int sLibLoadResult;

    static {
        int i;
        try {
            System.loadLibrary("dexloaderuc");
            i = 0;
            e = null;
        } catch (NullPointerException e) {
            e = e;
            i = Errno.LoadLibrary_NullPointerException;
        } catch (SecurityException e2) {
            e = e2;
            i = -1002;
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
            i = Errno.LoadLibrary_UnsatisfiedLinkError;
        } catch (Throwable th) {
            e = th;
            i = -1001;
        }
        if (e != null) {
            com.uc.webview.export.multiprocess.helper.d.a(6, TAG, "load libdexloaderuc.so exception: " + e, null);
        }
        sLibLoadResult = i;
    }

    public static Object loadDexByFd(int i) {
        if (sLibLoadResult == 0) {
            return Build.VERSION.SDK_INT < 23 ? Long.valueOf(loadDexByFdOnL(i)) : loadDexByFdOnLAbove(i);
        }
        throw new RuntimeException("load library libdexloaderuc.so failed!");
    }

    private static long loadDexByFdOnL(int i) {
        return nativeLoadDexByFdOnL(i);
    }

    private static Object loadDexByFdOnLAbove(int i) {
        return nativeLoadDexByFdOnLAbove(i);
    }

    private static native long nativeLoadDexByFdOnL(int i);

    private static native Object nativeLoadDexByFdOnLAbove(int i);
}
