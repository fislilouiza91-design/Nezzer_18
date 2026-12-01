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
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append("->");
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static void i(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static void printThrowable(Throwable th) {
        e("exception", th.getClass().getSimpleName(), th.getMessage());
        if (isDebug) {
            th.printStackTrace();
        }
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    public static void throwException(Throwable th) {
        printThrowable(th);
        if (isDebug) {
            if (!(th instanceof RuntimeException)) {
                throw new RuntimeException(th);
            }
            throw ((RuntimeException) th);
        }
    }

    public static void w(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }
}
