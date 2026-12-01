package com.taobao.monitor.logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Logger {
    private static final String TAG = "APMLogger";
    private static final boolean THROW_EXCEPTION = false;
    private static boolean isDebug = false;

    private Logger() {
    }

    public static void d(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }

    public static void e(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }

    private static String format2String(Object... objArr) {
        if (objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb2.append("->");
                sb2.append(obj.toString());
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

    public static void setDebug(boolean z12) {
        isDebug = z12;
    }

    public static void throwException(Throwable th2) {
    }

    public static void w(String str, Object... objArr) {
        if (isDebug) {
            format2String(objArr);
        }
    }
}
