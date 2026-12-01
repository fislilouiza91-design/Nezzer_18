package com.ta.audid.utils;

import ag0.i;
import android.os.Process;
import android.text.TextUtils;
import b.b;
import com.taobao.analysis.v3.Constants;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidLogger {
    private static final String TAG_LOG_PREFIX = "Utdid.";
    private static boolean isDebug = false;
    private static boolean isSDebug = false;

    private static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb.append("[" + str + "] ");
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(formatKv(objArr[i], objArr[i2]));
                if (i2 < length - 1) {
                    sb.append(Constants.Symbol.COMMA);
                }
                i += 2;
            }
            if (i == objArr.length - 1) {
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    private static String buildLogTag() {
        String methodName;
        String strSubstring;
        StackTraceElement stackTrace = getStackTrace();
        if (stackTrace != null) {
            String className = stackTrace.getClassName();
            strSubstring = !TextUtils.isEmpty(className) ? className.substring(className.lastIndexOf(46) + 1) : "";
            methodName = stackTrace.getMethodName();
        } else {
            methodName = "";
            strSubstring = methodName;
        }
        return b.a(String.valueOf(Process.myPid()), ".", Thread.currentThread().getId() + "", i.c(TAG_LOG_PREFIX, strSubstring, ".", methodName, "."));
    }

    public static void d() {
        if (isDebug) {
            buildLogTag();
            buildLogMsg((String) null, new Object[0]);
        }
    }

    public static void e() {
        if (isDebug) {
            buildLogTag();
            buildLogMsg((String) null, new Object[0]);
        }
    }

    private static String formatKv(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }

    private static StackTraceElement getStackTrace() {
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(UtdidLogger.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void i() {
        if (isDebug) {
            buildLogTag();
            buildLogMsg((String) null, new Object[0]);
        }
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static void sd(String str, Object... objArr) {
        if (isSDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void se(String str, Object... objArr) {
        if (isSDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    public static void w(String str, Object... objArr) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void d(String str, Map<String, String> map) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, map);
        }
    }

    public static void e(String str, Object... objArr) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void i(String str, Object... objArr) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void se(String str, Throwable th, Object... objArr) {
        if (isSDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void w(String str, Throwable th, Object... objArr) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void d(String str, Object... objArr) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    public static void e(String str, Throwable th, Object... objArr) {
        if (isDebug) {
            buildLogTag();
            buildLogMsg(str, objArr);
        }
    }

    private static String buildLogMsg(String str, Map<String, String> map) {
        if (str == null && map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb.append("[" + str + "] ");
        int size = map.size();
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey() + " : " + entry.getValue());
            i++;
            if (i < size) {
                sb.append(Constants.Symbol.COMMA);
            }
        }
        return sb.toString();
    }
}
