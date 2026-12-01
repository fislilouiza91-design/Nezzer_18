package com.taobao.tlog.adapter;

import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogController;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AdapterForTLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f49029a = 0;
    private static boolean isValid = true;

    public static String getLogLevel(String str) {
        if (!isValid) {
            return "L";
        }
        TLogController tLogController = TLogController.getInstance();
        if (tLogController == null) {
            return LogLevel.N.toString();
        }
        LogLevel logLevel = tLogController.getLogLevel(str);
        return logLevel != null ? logLevel.toString() : LogLevel.N.toString();
    }

    public static boolean isValid() {
        return isValid;
    }

    public static void logd(String str, String... strArr) {
        if (isValid) {
            TLog.logd(str, strArr);
        }
    }

    public static void loge(String str, String... strArr) {
        if (isValid) {
            TLog.loge(str, strArr);
        }
    }

    public static void logi(String str, String... strArr) {
        if (isValid) {
            TLog.logi(str, strArr);
        }
    }

    public static void logv(String str, String... strArr) {
        if (isValid) {
            TLog.logv(str, strArr);
        }
    }

    public static void logw(String str, String... strArr) {
        if (isValid) {
            TLog.logw(str, strArr);
        }
    }

    @Deprecated
    public static void traceLog(String str, String str2) {
    }

    public static void logd(String str, String str2) {
        if (isValid) {
            TLog.logd(str, str2);
        }
    }

    public static void loge(String str, String str2) {
        if (isValid) {
            TLog.loge(str, str2);
        }
    }

    public static void logi(String str, String str2) {
        if (isValid) {
            TLog.logi(str, str2);
        }
    }

    public static void logv(String str, String str2) {
        if (isValid) {
            TLog.logv(str, str2);
        }
    }

    public static void logw(String str, String str2) {
        if (isValid) {
            TLog.logw(str, str2);
        }
    }

    public static void loge(String str, String str2, Throwable th2) {
        if (isValid) {
            TLog.loge(str, str2, th2);
        }
    }

    public static void logw(String str, String str2, Throwable th2) {
        if (isValid) {
            TLog.logw(str, str2, th2);
        }
    }

    public static String getLogLevel() {
        return getLogLevel(null);
    }
}
