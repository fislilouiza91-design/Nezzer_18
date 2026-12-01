package com.iap.ac.android.common.log;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ACLog {
    private static boolean DEBUG = false;

    public static int d(String str, String str2) {
        if (DEBUG) {
            return Log.d(str, str2);
        }
        return 0;
    }

    public static int e(String str, String str2) {
        if (DEBUG) {
            return Log.e(str, str2);
        }
        return 0;
    }

    public static int i(String str, String str2) {
        if (DEBUG) {
            return Log.i(str, str2);
        }
        return 0;
    }

    public static void setDebuggable(boolean z12) {
        DEBUG = z12;
    }

    public static void setDebuggableByContext(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (applicationInfo.flags & 2) == 0) {
                return;
            }
            DEBUG = true;
        } catch (PackageManager.NameNotFoundException e12) {
            e("TAG", "setDebuggableByContext error: ", e12);
        }
    }

    public static int v(String str, String str2) {
        if (DEBUG) {
            return Log.v(str, str2);
        }
        return 0;
    }

    public static int w(String str, String str2) {
        if (DEBUG) {
            return Log.w(str, str2);
        }
        return 0;
    }

    public static int d(String str, String str2, Throwable th2) {
        if (DEBUG) {
            return Log.d(str, str2, th2);
        }
        return 0;
    }

    public static int e(String str, String str2, Throwable th2) {
        if (DEBUG) {
            return Log.e(str, str2, th2);
        }
        return 0;
    }

    public static int i(String str, String str2, Throwable th2) {
        if (DEBUG) {
            return Log.i(str, str2, th2);
        }
        return 0;
    }

    public static int v(String str, String str2, Throwable th2) {
        if (DEBUG) {
            return Log.v(str, str2, th2);
        }
        return 0;
    }

    public static int w(String str, String str2, Throwable th2) {
        if (DEBUG) {
            return Log.w(str, str2, th2);
        }
        return 0;
    }

    public static int w(String str, Throwable th2) {
        if (DEBUG) {
            return Log.w(str, th2);
        }
        return 0;
    }
}
