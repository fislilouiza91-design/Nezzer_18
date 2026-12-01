package com.ut.mini.exposure;

import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ExpLogger {
    static boolean enableLog = false;

    public static void d() {
        if (enableLog) {
            e.d();
        }
    }

    public static void e(String str, Object... objArr) {
        if (enableLog) {
            e.i(str, objArr);
        }
    }

    public static void w(String str, Object... objArr) {
        if (enableLog) {
            e.m(str, objArr);
        }
    }

    public static void d(String str, Object... objArr) {
        if (enableLog) {
            e.f(str, objArr);
        }
    }

    public static void e(String str, Throwable th2, Object... objArr) {
        if (enableLog) {
            e.h(str, th2, objArr);
        }
    }
}
