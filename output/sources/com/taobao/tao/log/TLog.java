package com.taobao.tao.log;

import android.taobao.windvane.extra.uc.v;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.tao.log.utils.Log;
import com.taobao.tao.log.utils.MainAnrOptThreadPool;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLog {
    private static String getExceptionMsg(String str, Throwable th2) {
        if (th2 == null) {
            return null;
        }
        StringBuilder sbB = v.b(str, "\r\n");
        Throwable cause = th2;
        do {
            sbB.append(cause.getClass().getName());
            sbB.append(": ");
            sbB.append(cause.getMessage());
            sbB.append("\r\n");
            StackTraceElement[] stackTrace = th2.getStackTrace();
            for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                if (sbB.length() >= 51200) {
                    sbB.append(String.format("\t... total %d.\r\n", Integer.valueOf(stackTrace.length)));
                    break;
                }
                sbB.append("\tat ");
                sbB.append(stackTraceElement);
                sbB.append("\r\n");
            }
            cause = cause.getCause();
            if (cause != null) {
                sbB.append("Caused by: ");
            }
        } while (cause != null);
        return sbB.toString();
    }

    private static void log(final LogLevel logLevel, String str, String str2, final String str3) {
        String str4;
        LogLevel logLevel2;
        String str5;
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            str4 = str;
        } else if (TextUtils.isEmpty(str2)) {
            str = "module";
            str4 = str;
        } else if (str2.contains(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) {
            String strSubstring = str2.substring(0, str2.indexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT));
            str2 = str2.substring(str2.indexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT) + 1);
            str4 = strSubstring;
        } else {
            str4 = str2;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "tag";
        }
        final String str6 = str2;
        if (TLogConfig.isMainOptimize()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String str7 = str4;
            Runnable runnable = new Runnable() { // from class: com.taobao.tao.log.TLog.1
                @Override // java.lang.Runnable
                public void run() {
                    TLogNative.writeCodeLog(logLevel, str7, str6, str3, true, jCurrentTimeMillis);
                }
            };
            logLevel2 = logLevel;
            str4 = str7;
            str5 = str3;
            if (TLogConfig.isThreadPoolAnrOpt()) {
                str6 = str6;
                MainAnrOptThreadPool.execute(runnable);
            } else {
                str6 = str6;
                TLogThreadPool.getInstance().mainLogExecute(runnable);
            }
        } else {
            logLevel2 = logLevel;
            str5 = str3;
            TLogNative.writeCodeLog(logLevel2, str4, str6, str5, false, 0L);
        }
        if (TLogInitializer.getInstance().isDebugable()) {
            Log.toLogcat(logLevel2, str4, str6, str5);
        }
    }

    public static void logd(String str, String str2, String str3) {
        log(LogLevel.D, str, str2, str3);
    }

    public static void loge(String str, String str2, String str3) {
        log(LogLevel.E, str, str2, str3);
    }

    public static void logi(String str, String str2, String str3) {
        log(LogLevel.I, str, str2, str3);
    }

    public static void logv(String str, String str2, String str3) {
        log(LogLevel.V, str, str2, str3);
    }

    public static void logw(String str, String str2, String str3) {
        log(LogLevel.W, str, str2, str3);
    }

    @Deprecated
    public static void logd(String str, String str2) {
        logd("", str, str2);
    }

    @Deprecated
    public static void loge(String str, String str2) {
        loge("", str, str2);
    }

    @Deprecated
    public static void logi(String str, String str2) {
        logi("", str, str2);
    }

    @Deprecated
    public static void logv(String str, String str2) {
        logv("", str, str2);
    }

    @Deprecated
    public static void logw(String str, String str2) {
        logw("", str, str2);
    }

    @Deprecated
    public static void logd(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logd("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logd("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void loge(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                loge("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            loge("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void logi(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logi("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logi("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void logv(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logv("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logv("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void logw(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logw("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logw("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void loge(String str, String str2, Throwable th2) {
        loge("", str, str2, th2);
    }

    @Deprecated
    public static void logw(String str, String str2, Throwable th2) {
        logw("", str, str2, th2);
    }

    public static void loge(String str, String str2, String str3, Throwable th2) {
        String exceptionMsg;
        if (th2 == null) {
            exceptionMsg = d.b(str3, "******* NULL == e *******");
        } else {
            exceptionMsg = getExceptionMsg(str3, th2);
        }
        log(LogLevel.E, str, str2, exceptionMsg);
    }

    public static void logw(String str, String str2, String str3, Throwable th2) {
        String exceptionMsg;
        if (th2 == null) {
            exceptionMsg = d.b(str3, "******* NULL == e *******");
        } else {
            exceptionMsg = getExceptionMsg(str3, th2);
        }
        log(LogLevel.W, str, str2, exceptionMsg);
    }
}
