package com.taobao.android.tcrash.log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Logger {
    private static final String TAG = "TCrash";
    private static boolean isDebug = false;

    private Logger() {
    }

    public static void d(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }

    public static void e(String str, Object... objArr) {
        format2String(objArr);
    }

    private static String format2String(Object... objArr) {
        if (objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb2.append("->");
                sb2.append(obj);
            }
        }
        return sb2.toString();
    }

    public static void i(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static void printThrowable(Throwable th2) {
        e("exception", th2.getClass().getSimpleName(), th2.getMessage());
        if (isDebug) {
            th2.printStackTrace();
        }
    }

    public static void setDebug(boolean z12) {
        isDebug = z12;
    }

    public static void throwException(Throwable th2) {
        printThrowable(th2);
        if (isDebug) {
            if (!(th2 instanceof RuntimeException)) {
                throw new RuntimeException(th2);
            }
            throw ((RuntimeException) th2);
        }
    }

    public static void w(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }
}
