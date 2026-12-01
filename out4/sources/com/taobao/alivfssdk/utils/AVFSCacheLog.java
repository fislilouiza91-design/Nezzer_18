package com.taobao.alivfssdk.utils;

import a50.a;
import android.util.Log;
import androidx.core.util.c;
import java.text.SimpleDateFormat;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSCacheLog {
    private static SimpleDateFormat sDateFormat;

    public static String bytesIntoHumanReadable(long j) {
        if (j >= 0 && j < 1024) {
            return j + " B";
        }
        if (j >= 1024 && j < 1048576) {
            return a.d(new StringBuilder(), j / 1024, " KB");
        }
        if (j >= 1048576 && j < 1073741824) {
            return a.d(new StringBuilder(), j / 1048576, " MB");
        }
        if (j >= 1073741824 && j < 1099511627776L) {
            return a.d(new StringBuilder(), j / 1073741824, " GB");
        }
        if (j >= 1099511627776L) {
            return a.d(new StringBuilder(), j / 1099511627776L, " TB");
        }
        return j + " Bytes";
    }

    private static String concat(Object[] objArr) {
        String strA = "";
        for (Object obj : objArr) {
            strA = c.a(b.a(strA), " ", obj);
        }
        return strA;
    }

    public static int d(String str, Throwable th, Object... objArr) {
        return 0;
    }

    public static String dateString(long j) {
        return "";
    }

    public static int e(String str, Throwable th, Object... objArr) {
        return Log.e(str, concat(objArr), th);
    }

    public static String getStackTraceString(Throwable th) {
        return "";
    }

    public static int i(String str, Object... objArr) {
        return Log.i(str, concat(objArr));
    }

    public static boolean isLoggable(String str, int i) {
        return Log.isLoggable(str, i);
    }

    public static int println(int i, String str, Object... objArr) {
        return 0;
    }

    public static int v(String str, Throwable th, Object... objArr) {
        return 0;
    }

    public static int w(String str, Object... objArr) {
        return Log.w(str, concat(objArr));
    }

    public static int wtf(String str, Throwable th) {
        return Log.wtf(str, th);
    }

    public static int d(String str, Object... objArr) {
        return 0;
    }

    public static int i(String str, Throwable th, Object... objArr) {
        return Log.i(str, concat(objArr), th);
    }

    public static int v(String str, Object... objArr) {
        return 0;
    }

    public static int w(String str, Throwable th, Object... objArr) {
        return Log.w(str, concat(objArr), th);
    }

    public static int wtf(String str, Throwable th, Object... objArr) {
        return Log.wtf(str, concat(objArr), th);
    }

    public static int e(String str, Object... objArr) {
        return Log.e(str, concat(objArr));
    }

    public static int w(String str, Throwable th) {
        return Log.w(str, th);
    }

    public static int wtf(String str, Object... objArr) {
        return Log.wtf(str, concat(objArr));
    }
}
