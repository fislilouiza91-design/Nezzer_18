package com.alibaba.wireless.security.framework.utils;

import android.os.Process;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FLOG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f15111a = "SGTIME";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15112b = false;

    public static void d(String str) {
    }

    public static void e(String str) {
    }

    public static String get_currentFuncName() {
        if (f15112b) {
            return Thread.currentThread().getStackTrace()[3].getMethodName();
        }
        return null;
    }

    public static long get_currentTime() {
        if (f15112b) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static void i(String str) {
    }

    public static void printTimeCost(String str, String str2, String str3, long j12) {
        if (f15112b) {
            Process.myPid();
            Process.myTid();
            System.currentTimeMillis();
        }
    }

    public static void w(String str) {
    }

    public static void w(String str, Throwable th2) {
    }
}
