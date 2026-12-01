package com.taobao.alivfsadapter.utils;

import android.util.Log;
import androidx.core.util.c;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSLogUtils {
    private static String concat(Object[] objArr) {
        String strA = "";
        for (Object obj : objArr) {
            strA = c.a(b.a(strA), " ", obj);
        }
        return strA;
    }

    public static int d(String str, Throwable th2, Object... objArr) {
        return 0;
    }

    public static int e(String str, Throwable th2, Object... objArr) {
        return Log.e(str, concat(objArr), th2);
    }

    public static String getStackTraceString(Throwable th2) {
        return "";
    }

    public static int i(String str, Object... objArr) {
        return Log.i(str, concat(objArr));
    }

    public static boolean isLoggable(String str, int i12) {
        return Log.isLoggable(str, i12);
    }

    public static int println(int i12, String str, Object... objArr) {
        return 0;
    }

    public static int v(String str, Throwable th2, Object... objArr) {
        return 0;
    }

    public static int w(String str, Object... objArr) {
        return Log.w(str, concat(objArr));
    }

    public static int wtf(String str, Throwable th2) {
        return Log.wtf(str, th2);
    }

    public static int d(String str, Object... objArr) {
        return 0;
    }

    public static int i(String str, Throwable th2, Object... objArr) {
        return Log.i(str, concat(objArr), th2);
    }

    public static int v(String str, Object... objArr) {
        return 0;
    }

    public static int w(String str, Throwable th2, Object... objArr) {
        return Log.w(str, concat(objArr), th2);
    }

    public static int wtf(String str, Throwable th2, Object... objArr) {
        return Log.wtf(str, concat(objArr), th2);
    }

    public static int e(String str, Object... objArr) {
        return Log.e(str, concat(objArr));
    }

    public static int w(String str, Throwable th2) {
        return Log.w(str, th2);
    }

    public static int wtf(String str, Object... objArr) {
        return Log.wtf(str, concat(objArr));
    }
}
