package com.alibaba.wireless.security.framework.utils;

import android.os.Process;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FLOG {
    private static String a = "SGTIME";
    private static boolean b = false;

    public static void d(String str) {
    }

    public static void e(String str) {
    }

    public static String get_currentFuncName() {
        if (b) {
            return Thread.currentThread().getStackTrace()[3].getMethodName();
        }
        return null;
    }

    public static long get_currentTime() {
        if (b) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static void i(String str) {
    }

    public static void printTimeCost(String str, String str2, String str3, long j) {
        if (b) {
            Process.myPid();
            Process.myTid();
            System.currentTimeMillis();
        }
    }

    public static void w(String str) {
    }

    public static void w(String str, Throwable th) {
    }
}
